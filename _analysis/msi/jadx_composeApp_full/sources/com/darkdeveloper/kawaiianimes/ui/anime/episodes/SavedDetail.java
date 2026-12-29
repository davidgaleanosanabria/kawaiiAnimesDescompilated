package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailFocusMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/SavedDetail.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\tHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/SavedDetail;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "order", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "range", "", "query", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;ILjava/lang/String;)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "getOrder", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "getRange", "()I", "getQuery", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SavedDetail {
    private final DetailZone zone;
    private final EpisodeOrder order;
    private final int range;
    private final String query;

    @JvmField
    private static int $stable;

    private DetailZone component1() {
        return this.zone;
    }

    private EpisodeOrder component2() {
        return this.order;
    }

    private int component3() {
        return this.range;
    }

    private String component4() {
        return this.query;
    }

    private static SavedDetail copy(DetailZone zone, EpisodeOrder order, int range, String query) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(query, "query");
        return new SavedDetail(zone, order, range, query);
    }

    public final String toString() {
        return "SavedDetail(zone=" + this.zone + ", order=" + this.order + ", range=" + this.range + ", query=" + this.query + ")";
    }

    public final int hashCode() {
        return ((((((this.zone == null ? 0 : this.zone.hashCode()) * 31) + this.order.hashCode()) * 31) + Integer.hashCode(this.range)) * 31) + this.query.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedDetail)) {
            return false;
        }
        SavedDetail savedDetail = (SavedDetail) other;
        return Intrinsics.areEqual(this.zone, savedDetail.zone) && this.order == savedDetail.order && this.range == savedDetail.range && Intrinsics.areEqual(this.query, savedDetail.query);
    }

    public SavedDetail(DetailZone zone, EpisodeOrder order, int range, String query) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(query, "query");
        this.zone = zone;
        this.order = order;
        this.range = range;
        this.query = query;
    }

    public final DetailZone getZone() {
        return this.zone;
    }

    public final EpisodeOrder getOrder() {
        return this.order;
    }

    public final int getRange() {
        return this.range;
    }

    public final String getQuery() {
        return this.query;
    }

    private static /* synthetic */ SavedDetail copy$default$7141fa65(SavedDetail savedDetail, DetailZone detailZone, EpisodeOrder episodeOrder, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            detailZone = savedDetail.zone;
        }
        if ((i2 & 2) != 0) {
            episodeOrder = savedDetail.order;
        }
        if ((i2 & 4) != 0) {
            i = savedDetail.range;
        }
        if ((i2 & 8) != 0) {
            str = savedDetail.query;
        }
        EpisodeOrder episodeOrder2 = episodeOrder;
        String str2 = str;
        Intrinsics.checkNotNullParameter(episodeOrder2, "order");
        Intrinsics.checkNotNullParameter(str2, "query");
        return new SavedDetail(detailZone, episodeOrder2, i, str2);
    }
}
