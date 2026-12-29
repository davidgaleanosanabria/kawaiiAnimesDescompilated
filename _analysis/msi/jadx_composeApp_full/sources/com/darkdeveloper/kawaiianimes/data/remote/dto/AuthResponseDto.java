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

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J'\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001b\u0002\b,¢\u0006\u0002\b+R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bÊ\u0001\u0002\b0Ê\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0000¨\u0006/"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "", "token", "", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "previousSessionsClosed", "", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToken$annotations", "()V", "getToken", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "tk", "getUser$annotations", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "u", "getPreviousSessionsClosed", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AuthResponseDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String token;
    private final UserDto user;
    private final boolean previousSessionsClosed;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getToken$annotations() {
    }

    private static /* synthetic */ void getUser$annotations() {
    }

    private String component1() {
        return this.token;
    }

    private UserDto component2() {
        return this.user;
    }

    private boolean component3() {
        return this.previousSessionsClosed;
    }

    private static AuthResponseDto copy(String token, UserDto user, boolean previousSessionsClosed) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(user, "user");
        return new AuthResponseDto(token, user, previousSessionsClosed);
    }

    public final String toString() {
        return "AuthResponseDto(token=" + this.token + ", user=" + this.user + ", previousSessionsClosed=" + this.previousSessionsClosed + ")";
    }

    public final int hashCode() {
        return (((this.token.hashCode() * 31) + this.user.hashCode()) * 31) + Boolean.hashCode(this.previousSessionsClosed);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponseDto)) {
            return false;
        }
        AuthResponseDto authResponseDto = (AuthResponseDto) other;
        return Intrinsics.areEqual(this.token, authResponseDto.token) && Intrinsics.areEqual(this.user, authResponseDto.user) && this.previousSessionsClosed == authResponseDto.previousSessionsClosed;
    }

    static {
        int i = ProfileAppearance.$stable;
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AuthResponseDto> serializer() {
            return AuthResponseDto$$serializer.INSTANCE;
        }
    }

    public AuthResponseDto(String token, UserDto user, boolean previousSessionsClosed) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(user, "user");
        this.token = token;
        this.user = user;
        this.previousSessionsClosed = previousSessionsClosed;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(AuthResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.token);
        output.encodeSerializableElement(serialDesc, 1, UserDto$$serializer.INSTANCE, self.user);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 2) || self.previousSessionsClosed;
        if (z) {
            output.encodeBooleanElement(serialDesc, 2, self.previousSessionsClosed);
        }
    }

    public /* synthetic */ AuthResponseDto(int seen0, String token, UserDto user, boolean previousSessionsClosed) {
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, AuthResponseDto$$serializer.INSTANCE.getDescriptor());
        }
        this.token = token;
        this.user = user;
        if ((seen0 & 4) == 0) {
            this.previousSessionsClosed = false;
        } else {
            this.previousSessionsClosed = previousSessionsClosed;
        }
    }

    private /* synthetic */ AuthResponseDto(String str, UserDto userDto, boolean z, int i) {
        this(str, userDto, (i & 4) != 0 ? false : z);
    }

    public final String getToken() {
        return this.token;
    }

    public final UserDto getUser() {
        return this.user;
    }

    public final boolean getPreviousSessionsClosed() {
        return this.previousSessionsClosed;
    }

    private static /* synthetic */ AuthResponseDto copy$default$69275bd6(AuthResponseDto authResponseDto, String str, UserDto userDto, boolean z, int i) {
        if ((i & 1) != 0) {
            str = authResponseDto.token;
        }
        if ((i & 2) != 0) {
            userDto = authResponseDto.user;
        }
        if ((i & 4) != 0) {
            z = authResponseDto.previousSessionsClosed;
        }
        String str2 = str;
        UserDto userDto2 = userDto;
        Intrinsics.checkNotNullParameter(str2, "token");
        Intrinsics.checkNotNullParameter(userDto2, "user");
        return new AuthResponseDto(str2, userDto2, z);
    }
}
