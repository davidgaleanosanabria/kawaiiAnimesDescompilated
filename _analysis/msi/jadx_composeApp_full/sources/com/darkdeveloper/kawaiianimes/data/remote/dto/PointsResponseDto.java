package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: PointsResponseDto.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0002EFBY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J[\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010:\u001a\u00020;HÖ\u0081\u0004J)\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001b\u0002\bD¢\u0006\u0002\bCR,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001aR*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u001aR*\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u001aR*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u001aR*\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b()¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u001aR*\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(,¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u001aÊ\u0001\u0002\bHÊ\u0001\f\bI\u0012\b\bJ\u0012\u0004\b\u0003\u0010\u0000¨\u0006G"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "", "user", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "balance", "", "cooldownSeconds", "dailyLimit", "earnedToday", "leftToday", "consecutiveAds", "maxConsecutiveAds", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;IIIIIII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;IIIIIIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUser$annotations", "()V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "Lkotlinx/serialization/SerialName;", "value", "u", "getBalance", "()I", "getCooldownSeconds$annotations", "getCooldownSeconds", "cd", "getDailyLimit$annotations", "getDailyLimit", "limit", "getEarnedToday$annotations", "getEarnedToday", "earned_today", "getLeftToday$annotations", "getLeftToday", "left_today", "getConsecutiveAds$annotations", "getConsecutiveAds", "consecutive_ads", "getMaxConsecutiveAds$annotations", "getMaxConsecutiveAds", "max_consecutive_ads", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PointsResponseDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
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

    private static /* synthetic */ void getUser$annotations() {
    }

    private static /* synthetic */ void getCooldownSeconds$annotations() {
    }

    private static /* synthetic */ void getDailyLimit$annotations() {
    }

    private static /* synthetic */ void getEarnedToday$annotations() {
    }

    private static /* synthetic */ void getLeftToday$annotations() {
    }

    private static /* synthetic */ void getConsecutiveAds$annotations() {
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

    private static PointsResponseDto copy(UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        return new PointsResponseDto(user, balance, cooldownSeconds, dailyLimit, earnedToday, leftToday, consecutiveAds, maxConsecutiveAds);
    }

    public final String toString() {
        return "PointsResponseDto(user=" + this.user + ", balance=" + this.balance + ", cooldownSeconds=" + this.cooldownSeconds + ", dailyLimit=" + this.dailyLimit + ", earnedToday=" + this.earnedToday + ", leftToday=" + this.leftToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ")";
    }

    public final int hashCode() {
        return ((((((((((((((this.user == null ? 0 : this.user.hashCode()) * 31) + Integer.hashCode(this.balance)) * 31) + Integer.hashCode(this.cooldownSeconds)) * 31) + Integer.hashCode(this.dailyLimit)) * 31) + Integer.hashCode(this.earnedToday)) * 31) + Integer.hashCode(this.leftToday)) * 31) + Integer.hashCode(this.consecutiveAds)) * 31) + Integer.hashCode(this.maxConsecutiveAds);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsResponseDto)) {
            return false;
        }
        PointsResponseDto pointsResponseDto = (PointsResponseDto) other;
        return Intrinsics.areEqual(this.user, pointsResponseDto.user) && this.balance == pointsResponseDto.balance && this.cooldownSeconds == pointsResponseDto.cooldownSeconds && this.dailyLimit == pointsResponseDto.dailyLimit && this.earnedToday == pointsResponseDto.earnedToday && this.leftToday == pointsResponseDto.leftToday && this.consecutiveAds == pointsResponseDto.consecutiveAds && this.maxConsecutiveAds == pointsResponseDto.maxConsecutiveAds;
    }

    public PointsResponseDto() {
        this((UserDto) null, 0, 0, 0, 0, 0, 0, 0, 255);
    }

    static {
        int i = UserDto.$stable;
    }

    /* JADX INFO: compiled from: PointsResponseDto.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PointsResponseDto> serializer() {
            return PointsResponseDto$$serializer.INSTANCE;
        }
    }

    public PointsResponseDto(UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        this.user = user;
        this.balance = balance;
        this.cooldownSeconds = cooldownSeconds;
        this.dailyLimit = dailyLimit;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PointsResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || self.user != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 0, UserDto$$serializer.INSTANCE, self.user);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || self.balance != 0;
        if (z2) {
            output.encodeIntElement(serialDesc, 1, self.balance);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || self.cooldownSeconds != 0;
        if (z3) {
            output.encodeIntElement(serialDesc, 2, self.cooldownSeconds);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || self.dailyLimit != 20;
        if (z4) {
            output.encodeIntElement(serialDesc, 3, self.dailyLimit);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || self.earnedToday != 0;
        if (z5) {
            output.encodeIntElement(serialDesc, 4, self.earnedToday);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || self.leftToday != 20;
        if (z6) {
            output.encodeIntElement(serialDesc, 5, self.leftToday);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || self.consecutiveAds != 0;
        if (z7) {
            output.encodeIntElement(serialDesc, 6, self.consecutiveAds);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 7) || self.maxConsecutiveAds != 2;
        if (z8) {
            output.encodeIntElement(serialDesc, 7, self.maxConsecutiveAds);
        }
    }

    public /* synthetic */ PointsResponseDto(int seen0, UserDto user, int balance, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, PointsResponseDto$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.user = null;
        } else {
            this.user = user;
        }
        if ((seen0 & 2) == 0) {
            this.balance = 0;
        } else {
            this.balance = balance;
        }
        if ((seen0 & 4) == 0) {
            this.cooldownSeconds = 0;
        } else {
            this.cooldownSeconds = cooldownSeconds;
        }
        if ((seen0 & 8) == 0) {
            this.dailyLimit = 20;
        } else {
            this.dailyLimit = dailyLimit;
        }
        if ((seen0 & 16) == 0) {
            this.earnedToday = 0;
        } else {
            this.earnedToday = earnedToday;
        }
        if ((seen0 & 32) == 0) {
            this.leftToday = 20;
        } else {
            this.leftToday = leftToday;
        }
        if ((seen0 & 64) == 0) {
            this.consecutiveAds = 0;
        } else {
            this.consecutiveAds = consecutiveAds;
        }
        if ((seen0 & 128) == 0) {
            this.maxConsecutiveAds = 2;
        } else {
            this.maxConsecutiveAds = maxConsecutiveAds;
        }
    }

    private /* synthetic */ PointsResponseDto(UserDto userDto, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this(null, 0, 0, 20, 0, 20, 0, 2);
    }

    public final UserDto getUser() {
        return this.user;
    }

    public final int getBalance() {
        return this.balance;
    }

    public final int getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    public final int getDailyLimit() {
        return this.dailyLimit;
    }

    public final int getEarnedToday() {
        return this.earnedToday;
    }

    public final int getLeftToday() {
        return this.leftToday;
    }

    public final int getConsecutiveAds() {
        return this.consecutiveAds;
    }

    public final int getMaxConsecutiveAds() {
        return this.maxConsecutiveAds;
    }

    private static /* synthetic */ PointsResponseDto copy$default$5ddc524f(PointsResponseDto pointsResponseDto, UserDto userDto, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if ((i8 & 1) != 0) {
            userDto = pointsResponseDto.user;
        }
        if ((i8 & 2) != 0) {
            i = pointsResponseDto.balance;
        }
        if ((i8 & 4) != 0) {
            i2 = pointsResponseDto.cooldownSeconds;
        }
        if ((i8 & 8) != 0) {
            i3 = pointsResponseDto.dailyLimit;
        }
        if ((i8 & 16) != 0) {
            i4 = pointsResponseDto.earnedToday;
        }
        if ((i8 & 32) != 0) {
            i5 = pointsResponseDto.leftToday;
        }
        if ((i8 & 64) != 0) {
            i6 = pointsResponseDto.consecutiveAds;
        }
        if ((i8 & 128) != 0) {
            i7 = pointsResponseDto.maxConsecutiveAds;
        }
        return new PointsResponseDto(userDto, i, i2, i3, i4, i5, i6, i7);
    }
}
