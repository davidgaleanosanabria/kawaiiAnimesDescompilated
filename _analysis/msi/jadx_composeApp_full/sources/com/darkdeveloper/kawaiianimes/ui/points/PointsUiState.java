package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointsViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsUiState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J¤\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001dÊ\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002¨\u0006:"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "", "currentPoints", "", "earnedToday", "dailyLimit", "isRefreshingPoints", "", "cooldownSeconds", "canEarnPoint", "isEarning", "isAdLoading", "adLoadStage", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "adProblem", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "message", "", "isPremium", "isDailyLimitReached", "isServerStatusLoaded", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;ZIZZZLcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;Ljava/lang/String;ZZZ)V", "getCurrentPoints", "()I", "getEarnedToday", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDailyLimit", "()Z", "getCooldownSeconds", "getCanEarnPoint", "getAdLoadStage", "()Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "getAdProblem", "()Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;ZIZZZLcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;Ljava/lang/String;ZZZ)Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PointsUiState {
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

    private static PointsUiState copy(int currentPoints, Integer earnedToday, Integer dailyLimit, boolean isRefreshingPoints, int cooldownSeconds, boolean canEarnPoint, boolean isEarning, boolean isAdLoading, AdLoadStage adLoadStage, PointsAdProblem adProblem, String message, boolean isPremium, boolean isDailyLimitReached, boolean isServerStatusLoaded) {
        return new PointsUiState(currentPoints, earnedToday, dailyLimit, isRefreshingPoints, cooldownSeconds, canEarnPoint, isEarning, isAdLoading, adLoadStage, adProblem, message, isPremium, isDailyLimitReached, isServerStatusLoaded);
    }

    public final String toString() {
        return "PointsUiState(currentPoints=" + this.currentPoints + ", earnedToday=" + this.earnedToday + ", dailyLimit=" + this.dailyLimit + ", isRefreshingPoints=" + this.isRefreshingPoints + ", cooldownSeconds=" + this.cooldownSeconds + ", canEarnPoint=" + this.canEarnPoint + ", isEarning=" + this.isEarning + ", isAdLoading=" + this.isAdLoading + ", adLoadStage=" + this.adLoadStage + ", adProblem=" + this.adProblem + ", message=" + this.message + ", isPremium=" + this.isPremium + ", isDailyLimitReached=" + this.isDailyLimitReached + ", isServerStatusLoaded=" + this.isServerStatusLoaded + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((Integer.hashCode(this.currentPoints) * 31) + (this.earnedToday == null ? 0 : this.earnedToday.hashCode())) * 31) + (this.dailyLimit == null ? 0 : this.dailyLimit.hashCode())) * 31) + Boolean.hashCode(this.isRefreshingPoints)) * 31) + Integer.hashCode(this.cooldownSeconds)) * 31) + Boolean.hashCode(this.canEarnPoint)) * 31) + Boolean.hashCode(this.isEarning)) * 31) + Boolean.hashCode(this.isAdLoading)) * 31) + (this.adLoadStage == null ? 0 : this.adLoadStage.hashCode())) * 31) + (this.adProblem == null ? 0 : this.adProblem.hashCode())) * 31) + (this.message == null ? 0 : this.message.hashCode())) * 31) + Boolean.hashCode(this.isPremium)) * 31) + Boolean.hashCode(this.isDailyLimitReached)) * 31) + Boolean.hashCode(this.isServerStatusLoaded);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsUiState)) {
            return false;
        }
        PointsUiState pointsUiState = (PointsUiState) other;
        return this.currentPoints == pointsUiState.currentPoints && Intrinsics.areEqual(this.earnedToday, pointsUiState.earnedToday) && Intrinsics.areEqual(this.dailyLimit, pointsUiState.dailyLimit) && this.isRefreshingPoints == pointsUiState.isRefreshingPoints && this.cooldownSeconds == pointsUiState.cooldownSeconds && this.canEarnPoint == pointsUiState.canEarnPoint && this.isEarning == pointsUiState.isEarning && this.isAdLoading == pointsUiState.isAdLoading && this.adLoadStage == pointsUiState.adLoadStage && this.adProblem == pointsUiState.adProblem && Intrinsics.areEqual(this.message, pointsUiState.message) && this.isPremium == pointsUiState.isPremium && this.isDailyLimitReached == pointsUiState.isDailyLimitReached && this.isServerStatusLoaded == pointsUiState.isServerStatusLoaded;
    }

    public PointsUiState() {
        this(0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 16383);
    }

    private PointsUiState(int currentPoints, Integer earnedToday, Integer dailyLimit, boolean isRefreshingPoints, int cooldownSeconds, boolean canEarnPoint, boolean isEarning, boolean isAdLoading, AdLoadStage adLoadStage, PointsAdProblem adProblem, String message, boolean isPremium, boolean isDailyLimitReached, boolean isServerStatusLoaded) {
        this.currentPoints = currentPoints;
        this.earnedToday = earnedToday;
        this.dailyLimit = dailyLimit;
        this.isRefreshingPoints = isRefreshingPoints;
        this.cooldownSeconds = cooldownSeconds;
        this.canEarnPoint = canEarnPoint;
        this.isEarning = isEarning;
        this.isAdLoading = isAdLoading;
        this.adLoadStage = adLoadStage;
        this.adProblem = adProblem;
        this.message = message;
        this.isPremium = isPremium;
        this.isDailyLimitReached = isDailyLimitReached;
        this.isServerStatusLoaded = isServerStatusLoaded;
    }

    public /* synthetic */ PointsUiState(int i, Integer num, Integer num2, boolean z, int i2, boolean z2, boolean z3, boolean z4, AdLoadStage adLoadStage, PointsAdProblem pointsAdProblem, String str, boolean z5, boolean z6, boolean z7, int i3) {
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

    public static /* synthetic */ PointsUiState copy$default$6f433efb(PointsUiState pointsUiState, int i, Integer num, Integer num2, boolean z, int i2, boolean z2, boolean z3, boolean z4, AdLoadStage adLoadStage, PointsAdProblem pointsAdProblem, String str, boolean z5, boolean z6, boolean z7, int i3) {
        if ((i3 & 1) != 0) {
            i = pointsUiState.currentPoints;
        }
        if ((i3 & 2) != 0) {
            num = pointsUiState.earnedToday;
        }
        if ((i3 & 4) != 0) {
            num2 = pointsUiState.dailyLimit;
        }
        if ((i3 & 8) != 0) {
            z = pointsUiState.isRefreshingPoints;
        }
        if ((i3 & 16) != 0) {
            i2 = pointsUiState.cooldownSeconds;
        }
        if ((i3 & 32) != 0) {
            z2 = pointsUiState.canEarnPoint;
        }
        if ((i3 & 64) != 0) {
            z3 = pointsUiState.isEarning;
        }
        if ((i3 & 128) != 0) {
            z4 = pointsUiState.isAdLoading;
        }
        if ((i3 & 256) != 0) {
            adLoadStage = pointsUiState.adLoadStage;
        }
        if ((i3 & 512) != 0) {
            pointsAdProblem = pointsUiState.adProblem;
        }
        if ((i3 & 1024) != 0) {
            str = pointsUiState.message;
        }
        if ((i3 & 2048) != 0) {
            z5 = pointsUiState.isPremium;
        }
        if ((i3 & 4096) != 0) {
            z6 = pointsUiState.isDailyLimitReached;
        }
        if ((i3 & 8192) != 0) {
            z7 = pointsUiState.isServerStatusLoaded;
        }
        return new PointsUiState(i, num, num2, z, i2, z2, z3, z4, adLoadStage, pointsAdProblem, str, z5, z6, z7);
    }
}
