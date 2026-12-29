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
import com.darkdeveloper.kawaiianimes.data.remote.dto.PointsResponseDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0002EFBY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\f\u0010\u0011J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\t\u00103\u001a\u00020\u0005H\u00c6\u0003J\t\u00104\u001a\u00020\u0005H\u00c6\u0003J[\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H\u00c6\u0001J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00109\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010:\u001a\u00020;H\u00d6\u0081\u0004J)\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001b\u0002\bD\u00a2\u0006\u0002\bCR,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001aR*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u001aR*\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u001aR*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u001aR*\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b()\u00a2\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u001aR*\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(,\u00a2\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u001a\u00ca\u0001\u0002\bH\u00ca\u0001\f\bI\u0012\b\bJ\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006G"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "balance", "", "cooldownSeconds", "dailyLimit", "earnedToday", "leftToday", "consecutiveAds", "maxConsecutiveAds", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;IIIIIII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;IIIIIIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUser$annotations", "()V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "Lkotlinx/serialization/SerialName;", "value", "u", "getBalance", "()I", "getCooldownSeconds$annotations", "getCooldownSeconds", "cd", "getDailyLimit$annotations", "getDailyLimit", "limit", "getEarnedToday$annotations", "getEarnedToday", "earned_today", "getLeftToday$annotations", "getLeftToday", "left_today", "getConsecutiveAds$annotations", "getConsecutiveAds", "consecutive_ads", "getMaxConsecutiveAds$annotations", "getMaxConsecutiveAds", "max_consecutive_ads", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PointsResponseDto {
    public static final Companion Companion = new Companion(0);
    private final UserDto user;
    private final int balance;
    private final int cooldownSeconds;
    private final int dailyLimit;
    private final int earnedToday;
    private final int leftToday;
    private final int consecutiveAds;
    private final int maxConsecutiveAds;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PointsResponseDto(UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.user = var1_1;
        this.balance = var2_2;
        this.cooldownSeconds = var3_3;
        this.dailyLimit = dailyLimit;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
    }

    private /* synthetic */ PointsResponseDto(UserDto userDto, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this(null, 0, 0, 20, 0, 20, 0, 2);
    }

    public final UserDto getUser() {
        return this.user;
    }

    private static /* synthetic */ void getUser$annotations() {
    }

    public final int getBalance() {
        return this.balance;
    }

    public final int getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    private static /* synthetic */ void getCooldownSeconds$annotations() {
    }

    public final int getDailyLimit() {
        return this.dailyLimit;
    }

    private static /* synthetic */ void getDailyLimit$annotations() {
    }

    public final int getEarnedToday() {
        return this.earnedToday;
    }

    private static /* synthetic */ void getEarnedToday$annotations() {
    }

    public final int getLeftToday() {
        return this.leftToday;
    }

    private static /* synthetic */ void getLeftToday$annotations() {
    }

    public final int getConsecutiveAds() {
        return this.consecutiveAds;
    }

    private static /* synthetic */ void getConsecutiveAds$annotations() {
    }

    public final int getMaxConsecutiveAds() {
        return this.maxConsecutiveAds;
    }

    private static /* synthetic */ void getMaxConsecutiveAds$annotations() {
    }

    private UserDto component1() {
        return this.user;
    }

    private int component2() {
        return this.balance;
    }

    private int component3() {
        return this.cooldownSeconds;
    }

    private int component4() {
        return this.dailyLimit;
    }

    private int component5() {
        return this.earnedToday;
    }

    private int component6() {
        return this.leftToday;
    }

    private int component7() {
        return this.consecutiveAds;
    }

    private int component8() {
        return this.maxConsecutiveAds;
    }

    /*
     * WARNING - void declaration
     */
    private static PointsResponseDto copy(UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        void var3_3;
        void var2_2;
        void var1_1;
        UserDto userDto;
        return new PointsResponseDto(userDto, (int)var1_1, (int)var2_2, (int)var3_3, earnedToday, leftToday, consecutiveAds, maxConsecutiveAds);
    }

    private static /* synthetic */ PointsResponseDto copy$default$5ddc524f(PointsResponseDto object, UserDto userDto, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if ((n8 & 1) != 0) {
            userDto = ((PointsResponseDto)object).user;
        }
        if ((n8 & 2) != 0) {
            n = ((PointsResponseDto)object).balance;
        }
        if ((n8 & 4) != 0) {
            n2 = ((PointsResponseDto)object).cooldownSeconds;
        }
        if ((n8 & 8) != 0) {
            n3 = ((PointsResponseDto)object).dailyLimit;
        }
        if ((n8 & 0x10) != 0) {
            n4 = ((PointsResponseDto)object).earnedToday;
        }
        if ((n8 & 0x20) != 0) {
            n5 = ((PointsResponseDto)object).leftToday;
        }
        if ((n8 & 0x40) != 0) {
            n6 = ((PointsResponseDto)object).consecutiveAds;
        }
        if ((n8 & 0x80) != 0) {
            n7 = ((PointsResponseDto)object).maxConsecutiveAds;
        }
        int n9 = n;
        int n10 = n2;
        int n11 = n3;
        int n12 = n4;
        int n13 = n5;
        int n14 = n6;
        n6 = n7;
        n5 = n14;
        n4 = n13;
        n3 = n12;
        n2 = n11;
        n = n10;
        int n15 = n9;
        object = userDto;
        return new PointsResponseDto((UserDto)object, n15, n, n2, n3, n4, n5, n6);
    }

    public final String toString() {
        return "PointsResponseDto(user=" + this.user + ", balance=" + this.balance + ", cooldownSeconds=" + this.cooldownSeconds + ", dailyLimit=" + this.dailyLimit + ", earnedToday=" + this.earnedToday + ", leftToday=" + this.leftToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ")";
    }

    public final int hashCode() {
        int n = this.user == null ? 0 : this.user.hashCode();
        n = n * 31 + Integer.hashCode(this.balance);
        n = n * 31 + Integer.hashCode(this.cooldownSeconds);
        n = n * 31 + Integer.hashCode(this.dailyLimit);
        n = n * 31 + Integer.hashCode(this.earnedToday);
        n = n * 31 + Integer.hashCode(this.leftToday);
        n = n * 31 + Integer.hashCode(this.consecutiveAds);
        n = n * 31 + Integer.hashCode(this.maxConsecutiveAds);
        return n;
    }

    public final boolean equals(Object other) {
        PointsResponseDto pointsResponseDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsResponseDto)) {
            return false;
        }
        pointsResponseDto = pointsResponseDto;
        if (!Intrinsics.areEqual((Object)this.user, (Object)pointsResponseDto.user)) {
            return false;
        }
        if (this.balance != pointsResponseDto.balance) {
            return false;
        }
        if (this.cooldownSeconds != pointsResponseDto.cooldownSeconds) {
            return false;
        }
        if (this.dailyLimit != pointsResponseDto.dailyLimit) {
            return false;
        }
        if (this.earnedToday != pointsResponseDto.earnedToday) {
            return false;
        }
        if (this.leftToday != pointsResponseDto.leftToday) {
            return false;
        }
        if (this.consecutiveAds != pointsResponseDto.consecutiveAds) {
            return false;
        }
        return this.maxConsecutiveAds == pointsResponseDto.maxConsecutiveAds;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PointsResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.user != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, (SerializationStrategy)UserDto$.serializer.INSTANCE, (Object)self.user);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.balance != 0) {
            output.encodeIntElement(serialDesc, 1, self.balance);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.cooldownSeconds != 0) {
            output.encodeIntElement(serialDesc, 2, self.cooldownSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.dailyLimit != 20) {
            output.encodeIntElement(serialDesc, 3, self.dailyLimit);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.earnedToday != 0) {
            output.encodeIntElement(serialDesc, 4, self.earnedToday);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.leftToday != 20) {
            output.encodeIntElement(serialDesc, 5, self.leftToday);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.consecutiveAds != 0) {
            output.encodeIntElement(serialDesc, 6, self.consecutiveAds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : self.maxConsecutiveAds != 2) {
            PointsResponseDto pointsResponseDto;
            void var2_2;
            void var1_1;
            var1_1.encodeIntElement((SerialDescriptor)var2_2, 7, pointsResponseDto.maxConsecutiveAds);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PointsResponseDto(int seen0, UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.user = (seen0 & 1) == 0 ? null : var2_2;
        this.balance = (seen0 & 2) == 0 ? 0 : var3_3;
        this.cooldownSeconds = (seen0 & 4) == 0 ? 0 : cooldownSeconds;
        this.dailyLimit = (seen0 & 8) == 0 ? 20 : dailyLimit;
        this.earnedToday = (seen0 & 0x10) == 0 ? 0 : earnedToday;
        this.leftToday = (seen0 & 0x20) == 0 ? 20 : leftToday;
        this.consecutiveAds = (seen0 & 0x40) == 0 ? 0 : consecutiveAds;
        if ((var1_1 & 0x80) == 0) {
            this.maxConsecutiveAds = 2;
            return;
        }
        this.maxConsecutiveAds = maxConsecutiveAds;
    }

    public PointsResponseDto() {
        this(null, 0, 0, 0, 0, 0, 0, 0, 255);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PointsResponseDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

