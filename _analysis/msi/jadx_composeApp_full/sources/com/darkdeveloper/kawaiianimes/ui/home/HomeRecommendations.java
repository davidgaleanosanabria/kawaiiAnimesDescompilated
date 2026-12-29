package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeRecommendationEngine.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations;", "", "becauseYouWatchedTitle", "", "becauseYouWatched", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "newForYou", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBecauseYouWatchedTitle", "()Ljava/lang/String;", "getBecauseYouWatched", "()Ljava/util/List;", "getNewForYou", "showPopulars", "", "getShowPopulars", "()Z", "showMostViewed", "getShowMostViewed", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class HomeRecommendations {
    private final String becauseYouWatchedTitle;
    private final List<AnimeRecommendationCandidate> becauseYouWatched;
    private final List<AnimeRecommendationCandidate> newForYou;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.becauseYouWatchedTitle;
    }

    private List<AnimeRecommendationCandidate> component2() {
        return this.becauseYouWatched;
    }

    private List<AnimeRecommendationCandidate> component3() {
        return this.newForYou;
    }

    private static HomeRecommendations copy(String becauseYouWatchedTitle, List<AnimeRecommendationCandidate> becauseYouWatched, List<AnimeRecommendationCandidate> newForYou) {
        Intrinsics.checkNotNullParameter(becauseYouWatched, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou, "newForYou");
        return new HomeRecommendations(becauseYouWatchedTitle, becauseYouWatched, newForYou);
    }

    public final String toString() {
        return "HomeRecommendations(becauseYouWatchedTitle=" + this.becauseYouWatchedTitle + ", becauseYouWatched=" + this.becauseYouWatched + ", newForYou=" + this.newForYou + ")";
    }

    public final int hashCode() {
        return ((((this.becauseYouWatchedTitle == null ? 0 : this.becauseYouWatchedTitle.hashCode()) * 31) + this.becauseYouWatched.hashCode()) * 31) + this.newForYou.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeRecommendations)) {
            return false;
        }
        HomeRecommendations homeRecommendations = (HomeRecommendations) other;
        return Intrinsics.areEqual(this.becauseYouWatchedTitle, homeRecommendations.becauseYouWatchedTitle) && Intrinsics.areEqual(this.becauseYouWatched, homeRecommendations.becauseYouWatched) && Intrinsics.areEqual(this.newForYou, homeRecommendations.newForYou);
    }

    public HomeRecommendations() {
        this(null, null, null, 7);
    }

    public HomeRecommendations(String becauseYouWatchedTitle, List<AnimeRecommendationCandidate> list, List<AnimeRecommendationCandidate> list2) {
        Intrinsics.checkNotNullParameter(list, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(list2, "newForYou");
        this.becauseYouWatchedTitle = becauseYouWatchedTitle;
        this.becauseYouWatched = list;
        this.newForYou = list2;
    }

    public final String getBecauseYouWatchedTitle() {
        return this.becauseYouWatchedTitle;
    }

    public /* synthetic */ HomeRecommendations(String str, List list, List list2, int i) {
        this(null, CollectionsKt.emptyList(), CollectionsKt.emptyList());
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

    private static /* synthetic */ HomeRecommendations copy$default$669fac68(HomeRecommendations homeRecommendations, String str, List list, List list2, int i) {
        if ((i & 1) != 0) {
            str = homeRecommendations.becauseYouWatchedTitle;
        }
        if ((i & 2) != 0) {
            list = homeRecommendations.becauseYouWatched;
        }
        if ((i & 4) != 0) {
            list2 = homeRecommendations.newForYou;
        }
        List list3 = list;
        List list4 = list2;
        Intrinsics.checkNotNullParameter(list3, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(list4, "newForYou");
        return new HomeRecommendations(str, list3, list4);
    }
}
