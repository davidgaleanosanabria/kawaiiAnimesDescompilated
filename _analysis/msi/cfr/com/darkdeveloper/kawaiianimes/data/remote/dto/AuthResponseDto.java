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
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto$;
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

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\"\u001a\u00020\u000bH\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001b\u0002\b,\u00a2\u0006\u0002\b+R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00ca\u0001\u0002\b0\u00ca\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006/"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "", "token", "", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "previousSessionsClosed", "", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToken$annotations", "()V", "getToken", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "tk", "getUser$annotations", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "u", "getPreviousSessionsClosed", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AuthResponseDto {
    public static final Companion Companion = new Companion(0);
    private final String token;
    private final UserDto user;
    private final boolean previousSessionsClosed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AuthResponseDto(String token, UserDto user, boolean previousSessionsClosed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.token = var1_1;
        this.user = var2_2;
        this.previousSessionsClosed = var3_3;
    }

    private /* synthetic */ AuthResponseDto(String string2, UserDto userDto, boolean bl, int n) {
        if ((n & 4) != 0) {
            bl = false;
        }
        this(string2, userDto, bl);
    }

    public final String getToken() {
        return this.token;
    }

    private static /* synthetic */ void getToken$annotations() {
    }

    public final UserDto getUser() {
        return this.user;
    }

    private static /* synthetic */ void getUser$annotations() {
    }

    public final boolean getPreviousSessionsClosed() {
        return this.previousSessionsClosed;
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

    /*
     * WARNING - void declaration
     */
    private static AuthResponseDto copy(String token, UserDto user, boolean previousSessionsClosed) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new AuthResponseDto(string2, (UserDto)var1_1, (boolean)var2_2);
    }

    private static /* synthetic */ AuthResponseDto copy$default$69275bd6(AuthResponseDto object, String object2, UserDto userDto, boolean bl, int n) {
        if ((n & 1) != 0) {
            object2 = ((AuthResponseDto)object).token;
        }
        if ((n & 2) != 0) {
            userDto = ((AuthResponseDto)object).user;
        }
        if ((n & 4) != 0) {
            bl = ((AuthResponseDto)object).previousSessionsClosed;
        }
        String string2 = object2;
        boolean bl2 = bl;
        object2 = userDto;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"token");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"user");
        return new AuthResponseDto((String)object, (UserDto)object2, bl2);
    }

    public final String toString() {
        return "AuthResponseDto(token=" + this.token + ", user=" + this.user + ", previousSessionsClosed=" + this.previousSessionsClosed + ")";
    }

    public final int hashCode() {
        int n = this.token.hashCode();
        n = n * 31 + this.user.hashCode();
        n = n * 31 + Boolean.hashCode(this.previousSessionsClosed);
        return n;
    }

    public final boolean equals(Object other) {
        AuthResponseDto authResponseDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponseDto)) {
            return false;
        }
        authResponseDto = authResponseDto;
        if (!Intrinsics.areEqual((Object)this.token, (Object)authResponseDto.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)authResponseDto.user)) {
            return false;
        }
        return this.previousSessionsClosed == authResponseDto.previousSessionsClosed;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(AuthResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.token);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)UserDto$.serializer.INSTANCE, (Object)self.user);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.previousSessionsClosed) {
            AuthResponseDto authResponseDto;
            void var2_2;
            void var1_1;
            var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 2, authResponseDto.previousSessionsClosed);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ AuthResponseDto(int seen0, String token, UserDto user, boolean previousSessionsClosed) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.token = var2_2;
        this.user = var3_3;
        if ((var1_1 & 4) == 0) {
            this.previousSessionsClosed = false;
            return;
        }
        this.previousSessionsClosed = previousSessionsClosed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<AuthResponseDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

