package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance$$serializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002HIBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fBo\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003Ji\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0005HÖ\u0081\u0004J)\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001b\u0002\bG¢\u0006\u0002\bFR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b($¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b\b\u0010\u0015R*\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0015R,\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(*¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010\u0019R,\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(-¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/Ê\u0001\u0002\bKÊ\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000¨\u0006J"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "", "id", "", "name", "", "email", "avatar", "isPremium", "pointKawaii", "lastAdAt", "premiumEntitlement", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getEmail$annotations", "getEmail", "e", "getAvatar$annotations", "getAvatar", "av", "isPremium$annotations", "pm", "getPointKawaii$annotations", "getPointKawaii", "pk", "getLastAdAt$annotations", "getLastAdAt", "la", "getPremiumEntitlement$annotations", "getPremiumEntitlement", "pe", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UserDto {
    private final int id;
    private final String name;
    private final String email;
    private final String avatar;
    private final int isPremium;
    private final int pointKawaii;
    private final String lastAdAt;
    private final String premiumEntitlement;
    private final ProfileAppearance appearance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    public static final int $stable = ProfileAppearance.$stable;

    private static /* synthetic */ void getName$annotations() {
    }

    private static /* synthetic */ void getEmail$annotations() {
    }

    private static /* synthetic */ void getAvatar$annotations() {
    }

    private static /* synthetic */ void isPremium$annotations() {
    }

    private static /* synthetic */ void getPointKawaii$annotations() {
    }

    private static /* synthetic */ void getLastAdAt$annotations() {
    }

    private static /* synthetic */ void getPremiumEntitlement$annotations() {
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

    private String component8() {
        return this.premiumEntitlement;
    }

    private ProfileAppearance component9() {
        return this.appearance;
    }

    private static UserDto copy(int id, String name, String email, String avatar, int isPremium, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        return new UserDto(id, name, email, avatar, isPremium, pointKawaii, lastAdAt, premiumEntitlement, appearance);
    }

    public final String toString() {
        return "UserDto(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", avatar=" + this.avatar + ", isPremium=" + this.isPremium + ", pointKawaii=" + this.pointKawaii + ", lastAdAt=" + this.lastAdAt + ", premiumEntitlement=" + this.premiumEntitlement + ", appearance=" + this.appearance + ")";
    }

    public final int hashCode() {
        return (((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.email.hashCode()) * 31) + (this.avatar == null ? 0 : this.avatar.hashCode())) * 31) + Integer.hashCode(this.isPremium)) * 31) + Integer.hashCode(this.pointKawaii)) * 31) + (this.lastAdAt == null ? 0 : this.lastAdAt.hashCode())) * 31) + (this.premiumEntitlement == null ? 0 : this.premiumEntitlement.hashCode())) * 31) + this.appearance.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDto)) {
            return false;
        }
        UserDto userDto = (UserDto) other;
        return this.id == userDto.id && Intrinsics.areEqual(this.name, userDto.name) && Intrinsics.areEqual(this.email, userDto.email) && Intrinsics.areEqual(this.avatar, userDto.avatar) && this.isPremium == userDto.isPremium && this.pointKawaii == userDto.pointKawaii && Intrinsics.areEqual(this.lastAdAt, userDto.lastAdAt) && Intrinsics.areEqual(this.premiumEntitlement, userDto.premiumEntitlement) && Intrinsics.areEqual(this.appearance, userDto.appearance);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<UserDto> serializer() {
            return UserDto$$serializer.INSTANCE;
        }
    }

    private UserDto(int id, String name, String email, String avatar, int isPremium, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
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
        this.premiumEntitlement = premiumEntitlement;
        this.appearance = appearance;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.email);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || self.avatar != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.avatar);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || self.isPremium != 0;
        if (z2) {
            output.encodeIntElement(serialDesc, 4, self.isPremium);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 5) || self.pointKawaii != 0;
        if (z3) {
            output.encodeIntElement(serialDesc, 5, self.pointKawaii);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 6) || self.lastAdAt != null;
        if (z4) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.lastAdAt);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 7) || self.premiumEntitlement != null;
        if (z5) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.premiumEntitlement);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.appearance, new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31));
        if (z6) {
            output.encodeSerializableElement(serialDesc, 8, ProfileAppearance$$serializer.INSTANCE, self.appearance);
        }
    }

    public /* synthetic */ UserDto(int seen0, int id, String name, String email, String avatar, int isPremium, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, UserDto$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.name = name;
        this.email = email;
        if ((seen0 & 8) == 0) {
            this.avatar = null;
        } else {
            this.avatar = avatar;
        }
        if ((seen0 & 16) == 0) {
            this.isPremium = 0;
        } else {
            this.isPremium = isPremium;
        }
        if ((seen0 & 32) == 0) {
            this.pointKawaii = 0;
        } else {
            this.pointKawaii = pointKawaii;
        }
        if ((seen0 & 64) == 0) {
            this.lastAdAt = null;
        } else {
            this.lastAdAt = lastAdAt;
        }
        if ((seen0 & 128) == 0) {
            this.premiumEntitlement = null;
        } else {
            this.premiumEntitlement = premiumEntitlement;
        }
        if ((seen0 & 256) == 0) {
            this.appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
        } else {
            this.appearance = appearance;
        }
    }

    public /* synthetic */ UserDto(int i, String str, String str2, String str3, int i2, int i3, String str4, String str5, ProfileAppearance profileAppearance, int i4) {
        this(i, str, str2, str3, i2, i3, null, null, profileAppearance);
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

    public final String getPremiumEntitlement() {
        return this.premiumEntitlement;
    }

    public final ProfileAppearance getAppearance() {
        return this.appearance;
    }

    private static /* synthetic */ UserDto copy$default$1b9ccfbf(UserDto userDto, int i, String str, String str2, String str3, int i2, int i3, String str4, String str5, ProfileAppearance profileAppearance, int i4) {
        if ((i4 & 1) != 0) {
            i = userDto.id;
        }
        if ((i4 & 2) != 0) {
            str = userDto.name;
        }
        if ((i4 & 4) != 0) {
            str2 = userDto.email;
        }
        if ((i4 & 8) != 0) {
            str3 = userDto.avatar;
        }
        if ((i4 & 16) != 0) {
            i2 = userDto.isPremium;
        }
        if ((i4 & 32) != 0) {
            i3 = userDto.pointKawaii;
        }
        if ((i4 & 64) != 0) {
            str4 = userDto.lastAdAt;
        }
        if ((i4 & 128) != 0) {
            str5 = userDto.premiumEntitlement;
        }
        if ((i4 & 256) != 0) {
            profileAppearance = userDto.appearance;
        }
        String str6 = str;
        String str7 = str2;
        ProfileAppearance profileAppearance2 = profileAppearance;
        Intrinsics.checkNotNullParameter(str6, "name");
        Intrinsics.checkNotNullParameter(str7, "email");
        Intrinsics.checkNotNullParameter(profileAppearance2, "appearance");
        return new UserDto(i, str6, str7, str3, i2, i3, str4, str5, profileAppearance2);
    }
}
