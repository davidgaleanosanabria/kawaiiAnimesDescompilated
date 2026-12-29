/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010#\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010$\u001a\u00020%H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "cooldownSeconds", "", "dailyLimit", "earnedToday", "leftToday", "consecutiveAds", "maxConsecutiveAds", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;IIIIII)V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "getCooldownSeconds", "()I", "getDailyLimit", "getEarnedToday", "getLeftToday", "getConsecutiveAds", "getMaxConsecutiveAds", "isDailyLimitReached", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PointsStatus {
    private final User user;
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
    public PointsStatus(User user, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.user = var1_1;
        this.cooldownSeconds = var2_2;
        this.dailyLimit = var3_3;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.consecutiveAds = consecutiveAds;
        this.maxConsecutiveAds = maxConsecutiveAds;
    }

    private /* synthetic */ PointsStatus(User user, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if ((n7 & 0x20) != 0) {
            n5 = 0;
        }
        if ((n7 & 0x40) != 0) {
            n6 = 2;
        }
        this(user, n, n2, n3, n4, n5, n6);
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

    /*
     * WARNING - void declaration
     */
    private static PointsStatus copy(User user, int cooldownSeconds, int dailyLimit, int earnedToday, int leftToday, int consecutiveAds, int maxConsecutiveAds) {
        void var3_3;
        void var2_2;
        void var1_1;
        User user2;
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new PointsStatus(user2, (int)var1_1, (int)var2_2, (int)var3_3, leftToday, consecutiveAds, maxConsecutiveAds);
    }

    private static /* synthetic */ PointsStatus copy$default$1286dd3a(PointsStatus object, User user, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if ((n7 & 1) != 0) {
            user = ((PointsStatus)object).user;
        }
        if ((n7 & 2) != 0) {
            n = ((PointsStatus)object).cooldownSeconds;
        }
        if ((n7 & 4) != 0) {
            n2 = ((PointsStatus)object).dailyLimit;
        }
        if ((n7 & 8) != 0) {
            n3 = ((PointsStatus)object).earnedToday;
        }
        if ((n7 & 0x10) != 0) {
            n4 = ((PointsStatus)object).leftToday;
        }
        if ((n7 & 0x20) != 0) {
            n5 = ((PointsStatus)object).consecutiveAds;
        }
        if ((n7 & 0x40) != 0) {
            n6 = ((PointsStatus)object).maxConsecutiveAds;
        }
        int n8 = n;
        int n9 = n2;
        int n10 = n3;
        int n11 = n4;
        int n12 = n5;
        n5 = n6;
        n4 = n12;
        n3 = n11;
        n2 = n10;
        n = n9;
        int n13 = n8;
        object = user;
        Intrinsics.checkNotNullParameter((Object)object, (String)"user");
        return new PointsStatus((User)object, n13, n, n2, n3, n4, n5);
    }

    public final String toString() {
        return "PointsStatus(user=" + this.user + ", cooldownSeconds=" + this.cooldownSeconds + ", dailyLimit=" + this.dailyLimit + ", earnedToday=" + this.earnedToday + ", leftToday=" + this.leftToday + ", consecutiveAds=" + this.consecutiveAds + ", maxConsecutiveAds=" + this.maxConsecutiveAds + ")";
    }

    public final int hashCode() {
        int n = this.user.hashCode();
        n = n * 31 + Integer.hashCode(this.cooldownSeconds);
        n = n * 31 + Integer.hashCode(this.dailyLimit);
        n = n * 31 + Integer.hashCode(this.earnedToday);
        n = n * 31 + Integer.hashCode(this.leftToday);
        n = n * 31 + Integer.hashCode(this.consecutiveAds);
        n = n * 31 + Integer.hashCode(this.maxConsecutiveAds);
        return n;
    }

    public final boolean equals(Object other) {
        PointsStatus pointsStatus;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsStatus)) {
            return false;
        }
        pointsStatus = pointsStatus;
        if (!Intrinsics.areEqual((Object)this.user, (Object)pointsStatus.user)) {
            return false;
        }
        if (this.cooldownSeconds != pointsStatus.cooldownSeconds) {
            return false;
        }
        if (this.dailyLimit != pointsStatus.dailyLimit) {
            return false;
        }
        if (this.earnedToday != pointsStatus.earnedToday) {
            return false;
        }
        if (this.leftToday != pointsStatus.leftToday) {
            return false;
        }
        if (this.consecutiveAds != pointsStatus.consecutiveAds) {
            return false;
        }
        return this.maxConsecutiveAds == pointsStatus.maxConsecutiveAds;
    }
}

