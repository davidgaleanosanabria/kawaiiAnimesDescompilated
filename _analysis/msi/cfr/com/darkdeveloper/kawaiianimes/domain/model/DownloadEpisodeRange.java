/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEpisodeRange;", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "<init>", "(Ljava/util/List;)V", "getEpisodes", "()Ljava/util/List;", "firstEpisode", "", "getFirstEpisode", "()I", "lastEpisode", "getLastEpisode", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DownloadEpisodeRange {
    private final List<Episode> episodes;
    @JvmField
    private static int $stable;

    public DownloadEpisodeRange(List<Episode> episodes) {
        String string2;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        this.episodes = string2;
        if (!(!((Collection)this.episodes).isEmpty())) {
            string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
        if (!(this.episodes.size() <= 20)) {
            string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
    }

    public final List<Episode> getEpisodes() {
        return this.episodes;
    }

    private int getFirstEpisode() {
        return ((Episode)CollectionsKt.first(this.episodes)).getNumber();
    }

    private int getLastEpisode() {
        return ((Episode)CollectionsKt.last(this.episodes)).getNumber();
    }

    public final String getLabel() {
        if (this.getFirstEpisode() == this.getLastEpisode()) {
            return "Cap\u00edtulo " + this.getFirstEpisode();
        }
        return "Cap\u00edtulos " + this.getFirstEpisode() + "\u2013" + this.getLastEpisode() + " (" + this.episodes.size() + ")";
    }

    private List<Episode> component1() {
        return this.episodes;
    }

    private static DownloadEpisodeRange copy(List<Episode> episodes) {
        List<Episode> list;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        return new DownloadEpisodeRange(list);
    }

    private static /* synthetic */ DownloadEpisodeRange copy$default$1046a68d(DownloadEpisodeRange object, List list, int n) {
        if ((n & 1) != 0) {
            list = ((DownloadEpisodeRange)object).episodes;
        }
        object = list;
        Intrinsics.checkNotNullParameter(object, (String)"episodes");
        return new DownloadEpisodeRange((List<Episode>)object);
    }

    public final String toString() {
        return "DownloadEpisodeRange(episodes=" + this.episodes + ")";
    }

    public final int hashCode() {
        return ((Object)this.episodes).hashCode();
    }

    public final boolean equals(Object other) {
        DownloadEpisodeRange downloadEpisodeRange;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadEpisodeRange)) {
            return false;
        }
        downloadEpisodeRange = downloadEpisodeRange;
        return Intrinsics.areEqual(this.episodes, downloadEpisodeRange.episodes);
    }
}

