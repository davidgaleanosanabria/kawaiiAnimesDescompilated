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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionAttributes$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\n\u0010\u0010J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0007H\u00c6\u0003J\t\u0010(\u001a\u00020\tH\u00c6\u0003J=\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0014\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010,\u001a\u00020\rH\u00d6\u0081\u0004J\n\u0010-\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001b\u0002\b6\u00a2\u0006\u0002\b5R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R,\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\"\u00ca\u0001\u0002\b:\u00ca\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00069"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "", "accessToken", "", "tokenType", "expiresAt", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "previousSessionsClosed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccessToken$annotations", "()V", "getAccessToken", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "access_token", "getTokenType$annotations", "getTokenType", "token_type", "getExpiresAt$annotations", "getExpiresAt", "expires_at", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "getPreviousSessionsClosed$annotations", "getPreviousSessionsClosed", "()Z", "previous_sessions_closed", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiSessionAttributes {
    public static final Companion Companion = new Companion(0);
    private final String accessToken;
    private final String tokenType;
    private final String expiresAt;
    private final ApiUserDto user;
    private final boolean previousSessionsClosed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiSessionAttributes(String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.accessToken = var1_1;
        this.tokenType = var2_2;
        this.expiresAt = var3_3;
        this.user = user;
        this.previousSessionsClosed = previousSessionsClosed;
    }

    private /* synthetic */ ApiSessionAttributes(String string2, String string3, String string4, ApiUserDto apiUserDto, boolean bl, int n) {
        if ((n & 4) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        this(string2, string3, string4, apiUserDto, bl);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    private static /* synthetic */ void getAccessToken$annotations() {
    }

    private String getTokenType() {
        return this.tokenType;
    }

    private static /* synthetic */ void getTokenType$annotations() {
    }

    private String getExpiresAt() {
        return this.expiresAt;
    }

    private static /* synthetic */ void getExpiresAt$annotations() {
    }

    public final ApiUserDto getUser() {
        return this.user;
    }

    public final boolean getPreviousSessionsClosed() {
        return this.previousSessionsClosed;
    }

    private static /* synthetic */ void getPreviousSessionsClosed$annotations() {
    }

    private String component1() {
        return this.accessToken;
    }

    private String component2() {
        return this.tokenType;
    }

    private String component3() {
        return this.expiresAt;
    }

    private ApiUserDto component4() {
        return this.user;
    }

    private boolean component5() {
        return this.previousSessionsClosed;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiSessionAttributes copy(String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new ApiSessionAttributes(string2, (String)var1_1, (String)var2_2, (ApiUserDto)var3_3, previousSessionsClosed);
    }

    private static /* synthetic */ ApiSessionAttributes copy$default$c5ba9e(ApiSessionAttributes object, String string2, String string3, String object2, ApiUserDto apiUserDto, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiSessionAttributes)object).accessToken;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiSessionAttributes)object).tokenType;
        }
        if ((n & 4) != 0) {
            object2 = ((ApiSessionAttributes)object).expiresAt;
        }
        if ((n & 8) != 0) {
            apiUserDto = ((ApiSessionAttributes)object).user;
        }
        if ((n & 0x10) != 0) {
            bl = ((ApiSessionAttributes)object).previousSessionsClosed;
        }
        String string4 = string2;
        String string5 = string3;
        String string6 = object2;
        boolean bl2 = bl;
        object2 = apiUserDto;
        string3 = string6;
        string2 = string5;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"tokenType");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"user");
        return new ApiSessionAttributes((String)object, string2, string3, (ApiUserDto)object2, bl2);
    }

    public final String toString() {
        return "ApiSessionAttributes(accessToken=" + this.accessToken + ", tokenType=" + this.tokenType + ", expiresAt=" + this.expiresAt + ", user=" + this.user + ", previousSessionsClosed=" + this.previousSessionsClosed + ")";
    }

    public final int hashCode() {
        int n = this.accessToken.hashCode();
        n = n * 31 + this.tokenType.hashCode();
        n = n * 31 + (this.expiresAt == null ? 0 : this.expiresAt.hashCode());
        n = n * 31 + this.user.hashCode();
        n = n * 31 + Boolean.hashCode(this.previousSessionsClosed);
        return n;
    }

    public final boolean equals(Object other) {
        ApiSessionAttributes apiSessionAttributes;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiSessionAttributes)) {
            return false;
        }
        apiSessionAttributes = apiSessionAttributes;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)apiSessionAttributes.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tokenType, (Object)apiSessionAttributes.tokenType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expiresAt, (Object)apiSessionAttributes.expiresAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)apiSessionAttributes.user)) {
            return false;
        }
        return this.previousSessionsClosed == apiSessionAttributes.previousSessionsClosed;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiSessionAttributes self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.accessToken);
        output.encodeStringElement(serialDesc, 1, self.tokenType);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.expiresAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.expiresAt);
        }
        output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)ApiUserDto$.serializer.INSTANCE, (Object)self.user);
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.previousSessionsClosed) {
            ApiSessionAttributes apiSessionAttributes;
            void var2_2;
            void var1_1;
            var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 4, apiSessionAttributes.previousSessionsClosed);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiSessionAttributes(int seen0, String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (11 != (0xB & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)11, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.accessToken = var2_2;
        this.tokenType = var3_3;
        this.expiresAt = (seen0 & 4) == 0 ? null : expiresAt;
        this.user = user;
        if ((var1_1 & 0x10) == 0) {
            this.previousSessionsClosed = false;
            return;
        }
        this.previousSessionsClosed = previousSessionsClosed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiSessionAttributes> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

