package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Player.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JF\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\tHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!Ê\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002¨\u0006-"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "animeName", "", "animePoster", "animeBanner", "nextEpisodeNumber", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "getNextEpisodeNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "resumeEpisodeNumber", "getResumeEpisodeNumber", "()I", "waitingForNextEpisode", "", "getWaitingForNextEpisode", "()Z", "episodeLabel", "getEpisodeLabel", "progressPercent", "", "getProgressPercent", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class KeepWatchingItem {
    private final WatchProgress progress;
    private final String animeName;
    private final String animePoster;
    private final String animeBanner;
    private final Integer nextEpisodeNumber;

    @JvmField
    public static final int $stable = 0;

    private WatchProgress component1() {
        return this.progress;
    }

    private String component2() {
        return this.animeName;
    }

    private String component3() {
        return this.animePoster;
    }

    private String component4() {
        return this.animeBanner;
    }

    private Integer component5() {
        return this.nextEpisodeNumber;
    }

    private static KeepWatchingItem copy(WatchProgress progress, String animeName, String animePoster, String animeBanner, Integer nextEpisodeNumber) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        return new KeepWatchingItem(progress, animeName, animePoster, animeBanner, nextEpisodeNumber);
    }

    public final String toString() {
        return "KeepWatchingItem(progress=" + this.progress + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", animeBanner=" + this.animeBanner + ", nextEpisodeNumber=" + this.nextEpisodeNumber + ")";
    }

    public final int hashCode() {
        return (((((((this.progress.hashCode() * 31) + this.animeName.hashCode()) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + (this.animeBanner == null ? 0 : this.animeBanner.hashCode())) * 31) + (this.nextEpisodeNumber == null ? 0 : this.nextEpisodeNumber.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeepWatchingItem)) {
            return false;
        }
        KeepWatchingItem keepWatchingItem = (KeepWatchingItem) other;
        return Intrinsics.areEqual(this.progress, keepWatchingItem.progress) && Intrinsics.areEqual(this.animeName, keepWatchingItem.animeName) && Intrinsics.areEqual(this.animePoster, keepWatchingItem.animePoster) && Intrinsics.areEqual(this.animeBanner, keepWatchingItem.animeBanner) && Intrinsics.areEqual(this.nextEpisodeNumber, keepWatchingItem.nextEpisodeNumber);
    }

    public KeepWatchingItem(WatchProgress progress, String animeName, String animePoster, String animeBanner, Integer nextEpisodeNumber) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        this.progress = progress;
        this.animeName = animeName;
        this.animePoster = animePoster;
        this.animeBanner = animeBanner;
        this.nextEpisodeNumber = nextEpisodeNumber;
    }

    private /* synthetic */ KeepWatchingItem(WatchProgress watchProgress, String str, String str2, String str3, Integer num, int i) {
        this(watchProgress, str, str2, str3, (i & 16) != 0 ? null : num);
    }

    public final WatchProgress getProgress() {
        return this.progress;
    }

    public final String getAnimeName() {
        return this.animeName;
    }

    public final String getAnimePoster() {
        return this.animePoster;
    }

    public final String getAnimeBanner() {
        return this.animeBanner;
    }

    private Integer getNextEpisodeNumber() {
        return this.nextEpisodeNumber;
    }

    public final int getResumeEpisodeNumber() {
        if (this.progress.getCompleted()) {
            Integer num = this.nextEpisodeNumber;
            if (num != null) {
                return num.intValue();
            }
        }
        return this.progress.getEpisodeNumber();
    }

    public final boolean getWaitingForNextEpisode() {
        return this.progress.getCompleted() && this.nextEpisodeNumber == null;
    }

    public final String getEpisodeLabel() {
        if (getWaitingForNextEpisode()) {
            return "Al día · Episodio " + this.progress.getEpisodeNumber() + " completado";
        }
        return this.progress.getCompleted() ? "Ver capítulo " + getResumeEpisodeNumber() : "Episodio " + this.progress.getEpisodeNumber();
    }

    public final float getProgressPercent() {
        if (getWaitingForNextEpisode()) {
            return 1.0f;
        }
        if (this.progress.getCompleted()) {
            return 0.0f;
        }
        return this.progress.getProgressPercent();
    }

    private static /* synthetic */ KeepWatchingItem copy$default$718e7d36(KeepWatchingItem keepWatchingItem, WatchProgress watchProgress, String str, String str2, String str3, Integer num, int i) {
        if ((i & 1) != 0) {
            watchProgress = keepWatchingItem.progress;
        }
        if ((i & 2) != 0) {
            str = keepWatchingItem.animeName;
        }
        if ((i & 4) != 0) {
            str2 = keepWatchingItem.animePoster;
        }
        if ((i & 8) != 0) {
            str3 = keepWatchingItem.animeBanner;
        }
        if ((i & 16) != 0) {
            num = keepWatchingItem.nextEpisodeNumber;
        }
        WatchProgress watchProgress2 = watchProgress;
        String str4 = str;
        Intrinsics.checkNotNullParameter(watchProgress2, "progress");
        Intrinsics.checkNotNullParameter(str4, "animeName");
        return new KeepWatchingItem(watchProgress2, str4, str2, str3, num);
    }
}
