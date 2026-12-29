/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import com.darkdeveloper.kawaiianimes.ui.points.PointsAdProblem;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0016J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0007H\u00c6\u0003J\t\u0010,\u001a\u00020\u0007H\u00c6\u0003J\t\u0010-\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u00101\u001a\u00020\u0007H\u00c6\u0003J\t\u00102\u001a\u00020\u0007H\u00c6\u0003J\t\u00103\u001a\u00020\u0007H\u00c6\u0003J\u00a4\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00108\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00109\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001d\u00ca\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006:"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "", "currentPoints", "", "earnedToday", "dailyLimit", "isRefreshingPoints", "", "cooldownSeconds", "canEarnPoint", "isEarning", "isAdLoading", "adLoadStage", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "adProblem", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "message", "", "isPremium", "isDailyLimitReached", "isServerStatusLoaded", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;ZIZZZLcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;Ljava/lang/String;ZZZ)V", "getCurrentPoints", "()I", "getEarnedToday", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDailyLimit", "()Z", "getCooldownSeconds", "getCanEarnPoint", "getAdLoadStage", "()Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "getAdProblem", "()Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;ZIZZZLcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;Ljava/lang/String;ZZZ)Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PointsUiState {
    private final int currentPoints;
    private final Integer earnedToday;
    private final Integer dailyLimit;
    private final boolean isRefreshingPoints;
    private final int cooldownSeconds;
    private final boolean canEarnPoint;
    private final boolean isEarning;
    private final boolean isAdLoading;
    private final AdLoadStage adLoadStage;
    private final PointsAdProblem adProblem;
    private final String message;
    private final boolean isPremium;
    private final boolean isDailyLimitReached;
    private final boolean isServerStatusLoaded;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PointsUiState(int currentPoints, Integer earnedToday, Integer dailyLimit, boolean isRefreshingPoints, int cooldownSeconds, boolean canEarnPoint, boolean isEarning, boolean isAdLoading, AdLoadStage adLoadStage, PointsAdProblem adProblem, String message, boolean isPremium2, boolean isDailyLimitReached, boolean isServerStatusLoaded) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.currentPoints = var1_1;
        this.earnedToday = var2_2;
        this.dailyLimit = var3_3;
        this.isRefreshingPoints = isRefreshingPoints;
        this.cooldownSeconds = cooldownSeconds;
        this.canEarnPoint = canEarnPoint;
        this.isEarning = isEarning;
        this.isAdLoading = isAdLoading;
        this.adLoadStage = adLoadStage;
        this.adProblem = adProblem;
        this.message = message;
        this.isPremium = isPremium2;
        this.isDailyLimitReached = isDailyLimitReached;
        this.isServerStatusLoaded = isServerStatusLoaded;
    }

    public /* synthetic */ PointsUiState(int n, Integer n2, Integer n3, boolean bl, int n4, boolean bl2, boolean bl3, boolean bl4, AdLoadStage adLoadStage, PointsAdProblem pointsAdProblem, String string2, boolean bl5, boolean bl6, boolean bl7, int n5) {
        this(0, null, null, false, 0, false, false, false, null, null, null, false, false, false);
    }

    public final int getCurrentPoints() {
        return this.currentPoints;
    }

    public final Integer getEarnedToday() {
        return this.earnedToday;
    }

    public final Integer getDailyLimit() {
        return this.dailyLimit;
    }

    public final boolean isRefreshingPoints() {
        return this.isRefreshingPoints;
    }

    public final int getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    public final boolean getCanEarnPoint() {
        return this.canEarnPoint;
    }

    public final boolean isEarning() {
        return this.isEarning;
    }

    public final boolean isAdLoading() {
        return this.isAdLoading;
    }

    public final AdLoadStage getAdLoadStage() {
        return this.adLoadStage;
    }

    public final PointsAdProblem getAdProblem() {
        return this.adProblem;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean isPremium() {
        return this.isPremium;
    }

    public final boolean isDailyLimitReached() {
        return this.isDailyLimitReached;
    }

    public final boolean isServerStatusLoaded() {
        return this.isServerStatusLoaded;
    }

    private int component1() {
        return this.currentPoints;
    }

    private Integer component2() {
        return this.earnedToday;
    }

    private Integer component3() {
        return this.dailyLimit;
    }

    private boolean component4() {
        return this.isRefreshingPoints;
    }

    private int component5() {
        return this.cooldownSeconds;
    }

    private boolean component6() {
        return this.canEarnPoint;
    }

    private boolean component7() {
        return this.isEarning;
    }

    private boolean component8() {
        return this.isAdLoading;
    }

    private AdLoadStage component9() {
        return this.adLoadStage;
    }

    private PointsAdProblem component10() {
        return this.adProblem;
    }

    private String component11() {
        return this.message;
    }

    private boolean component12() {
        return this.isPremium;
    }

    private boolean component13() {
        return this.isDailyLimitReached;
    }

    private boolean component14() {
        return this.isServerStatusLoaded;
    }

    /*
     * WARNING - void declaration
     */
    private static PointsUiState copy(int currentPoints, Integer earnedToday, Integer dailyLimit, boolean isRefreshingPoints, int cooldownSeconds, boolean canEarnPoint, boolean isEarning, boolean isAdLoading, AdLoadStage adLoadStage, PointsAdProblem adProblem, String message, boolean isPremium2, boolean isDailyLimitReached, boolean isServerStatusLoaded) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        return new PointsUiState(n, (Integer)var1_1, (Integer)var2_2, (boolean)var3_3, cooldownSeconds, canEarnPoint, isEarning, isAdLoading, adLoadStage, adProblem, message, isPremium2, isDailyLimitReached, isServerStatusLoaded);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PointsUiState copy$default$6f433efb(PointsUiState pointsUiState, int n, Integer n2, Integer n3, boolean bl, int n4, boolean bl2, boolean bl3, boolean bl4, AdLoadStage enum_, PointsAdProblem object, String string2, boolean bl5, boolean bl6, boolean bl7, int n5) {
        boolean bl8;
        boolean bl9;
        boolean bl10;
        String string3;
        Object object2;
        Enum enum_2;
        boolean bl11;
        boolean bl12;
        boolean bl13;
        boolean bl14;
        boolean bl15;
        void var15_22;
        if ((var15_22 & 1) != 0) {
            n = pointsUiState.currentPoints;
        }
        if ((var15_22 & 2) != 0) {
            n2 = pointsUiState.earnedToday;
        }
        if ((var15_22 & 4) != 0) {
            n3 = pointsUiState.dailyLimit;
        }
        if ((var15_22 & 8) != 0) {
            bl15 = pointsUiState.isRefreshingPoints;
        }
        if ((var15_22 & 0x10) != 0) {
            bl14 = pointsUiState.cooldownSeconds;
        }
        if ((var15_22 & 0x20) != 0) {
            bl13 = pointsUiState.canEarnPoint;
        }
        if ((var15_22 & 0x40) != 0) {
            bl12 = pointsUiState.isEarning;
        }
        if ((var15_22 & 0x80) != 0) {
            bl11 = pointsUiState.isAdLoading;
        }
        if ((var15_22 & 0x100) != 0) {
            enum_2 = pointsUiState.adLoadStage;
        }
        if ((var15_22 & 0x200) != 0) {
            object2 = pointsUiState.adProblem;
        }
        if ((var15_22 & 0x400) != 0) {
            string3 = pointsUiState.message;
        }
        if ((var15_22 & 0x800) != 0) {
            bl10 = pointsUiState.isPremium;
        }
        if ((var15_22 & 0x1000) != 0) {
            bl9 = pointsUiState.isDailyLimitReached;
        }
        if ((var15_22 & 0x2000) != 0) {
            bl8 = pointsUiState.isServerStatusLoaded;
        }
        Integer n6 = n2;
        boolean bl16 = bl14;
        boolean bl17 = bl13;
        boolean bl18 = bl12;
        AdLoadStage adLoadStage = enum_2;
        PointsAdProblem pointsAdProblem = object2;
        boolean bl19 = bl10;
        boolean bl20 = bl9;
        bl9 = bl8;
        bl10 = bl20;
        boolean bl21 = bl19;
        object2 = string3;
        enum_2 = pointsAdProblem;
        AdLoadStage adLoadStage2 = adLoadStage;
        bl12 = bl11;
        bl13 = bl18;
        bl14 = bl17;
        boolean bl22 = bl16;
        boolean bl142 = bl15;
        n2 = n3;
        Integer n8 = n6;
        int n9 = n;
        return new PointsUiState(n9, n8, n2, bl142, bl22 ? 1 : 0, bl14, bl13, bl12, adLoadStage2, (PointsAdProblem)enum_2, (String)object2, bl21, bl10, bl9);
    }

    public final String toString() {
        return "PointsUiState(currentPoints=" + this.currentPoints + ", earnedToday=" + this.earnedToday + ", dailyLimit=" + this.dailyLimit + ", isRefreshingPoints=" + this.isRefreshingPoints + ", cooldownSeconds=" + this.cooldownSeconds + ", canEarnPoint=" + this.canEarnPoint + ", isEarning=" + this.isEarning + ", isAdLoading=" + this.isAdLoading + ", adLoadStage=" + this.adLoadStage + ", adProblem=" + this.adProblem + ", message=" + this.message + ", isPremium=" + this.isPremium + ", isDailyLimitReached=" + this.isDailyLimitReached + ", isServerStatusLoaded=" + this.isServerStatusLoaded + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.currentPoints);
        n = n * 31 + (this.earnedToday == null ? 0 : ((Object)this.earnedToday).hashCode());
        n = n * 31 + (this.dailyLimit == null ? 0 : ((Object)this.dailyLimit).hashCode());
        n = n * 31 + Boolean.hashCode(this.isRefreshingPoints);
        n = n * 31 + Integer.hashCode(this.cooldownSeconds);
        n = n * 31 + Boolean.hashCode(this.canEarnPoint);
        n = n * 31 + Boolean.hashCode(this.isEarning);
        n = n * 31 + Boolean.hashCode(this.isAdLoading);
        n = n * 31 + (this.adLoadStage == null ? 0 : this.adLoadStage.hashCode());
        n = n * 31 + (this.adProblem == null ? 0 : this.adProblem.hashCode());
        n = n * 31 + (this.message == null ? 0 : this.message.hashCode());
        n = n * 31 + Boolean.hashCode(this.isPremium);
        n = n * 31 + Boolean.hashCode(this.isDailyLimitReached);
        n = n * 31 + Boolean.hashCode(this.isServerStatusLoaded);
        return n;
    }

    public final boolean equals(Object other) {
        PointsUiState pointsUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsUiState)) {
            return false;
        }
        pointsUiState = pointsUiState;
        if (this.currentPoints != pointsUiState.currentPoints) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.earnedToday, (Object)pointsUiState.earnedToday)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dailyLimit, (Object)pointsUiState.dailyLimit)) {
            return false;
        }
        if (this.isRefreshingPoints != pointsUiState.isRefreshingPoints) {
            return false;
        }
        if (this.cooldownSeconds != pointsUiState.cooldownSeconds) {
            return false;
        }
        if (this.canEarnPoint != pointsUiState.canEarnPoint) {
            return false;
        }
        if (this.isEarning != pointsUiState.isEarning) {
            return false;
        }
        if (this.isAdLoading != pointsUiState.isAdLoading) {
            return false;
        }
        if (this.adLoadStage != pointsUiState.adLoadStage) {
            return false;
        }
        if (this.adProblem != pointsUiState.adProblem) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)pointsUiState.message)) {
            return false;
        }
        if (this.isPremium != pointsUiState.isPremium) {
            return false;
        }
        if (this.isDailyLimitReached != pointsUiState.isDailyLimitReached) {
            return false;
        }
        return this.isServerStatusLoaded == pointsUiState.isServerStatusLoaded;
    }

    public PointsUiState() {
        this(0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 16383);
    }
}

