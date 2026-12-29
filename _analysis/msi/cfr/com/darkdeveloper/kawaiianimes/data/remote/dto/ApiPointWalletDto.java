/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPointWalletDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\n\u0010\u000fJ\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003JO\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00102\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00103\u001a\u000204H\u00d6\u0081\u0004J)\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001b\u0002\b=\u00a2\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0011R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0011R*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0011R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0011R*\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0011\u00ca\u0001\u0002\bA\u00ca\u0001\f\bB\u0012\b\bC\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006@"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "", "balance", "", "earnedToday", "dailyLimit", "remainingToday", "consecutiveAds", "maxConsecutiveAds", "cooldownSeconds", "<init>", "(IIIIIII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIIIIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBalance", "()I", "getEarnedToday$annotations", "()V", "getEarnedToday", "Lkotlinx/serialization/SerialName;", "value", "earned_today", "getDailyLimit$annotations", "getDailyLimit", "daily_limit", "getRemainingToday$annotations", "getRemainingToday", "remaining_today", "getConsecutiveAds$annotations", "getConsecutiveAds", "consecutive_ads", "getMaxConsecutiveAds$annotations", "getMaxConsecutiveAds", "max_consecutive_ads", "getCooldownSeconds$annotations", "getCooldownSeconds", "cooldown_seconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiPointWalletDto {
    public static final Companion Companion = new Companion(0);
    private final int balance;
    private final int earnedToday;
    private final int dailyLimit;
    private final int remainingToday;
    private final int consecutiveAds;
    private final int maxConsecutiveAds;
    private final int cooldownSeconds;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiPointWalletDto(int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.balance = var1_1;
        this.earnedToday = var2_2;
        this.dailyLimit = var3_3;
        this.remainingToday = remainingToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
        this.cooldownSeconds = cooldownSeconds;
    }

    public final int getBalance() {
        return this.balance;
    }

    public final int getEarnedToday() {
        return this.earnedToday;
    }

    private static /* synthetic */ void getEarnedToday$annotations() {
    }

    public final int getDailyLimit() {
        return this.dailyLimit;
    }

    private static /* synthetic */ void getDailyLimit$annotations() {
    }

    public final int getRemainingToday() {
        return this.remainingToday;
    }

    private static /* synthetic */ void getRemainingToday$annotations() {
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

    public final int getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    private static /* synthetic */ void getCooldownSeconds$annotations() {
    }

    private int component1() {
        return this.balance;
    }

    private int component2() {
        return this.earnedToday;
    }

    private int component3() {
        return this.dailyLimit;
    }

    private int component4() {
        return this.remainingToday;
    }

    private int component5() {
        return this.consecutiveAds;
    }

    private int component6() {
        return this.maxConsecutiveAds;
    }

    private int component7() {
        return this.cooldownSeconds;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiPointWalletDto copy(int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        return new ApiPointWalletDto(n, (int)var1_1, (int)var2_2, (int)var3_3, consecutiveAds, maxConsecutiveAds, cooldownSeconds);
    }

    private static /* synthetic */ ApiPointWalletDto copy$default$984ac9b(ApiPointWalletDto apiPointWalletDto, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if ((n8 & 1) != 0) {
            n = apiPointWalletDto.balance;
        }
        if ((n8 & 2) != 0) {
            n2 = apiPointWalletDto.earnedToday;
        }
        if ((n8 & 4) != 0) {
            n3 = apiPointWalletDto.dailyLimit;
        }
        if ((n8 & 8) != 0) {
            n4 = apiPointWalletDto.remainingToday;
        }
        if ((n8 & 0x10) != 0) {
            n5 = apiPointWalletDto.consecutiveAds;
        }
        if ((n8 & 0x20) != 0) {
            n6 = apiPointWalletDto.maxConsecutiveAds;
        }
        if ((n8 & 0x40) != 0) {
            n7 = apiPointWalletDto.cooldownSeconds;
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
        return new ApiPointWalletDto(n15, n, n2, n3, n4, n5, n6);
    }

    public final String toString() {
        return "ApiPointWalletDto(balance=" + this.balance + ", earnedToday=" + this.earnedToday + ", dailyLimit=" + this.dailyLimit + ", remainingToday=" + this.remainingToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ", cooldownSeconds=" + this.cooldownSeconds + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.balance);
        n = n * 31 + Integer.hashCode(this.earnedToday);
        n = n * 31 + Integer.hashCode(this.dailyLimit);
        n = n * 31 + Integer.hashCode(this.remainingToday);
        n = n * 31 + Integer.hashCode(this.consecutiveAds);
        n = n * 31 + Integer.hashCode(this.maxConsecutiveAds);
        n = n * 31 + Integer.hashCode(this.cooldownSeconds);
        return n;
    }

    public final boolean equals(Object other) {
        ApiPointWalletDto apiPointWalletDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPointWalletDto)) {
            return false;
        }
        apiPointWalletDto = apiPointWalletDto;
        if (this.balance != apiPointWalletDto.balance) {
            return false;
        }
        if (this.earnedToday != apiPointWalletDto.earnedToday) {
            return false;
        }
        if (this.dailyLimit != apiPointWalletDto.dailyLimit) {
            return false;
        }
        if (this.remainingToday != apiPointWalletDto.remainingToday) {
            return false;
        }
        if (this.consecutiveAds != apiPointWalletDto.consecutiveAds) {
            return false;
        }
        if (this.maxConsecutiveAds != apiPointWalletDto.maxConsecutiveAds) {
            return false;
        }
        return this.cooldownSeconds == apiPointWalletDto.cooldownSeconds;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPointWalletDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiPointWalletDto apiPointWalletDto;
        void var2_2;
        void var1_1;
        output.encodeIntElement(serialDesc, 0, self.balance);
        output.encodeIntElement(serialDesc, 1, self.earnedToday);
        output.encodeIntElement(serialDesc, 2, self.dailyLimit);
        output.encodeIntElement(serialDesc, 3, self.remainingToday);
        output.encodeIntElement(serialDesc, 4, self.consecutiveAds);
        output.encodeIntElement(serialDesc, 5, self.maxConsecutiveAds);
        var1_1.encodeIntElement((SerialDescriptor)var2_2, 6, apiPointWalletDto.cooldownSeconds);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiPointWalletDto(int seen0, int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        void var3_3;
        void var2_2;
        if (127 != (0x7F & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)127, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.balance = var2_2;
        this.earnedToday = var3_3;
        this.dailyLimit = dailyLimit;
        this.remainingToday = remainingToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
        this.cooldownSeconds = cooldownSeconds;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiPointWalletDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

