package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointsStatus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/PointsStatus.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "cooldownSeconds", "", "dailyLimit", "earnedToday", "leftToday", "consecutiveAds", "maxConsecutiveAds", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;IIIIII)V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "getCooldownSeconds", "()I", "getDailyLimit", "getEarnedToday", "getLeftToday", "getConsecutiveAds", "getMaxConsecutiveAds", "isDailyLimitReached", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PointsStatus {
    private final User user;
    private final int cooldownSeconds;
    private final int dailyLimit;
    private final int earnedToday;
    private final int leftToday;
    private final int consecutiveAds;
    private final int maxConsecutiveAds;

    @JvmField
    private static int $stable;

    private User component1() {
        return this.user;
    }

    private int component2() {
        return this.cooldownSeconds;
    }

    private int component3() {
        return this.dailyLimit;
    }

    private int component4() {
        return this.earnedToday;
    }

    private int component5() {
        return this.leftToday;
    }

    private int component6() {
        return this.consecutiveAds;
    }

    private int component7() {
        return this.maxConsecutiveAds;
    }

    private static PointsStatus copy(User user, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        Intrinsics.checkNotNullParameter(user, "user");
        return new PointsStatus(user, cooldownSeconds, dailyLimit, earnedToday, leftToday, consecutiveAds, maxConsecutiveAds);
    }

    public final String toString() {
        return "PointsStatus(user=" + this.user + ", cooldownSeconds=" + this.cooldownSeconds + ", dailyLimit=" + this.dailyLimit + ", earnedToday=" + this.earnedToday + ", leftToday=" + this.leftToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ")";
    }

    public final int hashCode() {
        return (((((((((((this.user.hashCode() * 31) + Integer.hashCode(this.cooldownSeconds)) * 31) + Integer.hashCode(this.dailyLimit)) * 31) + Integer.hashCode(this.earnedToday)) * 31) + Integer.hashCode(this.leftToday)) * 31) + Integer.hashCode(this.consecutiveAds)) * 31) + Integer.hashCode(this.maxConsecutiveAds);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsStatus)) {
            return false;
        }
        PointsStatus pointsStatus = (PointsStatus) other;
        return Intrinsics.areEqual(this.user, pointsStatus.user) && this.cooldownSeconds == pointsStatus.cooldownSeconds && this.dailyLimit == pointsStatus.dailyLimit && this.earnedToday == pointsStatus.earnedToday && this.leftToday == pointsStatus.leftToday && this.consecutiveAds == pointsStatus.consecutiveAds && this.maxConsecutiveAds == pointsStatus.maxConsecutiveAds;
    }

    static {
        int i = User.$stable;
    }

    public PointsStatus(User user, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.user = user;
        this.cooldownSeconds = cooldownSeconds;
        this.dailyLimit = dailyLimit;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
    }

    private /* synthetic */ PointsStatus(User user, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this(user, i, i2, i3, i4, (i7 & 32) != 0 ? 0 : i5, (i7 & 64) != 0 ? 2 : i6);
    }

    public final User getUser() {
        return this.user;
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

    private int getLeftToday() {
        return this.leftToday;
    }

    private int getConsecutiveAds() {
        return this.consecutiveAds;
    }

    private int getMaxConsecutiveAds() {
        return this.maxConsecutiveAds;
    }

    public final boolean isDailyLimitReached() {
        return this.dailyLimit > 0 && this.earnedToday >= this.dailyLimit && this.leftToday <= 0;
    }

    private static /* synthetic */ PointsStatus copy$default$1286dd3a(PointsStatus pointsStatus, User user, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if ((i7 & 1) != 0) {
            user = pointsStatus.user;
        }
        if ((i7 & 2) != 0) {
            i = pointsStatus.cooldownSeconds;
        }
        if ((i7 & 4) != 0) {
            i2 = pointsStatus.dailyLimit;
        }
        if ((i7 & 8) != 0) {
            i3 = pointsStatus.earnedToday;
        }
        if ((i7 & 16) != 0) {
            i4 = pointsStatus.leftToday;
        }
        if ((i7 & 32) != 0) {
            i5 = pointsStatus.consecutiveAds;
        }
        if ((i7 & 64) != 0) {
            i6 = pointsStatus.maxConsecutiveAds;
        }
        User user2 = user;
        Intrinsics.checkNotNullParameter(user2, "user");
        return new PointsStatus(user2, i, i2, i3, i4, i5, i6);
    }
}
