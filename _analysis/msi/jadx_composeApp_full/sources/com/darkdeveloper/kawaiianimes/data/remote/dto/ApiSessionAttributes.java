package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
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

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J=\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\rHÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001b\u0002\b6¢\u0006\u0002\b5R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R,\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\"Ê\u0001\u0002\b:Ê\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0000¨\u00069"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "", "accessToken", "", "tokenType", "expiresAt", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "previousSessionsClosed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccessToken$annotations", "()V", "getAccessToken", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "access_token", "getTokenType$annotations", "getTokenType", "token_type", "getExpiresAt$annotations", "getExpiresAt", "expires_at", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "getPreviousSessionsClosed$annotations", "getPreviousSessionsClosed", "()Z", "previous_sessions_closed", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiSessionAttributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String accessToken;
    private final String tokenType;
    private final String expiresAt;
    private final ApiUserDto user;
    private final boolean previousSessionsClosed;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getAccessToken$annotations() {
    }

    private static /* synthetic */ void getTokenType$annotations() {
    }

    private static /* synthetic */ void getExpiresAt$annotations() {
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

    private static ApiSessionAttributes copy(String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(user, "user");
        return new ApiSessionAttributes(accessToken, tokenType, expiresAt, user, previousSessionsClosed);
    }

    public final String toString() {
        return "ApiSessionAttributes(accessToken=" + this.accessToken + ", tokenType=" + this.tokenType + ", expiresAt=" + this.expiresAt + ", user=" + this.user + ", previousSessionsClosed=" + this.previousSessionsClosed + ")";
    }

    public final int hashCode() {
        return (((((((this.accessToken.hashCode() * 31) + this.tokenType.hashCode()) * 31) + (this.expiresAt == null ? 0 : this.expiresAt.hashCode())) * 31) + this.user.hashCode()) * 31) + Boolean.hashCode(this.previousSessionsClosed);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiSessionAttributes)) {
            return false;
        }
        ApiSessionAttributes apiSessionAttributes = (ApiSessionAttributes) other;
        return Intrinsics.areEqual(this.accessToken, apiSessionAttributes.accessToken) && Intrinsics.areEqual(this.tokenType, apiSessionAttributes.tokenType) && Intrinsics.areEqual(this.expiresAt, apiSessionAttributes.expiresAt) && Intrinsics.areEqual(this.user, apiSessionAttributes.user) && this.previousSessionsClosed == apiSessionAttributes.previousSessionsClosed;
    }

    static {
        int i = ProfileAppearance.$stable;
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiSessionAttributes> serializer() {
            return ApiSessionAttributes$$serializer.INSTANCE;
        }
    }

    private ApiSessionAttributes(String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(user, "user");
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresAt = expiresAt;
        this.user = user;
        this.previousSessionsClosed = previousSessionsClosed;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiSessionAttributes self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.accessToken);
        output.encodeStringElement(serialDesc, 1, self.tokenType);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 2) || self.expiresAt != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.expiresAt);
        }
        output.encodeSerializableElement(serialDesc, 3, ApiUserDto$$serializer.INSTANCE, self.user);
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || self.previousSessionsClosed;
        if (z2) {
            output.encodeBooleanElement(serialDesc, 4, self.previousSessionsClosed);
        }
    }

    public /* synthetic */ ApiSessionAttributes(int seen0, String accessToken, String tokenType, String expiresAt, ApiUserDto user, boolean previousSessionsClosed) {
        if (11 != (11 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 11, ApiSessionAttributes$$serializer.INSTANCE.getDescriptor());
        }
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        if ((seen0 & 4) == 0) {
            this.expiresAt = null;
        } else {
            this.expiresAt = expiresAt;
        }
        this.user = user;
        if ((seen0 & 16) == 0) {
            this.previousSessionsClosed = false;
        } else {
            this.previousSessionsClosed = previousSessionsClosed;
        }
    }

    private /* synthetic */ ApiSessionAttributes(String str, String str2, String str3, ApiUserDto apiUserDto, boolean z, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, apiUserDto, (i & 16) != 0 ? false : z);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    private String getTokenType() {
        return this.tokenType;
    }

    private String getExpiresAt() {
        return this.expiresAt;
    }

    public final ApiUserDto getUser() {
        return this.user;
    }

    public final boolean getPreviousSessionsClosed() {
        return this.previousSessionsClosed;
    }

    private static /* synthetic */ ApiSessionAttributes copy$default$c5ba9e(ApiSessionAttributes apiSessionAttributes, String str, String str2, String str3, ApiUserDto apiUserDto, boolean z, int i) {
        if ((i & 1) != 0) {
            str = apiSessionAttributes.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = apiSessionAttributes.tokenType;
        }
        if ((i & 4) != 0) {
            str3 = apiSessionAttributes.expiresAt;
        }
        if ((i & 8) != 0) {
            apiUserDto = apiSessionAttributes.user;
        }
        if ((i & 16) != 0) {
            z = apiSessionAttributes.previousSessionsClosed;
        }
        String str4 = str;
        String str5 = str2;
        ApiUserDto apiUserDto2 = apiUserDto;
        Intrinsics.checkNotNullParameter(str4, "accessToken");
        Intrinsics.checkNotNullParameter(str5, "tokenType");
        Intrinsics.checkNotNullParameter(apiUserDto2, "user");
        return new ApiSessionAttributes(str4, str5, str3, apiUserDto2, z);
    }
}
