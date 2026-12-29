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
 *  kotlinx.serialization.internal.BooleanSerializer
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto$;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fBk\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u000e\u0010\u0013J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010.\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\rH\u00c6\u0003Jf\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001\u00a2\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00105\u001a\u00020\bH\u00d6\u0081\u0004J\n\u00106\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001b\u0002\b?\u00a2\u0006\u0002\b>R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R,\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u0015R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(\u00ca\u0001\u0002\bC\u00ca\u0001\f\bD\u0012\b\bE\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006B"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "", "id", "", "name", "email", "avatarUrl", "points", "", "premium", "", "premiumExpiresAt", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getEmail", "getAvatarUrl$annotations", "()V", "getAvatarUrl", "Lkotlinx/serialization/SerialName;", "value", "avatar_url", "getPoints", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPremium", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPremiumExpiresAt$annotations", "getPremiumExpiresAt", "premium_expires_at", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiUserDto {
    public static final Companion Companion = new Companion(0);
    private final String id;
    private final String name;
    private final String email;
    private final String avatarUrl;
    private final Integer points;
    private final Boolean premium;
    private final String premiumExpiresAt;
    private final ProfileAppearance appearance;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiUserDto(String id, String name, String email, String avatarUrl, Integer points, Boolean premium, String premiumExpiresAt, ProfileAppearance appearance) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        this.id = var1_1;
        this.name = var2_2;
        this.email = var3_3;
        this.avatarUrl = avatarUrl;
        this.points = points;
        this.premium = premium;
        this.premiumExpiresAt = premiumExpiresAt;
        this.appearance = appearance;
    }

    private /* synthetic */ ApiUserDto(String string2, String string3, String string4, String string5, Integer n, Boolean bl, String string6, ProfileAppearance profileAppearance, int n2) {
        if ((n2 & 8) != 0) {
            string5 = null;
        }
        if ((n2 & 0x10) != 0) {
            n = 0;
        }
        if ((n2 & 0x20) != 0) {
            bl = Boolean.FALSE;
        }
        if ((n2 & 0x40) != 0) {
            string6 = null;
        }
        if ((n2 & 0x80) != 0) {
            profileAppearance = new ProfileAppearance(null, null, null, null, false, 31);
        }
        this(string2, string3, string4, string5, n, bl, string6, profileAppearance);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    private static /* synthetic */ void getAvatarUrl$annotations() {
    }

    public final Integer getPoints() {
        return this.points;
    }

    public final Boolean getPremium() {
        return this.premium;
    }

    private String getPremiumExpiresAt() {
        return this.premiumExpiresAt;
    }

    private static /* synthetic */ void getPremiumExpiresAt$annotations() {
    }

    public final ProfileAppearance getAppearance() {
        return this.appearance;
    }

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.email;
    }

    private String component4() {
        return this.avatarUrl;
    }

    private Integer component5() {
        return this.points;
    }

    private Boolean component6() {
        return this.premium;
    }

    private String component7() {
        return this.premiumExpiresAt;
    }

    private ProfileAppearance component8() {
        return this.appearance;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiUserDto copy(String id, String name, String email, String avatarUrl, Integer points, Boolean premium, String premiumExpiresAt, ProfileAppearance appearance) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        return new ApiUserDto(string2, (String)var1_1, (String)var2_2, (String)var3_3, points, premium, premiumExpiresAt, appearance);
    }

    private static /* synthetic */ ApiUserDto copy$default$1576bcfc(ApiUserDto object, String string2, String string3, String string4, String object2, Integer constable, Boolean object3, String object4, ProfileAppearance profileAppearance, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiUserDto)object).id;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiUserDto)object).name;
        }
        if ((n & 4) != 0) {
            string4 = ((ApiUserDto)object).email;
        }
        if ((n & 8) != 0) {
            object2 = ((ApiUserDto)object).avatarUrl;
        }
        if ((n & 0x10) != 0) {
            constable = ((ApiUserDto)object).points;
        }
        if ((n & 0x20) != 0) {
            object3 = ((ApiUserDto)object).premium;
        }
        if ((n & 0x40) != 0) {
            object4 = ((ApiUserDto)object).premiumExpiresAt;
        }
        if ((n & 0x80) != 0) {
            profileAppearance = ((ApiUserDto)object).appearance;
        }
        String string5 = string2;
        String string6 = string3;
        String string7 = string4;
        String string8 = object2;
        Integer n2 = constable;
        Boolean bl = object3;
        String string9 = object4;
        object4 = profileAppearance;
        object3 = string9;
        constable = bl;
        object2 = n2;
        string4 = string8;
        string3 = string7;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"email");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"appearance");
        return new ApiUserDto((String)object, string2, string3, string4, (Integer)object2, (Boolean)constable, (String)object3, (ProfileAppearance)object4);
    }

    public final String toString() {
        return "ApiUserDto(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", avatarUrl=" + this.avatarUrl + ", points=" + this.points + ", premium=" + this.premium + ", premiumExpiresAt=" + this.premiumExpiresAt + ", appearance=" + this.appearance + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.email.hashCode();
        n = n * 31 + (this.avatarUrl == null ? 0 : this.avatarUrl.hashCode());
        n = n * 31 + (this.points == null ? 0 : ((Object)this.points).hashCode());
        n = n * 31 + (this.premium == null ? 0 : ((Object)this.premium).hashCode());
        n = n * 31 + (this.premiumExpiresAt == null ? 0 : this.premiumExpiresAt.hashCode());
        n = n * 31 + this.appearance.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiUserDto apiUserDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiUserDto)) {
            return false;
        }
        apiUserDto = apiUserDto;
        if (!Intrinsics.areEqual((Object)this.id, (Object)apiUserDto.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)apiUserDto.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)apiUserDto.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.avatarUrl, (Object)apiUserDto.avatarUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.points, (Object)apiUserDto.points)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.premium, (Object)apiUserDto.premium)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.premiumExpiresAt, (Object)apiUserDto.premiumExpiresAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.appearance, (Object)apiUserDto.appearance);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiUserDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean bl;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.email);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.avatarUrl != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.avatarUrl);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4)) {
            bl = true;
        } else {
            Integer n = self.points;
            bl = n == null || n != 0;
        }
        if (bl) {
            output.encodeNullableSerializableElement(serialDesc, 4, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.points);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual((Object)self.premium, (Object)Boolean.FALSE)) {
            output.encodeNullableSerializableElement(serialDesc, 5, (SerializationStrategy)BooleanSerializer.INSTANCE, (Object)self.premium);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.premiumExpiresAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.premiumExpiresAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : !Intrinsics.areEqual((Object)self.appearance, (Object)new ProfileAppearance(null, null, null, null, false, 31))) {
            ApiUserDto apiUserDto;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 7, (SerializationStrategy)ProfileAppearance$.serializer.INSTANCE, (Object)apiUserDto.appearance);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiUserDto(int seen0, String id, String name, String email, String avatarUrl, Integer points, Boolean premium, String premiumExpiresAt, ProfileAppearance appearance) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.name = var3_3;
        this.email = email;
        this.avatarUrl = (seen0 & 8) == 0 ? null : avatarUrl;
        this.points = (seen0 & 0x10) == 0 ? Integer.valueOf(0) : points;
        this.premium = (seen0 & 0x20) == 0 ? Boolean.FALSE : premium;
        this.premiumExpiresAt = (seen0 & 0x40) == 0 ? null : premiumExpiresAt;
        if ((var1_1 & 0x80) == 0) {
            this.appearance = new ProfileAppearance(null, null, null, null, false, 31);
            return;
        }
        this.appearance = appearance;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiUserDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

