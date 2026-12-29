/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto$;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002HIBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fBo\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u000e\u0010\u0013J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\rH\u00c6\u0003Ji\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010=\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010>\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001b\u0002\bG\u00a2\u0006\u0002\bFR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u00a2\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b($\u00a2\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b\b\u0010\u0015R*\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u00a2\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0015R,\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(*\u00a2\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010\u0019R,\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(-\u00a2\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/\u00ca\u0001\u0002\bK\u00ca\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006J"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "", "id", "", "name", "", "email", "avatar", "isPremium", "pointKawaii", "lastAdAt", "premiumEntitlement", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getEmail$annotations", "getEmail", "e", "getAvatar$annotations", "getAvatar", "av", "isPremium$annotations", "pm", "getPointKawaii$annotations", "getPointKawaii", "pk", "getLastAdAt$annotations", "getLastAdAt", "la", "getPremiumEntitlement$annotations", "getPremiumEntitlement", "pe", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class UserDto {
    public static final Companion Companion = new Companion(0);
    private final int id;
    private final String name;
    private final String email;
    private final String avatar;
    private final int isPremium;
    private final int pointKawaii;
    private final String lastAdAt;
    private final String premiumEntitlement;
    private final ProfileAppearance appearance;
    @JvmField
    public static final int $stable = ProfileAppearance.$stable;

    /*
     * WARNING - void declaration
     */
    private UserDto(int id, String name, String email, String avatar, int isPremium2, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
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
        this.premiumEntitlement = premiumEntitlement;
        this.appearance = appearance;
    }

    public /* synthetic */ UserDto(int n, String string2, String string3, String string4, int n2, int n3, String string5, String string6, ProfileAppearance profileAppearance, int n4) {
        this(n, string2, string3, string4, n2, n3, null, null, profileAppearance);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    private static /* synthetic */ void getName$annotations() {
    }

    public final String getEmail() {
        return this.email;
    }

    private static /* synthetic */ void getEmail$annotations() {
    }

    public final String getAvatar() {
        return this.avatar;
    }

    private static /* synthetic */ void getAvatar$annotations() {
    }

    public final int isPremium() {
        return this.isPremium;
    }

    private static /* synthetic */ void isPremium$annotations() {
    }

    public final int getPointKawaii() {
        return this.pointKawaii;
    }

    private static /* synthetic */ void getPointKawaii$annotations() {
    }

    public final String getLastAdAt() {
        return this.lastAdAt;
    }

    private static /* synthetic */ void getLastAdAt$annotations() {
    }

    public final String getPremiumEntitlement() {
        return this.premiumEntitlement;
    }

    private static /* synthetic */ void getPremiumEntitlement$annotations() {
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

    private String component8() {
        return this.premiumEntitlement;
    }

    private ProfileAppearance component9() {
        return this.appearance;
    }

    /*
     * WARNING - void declaration
     */
    private static UserDto copy(int id, String name, String email, String avatar, int isPremium2, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        return new UserDto(n, (String)var1_1, (String)var2_2, (String)var3_3, isPremium2, pointKawaii, lastAdAt, premiumEntitlement, appearance);
    }

    private static /* synthetic */ UserDto copy$default$1b9ccfbf(UserDto userDto, int n, String string2, String string3, String string4, int n2, int n3, String string5, String object, ProfileAppearance profileAppearance, int n4) {
        if ((n4 & 1) != 0) {
            n = userDto.id;
        }
        if ((n4 & 2) != 0) {
            string2 = userDto.name;
        }
        if ((n4 & 4) != 0) {
            string3 = userDto.email;
        }
        if ((n4 & 8) != 0) {
            string4 = userDto.avatar;
        }
        if ((n4 & 0x10) != 0) {
            n2 = userDto.isPremium;
        }
        if ((n4 & 0x20) != 0) {
            n3 = userDto.pointKawaii;
        }
        if ((n4 & 0x40) != 0) {
            string5 = userDto.lastAdAt;
        }
        if ((n4 & 0x80) != 0) {
            object = userDto.premiumEntitlement;
        }
        if ((n4 & 0x100) != 0) {
            profileAppearance = userDto.appearance;
        }
        String string6 = string2;
        String string7 = string3;
        int n5 = n2;
        String string8 = string5;
        String string9 = object;
        object = profileAppearance;
        string5 = string9;
        String string10 = string8;
        n2 = n3;
        int n6 = n5;
        string3 = string4;
        string2 = string7;
        String string11 = string6;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string11, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"email");
        Intrinsics.checkNotNullParameter((Object)object, (String)"appearance");
        return new UserDto(n7, string11, string2, string3, n6, n2, string10, string5, (ProfileAppearance)object);
    }

    public final String toString() {
        return "UserDto(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", avatar=" + this.avatar + ", isPremium=" + this.isPremium + ", pointKawaii=" + this.pointKawaii + ", lastAdAt=" + this.lastAdAt + ", premiumEntitlement=" + this.premiumEntitlement + ", appearance=" + this.appearance + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.email.hashCode();
        n = n * 31 + (this.avatar == null ? 0 : this.avatar.hashCode());
        n = n * 31 + Integer.hashCode(this.isPremium);
        n = n * 31 + Integer.hashCode(this.pointKawaii);
        n = n * 31 + (this.lastAdAt == null ? 0 : this.lastAdAt.hashCode());
        n = n * 31 + (this.premiumEntitlement == null ? 0 : this.premiumEntitlement.hashCode());
        n = n * 31 + this.appearance.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        UserDto userDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDto)) {
            return false;
        }
        userDto = userDto;
        if (this.id != userDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)userDto.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)userDto.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.avatar, (Object)userDto.avatar)) {
            return false;
        }
        if (this.isPremium != userDto.isPremium) {
            return false;
        }
        if (this.pointKawaii != userDto.pointKawaii) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastAdAt, (Object)userDto.lastAdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.premiumEntitlement, (Object)userDto.premiumEntitlement)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.appearance, (Object)userDto.appearance);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.email);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.avatar != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.avatar);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.isPremium != 0) {
            output.encodeIntElement(serialDesc, 4, self.isPremium);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.pointKawaii != 0) {
            output.encodeIntElement(serialDesc, 5, self.pointKawaii);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.lastAdAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.lastAdAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : self.premiumEntitlement != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.premiumEntitlement);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : !Intrinsics.areEqual((Object)self.appearance, (Object)new ProfileAppearance(null, null, null, null, false, 31))) {
            UserDto userDto;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 8, (SerializationStrategy)ProfileAppearance$.serializer.INSTANCE, (Object)userDto.appearance);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UserDto(int seen0, int id, String name, String email, String avatar, int isPremium2, int pointKawaii, String lastAdAt, String premiumEntitlement, ProfileAppearance appearance) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.name = var3_3;
        this.email = email;
        this.avatar = (seen0 & 8) == 0 ? null : avatar;
        this.isPremium = (seen0 & 0x10) == 0 ? 0 : isPremium2;
        this.pointKawaii = (seen0 & 0x20) == 0 ? 0 : pointKawaii;
        this.lastAdAt = (seen0 & 0x40) == 0 ? null : lastAdAt;
        this.premiumEntitlement = (seen0 & 0x80) == 0 ? null : premiumEntitlement;
        if ((var1_1 & 0x100) == 0) {
            this.appearance = new ProfileAppearance(null, null, null, null, false, 31);
            return;
        }
        this.appearance = appearance;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<UserDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

