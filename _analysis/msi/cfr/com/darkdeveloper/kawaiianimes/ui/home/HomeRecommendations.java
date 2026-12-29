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
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J5\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations;", "", "becauseYouWatchedTitle", "", "becauseYouWatched", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "newForYou", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBecauseYouWatchedTitle", "()Ljava/lang/String;", "getBecauseYouWatched", "()Ljava/util/List;", "getNewForYou", "showPopulars", "", "getShowPopulars", "()Z", "showMostViewed", "getShowMostViewed", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class HomeRecommendations {
    private final String becauseYouWatchedTitle;
    private final List<AnimeRecommendationCandidate> becauseYouWatched;
    private final List<AnimeRecommendationCandidate> newForYou;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public HomeRecommendations(String becauseYouWatchedTitle, List<AnimeRecommendationCandidate> becauseYouWatched, List<AnimeRecommendationCandidate> newForYou2) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(becauseYouWatched, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou2, (String)"newForYou");
        this.becauseYouWatchedTitle = var1_1;
        this.becauseYouWatched = var2_2;
        this.newForYou = var3_3;
    }

    public /* synthetic */ HomeRecommendations(String string2, List list, List list2, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        this(null, list, list2);
    }

    public final String getBecauseYouWatchedTitle() {
        return this.becauseYouWatchedTitle;
    }

    public final List<AnimeRecommendationCandidate> getBecauseYouWatched() {
        return this.becauseYouWatched;
    }

    public final List<AnimeRecommendationCandidate> getNewForYou() {
        return this.newForYou;
    }

    private boolean getShowPopulars() {
        return this.becauseYouWatched.isEmpty();
    }

    private boolean getShowMostViewed() {
        return this.newForYou.isEmpty();
    }

    private String component1() {
        return this.becauseYouWatchedTitle;
    }

    private List<AnimeRecommendationCandidate> component2() {
        return this.becauseYouWatched;
    }

    private List<AnimeRecommendationCandidate> component3() {
        return this.newForYou;
    }

    /*
     * WARNING - void declaration
     */
    private static HomeRecommendations copy(String becauseYouWatchedTitle, List<AnimeRecommendationCandidate> becauseYouWatched, List<AnimeRecommendationCandidate> newForYou2) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter(becauseYouWatched, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou2, (String)"newForYou");
        return new HomeRecommendations(string2, (List<AnimeRecommendationCandidate>)var1_1, (List<AnimeRecommendationCandidate>)var2_2);
    }

    private static /* synthetic */ HomeRecommendations copy$default$669fac68(HomeRecommendations object, String object2, List list, List list2, int n) {
        if ((n & 1) != 0) {
            object2 = ((HomeRecommendations)object).becauseYouWatchedTitle;
        }
        if ((n & 2) != 0) {
            list = ((HomeRecommendations)object).becauseYouWatched;
        }
        if ((n & 4) != 0) {
            list2 = ((HomeRecommendations)object).newForYou;
        }
        String string2 = object2;
        List<AnimeRecommendationCandidate> list3 = list;
        list = list2;
        object2 = list3;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(list, (String)"newForYou");
        return new HomeRecommendations((String)object, (List<AnimeRecommendationCandidate>)object2, list);
    }

    public final String toString() {
        return "HomeRecommendations(becauseYouWatchedTitle=" + this.becauseYouWatchedTitle + ", becauseYouWatched=" + this.becauseYouWatched + ", newForYou=" + this.newForYou + ")";
    }

    public final int hashCode() {
        int n = this.becauseYouWatchedTitle == null ? 0 : this.becauseYouWatchedTitle.hashCode();
        n = n * 31 + ((Object)this.becauseYouWatched).hashCode();
        n = n * 31 + ((Object)this.newForYou).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        HomeRecommendations homeRecommendations;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeRecommendations)) {
            return false;
        }
        homeRecommendations = homeRecommendations;
        if (!Intrinsics.areEqual((Object)this.becauseYouWatchedTitle, (Object)homeRecommendations.becauseYouWatchedTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.becauseYouWatched, homeRecommendations.becauseYouWatched)) {
            return false;
        }
        return Intrinsics.areEqual(this.newForYou, homeRecommendations.newForYou);
    }

    public HomeRecommendations() {
        this(null, null, null, 7);
    }
}

