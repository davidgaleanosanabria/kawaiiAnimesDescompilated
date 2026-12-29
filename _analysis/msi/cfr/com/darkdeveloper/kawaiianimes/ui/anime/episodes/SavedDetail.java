/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeOrder;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J3\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\tH\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/SavedDetail;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "order", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "range", "", "query", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;ILjava/lang/String;)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "getOrder", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "getRange", "()I", "getQuery", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SavedDetail {
    private final DetailZone zone;
    private final EpisodeOrder order;
    private final int range;
    private final String query;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SavedDetail(DetailZone zone, EpisodeOrder order, int range, String query) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)order), (String)"order");
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        this.zone = var1_1;
        this.order = var2_2;
        this.range = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static SavedDetail copy(DetailZone zone, EpisodeOrder order, int range, String query) {
        void var3_3;
        void var2_2;
        void var1_1;
        DetailZone detailZone;
        Intrinsics.checkNotNullParameter((Object)((Object)order), (String)"order");
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        return new SavedDetail(detailZone, (EpisodeOrder)var1_1, (int)var2_2, (String)var3_3);
    }

    private static /* synthetic */ SavedDetail copy$default$7141fa65(SavedDetail object, DetailZone object2, EpisodeOrder episodeOrder, int n, String string2, int n2) {
        if ((n2 & 1) != 0) {
            object2 = ((SavedDetail)object).zone;
        }
        if ((n2 & 2) != 0) {
            episodeOrder = ((SavedDetail)object).order;
        }
        if ((n2 & 4) != 0) {
            n = ((SavedDetail)object).range;
        }
        if ((n2 & 8) != 0) {
            string2 = ((SavedDetail)object).query;
        }
        DetailZone detailZone = object2;
        String string3 = string2;
        int n3 = n;
        object2 = episodeOrder;
        object = detailZone;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"order");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"query");
        return new SavedDetail((DetailZone)object, (EpisodeOrder)((Object)object2), n3, string3);
    }

    public final String toString() {
        return "SavedDetail(zone=" + this.zone + ", order=" + this.order + ", range=" + this.range + ", query=" + this.query + ")";
    }

    public final int hashCode() {
        int n = this.zone == null ? 0 : this.zone.hashCode();
        n = n * 31 + this.order.hashCode();
        n = n * 31 + Integer.hashCode(this.range);
        n = n * 31 + this.query.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SavedDetail savedDetail;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedDetail)) {
            return false;
        }
        savedDetail = savedDetail;
        if (!Intrinsics.areEqual((Object)this.zone, (Object)savedDetail.zone)) {
            return false;
        }
        if (this.order != savedDetail.order) {
            return false;
        }
        if (this.range != savedDetail.range) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.query, (Object)savedDetail.query);
    }
}

