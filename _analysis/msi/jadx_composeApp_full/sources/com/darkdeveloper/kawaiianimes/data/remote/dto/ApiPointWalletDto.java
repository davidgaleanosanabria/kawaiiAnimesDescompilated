package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003JO\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J)\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001b\u0002\b=¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0011R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0011R*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0011R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0011R*\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0011Ê\u0001\u0002\bAÊ\u0001\f\bB\u0012\b\bC\u0012\u0004\b\u0003\u0010\u0002¨\u0006@"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "", "balance", "", "earnedToday", "dailyLimit", "remainingToday", "consecutiveAds", "maxConsecutiveAds", "cooldownSeconds", "<init>", "(IIIIIII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIIIIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBalance", "()I", "getEarnedToday$annotations", "()V", "getEarnedToday", "Lkotlinx/serialization/SerialName;", "value", "earned_today", "getDailyLimit$annotations", "getDailyLimit", "daily_limit", "getRemainingToday$annotations", "getRemainingToday", "remaining_today", "getConsecutiveAds$annotations", "getConsecutiveAds", "consecutive_ads", "getMaxConsecutiveAds$annotations", "getMaxConsecutiveAds", "max_consecutive_ads", "getCooldownSeconds$annotations", "getCooldownSeconds", "cooldown_seconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiPointWalletDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int balance;
    private final int earnedToday;
    private final int dailyLimit;
    private final int remainingToday;
    private final int consecutiveAds;
    private final int maxConsecutiveAds;
    private final int cooldownSeconds;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getEarnedToday$annotations() {
    }

    private static /* synthetic */ void getDailyLimit$annotations() {
    }

    private static /* synthetic */ void getRemainingToday$annotations() {
    }

    private static /* synthetic */ void getConsecutiveAds$annotations() {
    }

    private static /* synthetic */ void getMaxConsecutiveAds$annotations() {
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

    private static ApiPointWalletDto copy(int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        return new ApiPointWalletDto(balance, earnedToday, dailyLimit, remainingToday, consecutiveAds, maxConsecutiveAds, cooldownSeconds);
    }

    public final String toString() {
        return "ApiPointWalletDto(balance=" + this.balance + ", earnedToday=" + this.earnedToday + ", dailyLimit=" + this.dailyLimit + ", remainingToday=" + this.remainingToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ", cooldownSeconds=" + this.cooldownSeconds + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.balance) * 31) + Integer.hashCode(this.earnedToday)) * 31) + Integer.hashCode(this.dailyLimit)) * 31) + Integer.hashCode(this.remainingToday)) * 31) + Integer.hashCode(this.consecutiveAds)) * 31) + Integer.hashCode(this.maxConsecutiveAds)) * 31) + Integer.hashCode(this.cooldownSeconds);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPointWalletDto)) {
            return false;
        }
        ApiPointWalletDto apiPointWalletDto = (ApiPointWalletDto) other;
        return this.balance == apiPointWalletDto.balance && this.earnedToday == apiPointWalletDto.earnedToday && this.dailyLimit == apiPointWalletDto.dailyLimit && this.remainingToday == apiPointWalletDto.remainingToday && this.consecutiveAds == apiPointWalletDto.consecutiveAds && this.maxConsecutiveAds == apiPointWalletDto.maxConsecutiveAds && this.cooldownSeconds == apiPointWalletDto.cooldownSeconds;
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiPointWalletDto> serializer() {
            return ApiPointWalletDto$$serializer.INSTANCE;
        }
    }

    private ApiPointWalletDto(int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        this.balance = balance;
        this.earnedToday = earnedToday;
        this.dailyLimit = dailyLimit;
        this.remainingToday = remainingToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
        this.cooldownSeconds = cooldownSeconds;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPointWalletDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.balance);
        output.encodeIntElement(serialDesc, 1, self.earnedToday);
        output.encodeIntElement(serialDesc, 2, self.dailyLimit);
        output.encodeIntElement(serialDesc, 3, self.remainingToday);
        output.encodeIntElement(serialDesc, 4, self.consecutiveAds);
        output.encodeIntElement(serialDesc, 5, self.maxConsecutiveAds);
        output.encodeIntElement(serialDesc, 6, self.cooldownSeconds);
    }

    public /* synthetic */ ApiPointWalletDto(int seen0, int balance, int earnedToday, int dailyLimit, int remainingToday, int consecutiveAds, int maxConsecutiveAds, int cooldownSeconds) {
        if (127 != (127 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 127, ApiPointWalletDto$$serializer.INSTANCE.getDescriptor());
        }
        this.balance = balance;
        this.earnedToday = earnedToday;
        this.dailyLimit = dailyLimit;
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

    public final int getDailyLimit() {
        return this.dailyLimit;
    }

    public final int getRemainingToday() {
        return this.remainingToday;
    }

    public final int getConsecutiveAds() {
        return this.consecutiveAds;
    }

    public final int getMaxConsecutiveAds() {
        return this.maxConsecutiveAds;
    }

    public final int getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    private static /* synthetic */ ApiPointWalletDto copy$default$984ac9b(ApiPointWalletDto apiPointWalletDto, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if ((i8 & 1) != 0) {
            i = apiPointWalletDto.balance;
        }
        if ((i8 & 2) != 0) {
            i2 = apiPointWalletDto.earnedToday;
        }
        if ((i8 & 4) != 0) {
            i3 = apiPointWalletDto.dailyLimit;
        }
        if ((i8 & 8) != 0) {
            i4 = apiPointWalletDto.remainingToday;
        }
        if ((i8 & 16) != 0) {
            i5 = apiPointWalletDto.consecutiveAds;
        }
        if ((i8 & 32) != 0) {
            i6 = apiPointWalletDto.maxConsecutiveAds;
        }
        if ((i8 & 64) != 0) {
            i7 = apiPointWalletDto.cooldownSeconds;
        }
        return new ApiPointWalletDto(i, i2, i3, i4, i5, i6, i7);
    }
}
