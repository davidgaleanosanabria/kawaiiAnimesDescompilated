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
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013JF\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010+\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010,\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\u001f8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00ca\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006-"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "animeName", "", "animePoster", "animeBanner", "nextEpisodeNumber", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "getNextEpisodeNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "resumeEpisodeNumber", "getResumeEpisodeNumber", "()I", "waitingForNextEpisode", "", "getWaitingForNextEpisode", "()Z", "episodeLabel", "getEpisodeLabel", "progressPercent", "", "getProgressPercent", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class KeepWatchingItem {
    private final WatchProgress progress;
    private final String animeName;
    private final String animePoster;
    private final String animeBanner;
    private final Integer nextEpisodeNumber;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public KeepWatchingItem(WatchProgress progress, String animeName, String animePoster, String animeBanner, Integer nextEpisodeNumber) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)progress, (String)"progress");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        this.progress = var1_1;
        this.animeName = var2_2;
        this.animePoster = var3_3;
        this.animeBanner = animeBanner;
        this.nextEpisodeNumber = nextEpisodeNumber;
    }

    private /* synthetic */ KeepWatchingItem(WatchProgress watchProgress, String string2, String string3, String string4, Integer n, int n2) {
        if ((n2 & 0x10) != 0) {
            n = null;
        }
        this(watchProgress, string2, string3, string4, n);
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
            Integer n = this.nextEpisodeNumber;
            if (n != null) {
                return n;
            }
        }
        return this.progress.getEpisodeNumber();
    }

    public final boolean getWaitingForNextEpisode() {
        return this.progress.getCompleted() && this.nextEpisodeNumber == null;
    }

    public final String getEpisodeLabel() {
        if (this.getWaitingForNextEpisode()) {
            return "Al d\u00eda \u00b7 Episodio " + this.progress.getEpisodeNumber() + " completado";
        }
        if (this.progress.getCompleted()) {
            return "Ver cap\u00edtulo " + this.getResumeEpisodeNumber();
        }
        return "Episodio " + this.progress.getEpisodeNumber();
    }

    public final float getProgressPercent() {
        if (this.getWaitingForNextEpisode()) {
            return 1.0f;
        }
        if (this.progress.getCompleted()) {
            return 0.0f;
        }
        return this.progress.getProgressPercent();
    }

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

    /*
     * WARNING - void declaration
     */
    private static KeepWatchingItem copy(WatchProgress progress, String animeName, String animePoster, String animeBanner, Integer nextEpisodeNumber) {
        void var3_3;
        void var2_2;
        void var1_1;
        WatchProgress watchProgress;
        Intrinsics.checkNotNullParameter((Object)progress, (String)"progress");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        return new KeepWatchingItem(watchProgress, (String)var1_1, (String)var2_2, (String)var3_3, nextEpisodeNumber);
    }

    private static /* synthetic */ KeepWatchingItem copy$default$718e7d36(KeepWatchingItem object, WatchProgress object2, String string2, String string3, String object3, Integer n, int n2) {
        if ((n2 & 1) != 0) {
            object2 = ((KeepWatchingItem)object).progress;
        }
        if ((n2 & 2) != 0) {
            string2 = ((KeepWatchingItem)object).animeName;
        }
        if ((n2 & 4) != 0) {
            string3 = ((KeepWatchingItem)object).animePoster;
        }
        if ((n2 & 8) != 0) {
            object3 = ((KeepWatchingItem)object).animeBanner;
        }
        if ((n2 & 0x10) != 0) {
            n = ((KeepWatchingItem)object).nextEpisodeNumber;
        }
        WatchProgress watchProgress = object2;
        String string4 = string2;
        String string5 = string3;
        String string6 = object3;
        object3 = n;
        string3 = string6;
        string2 = string5;
        object2 = string4;
        object = watchProgress;
        Intrinsics.checkNotNullParameter((Object)watchProgress, (String)"progress");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"animeName");
        return new KeepWatchingItem((WatchProgress)object, (String)object2, string2, string3, (Integer)object3);
    }

    public final String toString() {
        return "KeepWatchingItem(progress=" + this.progress + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", animeBanner=" + this.animeBanner + ", nextEpisodeNumber=" + this.nextEpisodeNumber + ")";
    }

    public final int hashCode() {
        int n = this.progress.hashCode();
        n = n * 31 + this.animeName.hashCode();
        n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
        n = n * 31 + (this.animeBanner == null ? 0 : this.animeBanner.hashCode());
        n = n * 31 + (this.nextEpisodeNumber == null ? 0 : ((Object)this.nextEpisodeNumber).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        KeepWatchingItem keepWatchingItem;
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeepWatchingItem)) {
            return false;
        }
        keepWatchingItem = keepWatchingItem;
        if (!Intrinsics.areEqual((Object)this.progress, (Object)keepWatchingItem.progress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeName, (Object)keepWatchingItem.animeName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animePoster, (Object)keepWatchingItem.animePoster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeBanner, (Object)keepWatchingItem.animeBanner)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.nextEpisodeNumber, (Object)keepWatchingItem.nextEpisodeNumber);
    }
}

