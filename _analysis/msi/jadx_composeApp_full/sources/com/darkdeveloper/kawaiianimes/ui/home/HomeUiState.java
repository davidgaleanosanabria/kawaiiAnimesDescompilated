package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeUiState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jï\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0014\u0010A\u001a\u00020\u00032\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010C\u001a\u00020DHÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001cR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001cR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0011\u0010-\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b.\u0010\u001cÊ\u0001\f\bG\u0012\b\bH\u0012\u0004\b\u0003\u0010\u0002¨\u0006F"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeUiState;", "", "isLoaded", "", "keepWatching", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "episodesRecent", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "animesRecent", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "latinos", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "castellanos", "mostViewed", "populars", "becauseYouWatchedTitle", "", "becauseYouWatched", "newForYou", "showPopulars", "showMostViewed", "isRefreshing", "error", "isPremium", "userEmail", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZLjava/lang/String;ZLjava/lang/String;)V", "()Z", "getKeepWatching", "()Ljava/util/List;", "getEpisodesRecent", "getAnimesRecent", "getLatinos", "getCastellanos", "getMostViewed", "getPopulars", "getBecauseYouWatchedTitle", "()Ljava/lang/String;", "getBecauseYouWatched", "getNewForYou", "getShowPopulars", "getShowMostViewed", "getError", "getUserEmail", "hasVisibleContent", "getHasVisibleContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class HomeUiState {
    private final boolean isLoaded;
    private final List<KeepWatchingItem> keepWatching;
    private final List<EpisodeWithAnime> episodesRecent;
    private final List<Anime> animesRecent;
    private final List<AnimeWithCount> latinos;
    private final List<AnimeWithCount> castellanos;
    private final List<Anime> mostViewed;
    private final List<Anime> populars;
    private final String becauseYouWatchedTitle;
    private final List<Anime> becauseYouWatched;
    private final List<Anime> newForYou;
    private final boolean showPopulars;
    private final boolean showMostViewed;
    private final boolean isRefreshing;
    private final String error;
    private final boolean isPremium;
    private final String userEmail;

    @JvmField
    private static int $stable;

    private boolean component1() {
        return this.isLoaded;
    }

    private List<KeepWatchingItem> component2() {
        return this.keepWatching;
    }

    private List<EpisodeWithAnime> component3() {
        return this.episodesRecent;
    }

    private List<Anime> component4() {
        return this.animesRecent;
    }

    private List<AnimeWithCount> component5() {
        return this.latinos;
    }

    private List<AnimeWithCount> component6() {
        return this.castellanos;
    }

    private List<Anime> component7() {
        return this.mostViewed;
    }

    private List<Anime> component8() {
        return this.populars;
    }

    private String component9() {
        return this.becauseYouWatchedTitle;
    }

    private List<Anime> component10() {
        return this.becauseYouWatched;
    }

    private List<Anime> component11() {
        return this.newForYou;
    }

    private boolean component12() {
        return this.showPopulars;
    }

    private boolean component13() {
        return this.showMostViewed;
    }

    private boolean component14() {
        return this.isRefreshing;
    }

    private String component15() {
        return this.error;
    }

    private boolean component16() {
        return this.isPremium;
    }

    private String component17() {
        return this.userEmail;
    }

    private static HomeUiState copy(boolean isLoaded, List<KeepWatchingItem> keepWatching, List<EpisodeWithAnime> episodesRecent, List<Anime> animesRecent, List<AnimeWithCount> latinos, List<AnimeWithCount> castellanos, List<Anime> mostViewed, List<Anime> populars, String becauseYouWatchedTitle, List<Anime> becauseYouWatched, List<Anime> newForYou, boolean showPopulars, boolean showMostViewed, boolean isRefreshing, String error, boolean isPremium, String userEmail) {
        Intrinsics.checkNotNullParameter(keepWatching, "keepWatching");
        Intrinsics.checkNotNullParameter(episodesRecent, "episodesRecent");
        Intrinsics.checkNotNullParameter(animesRecent, "animesRecent");
        Intrinsics.checkNotNullParameter(latinos, "latinos");
        Intrinsics.checkNotNullParameter(castellanos, "castellanos");
        Intrinsics.checkNotNullParameter(mostViewed, "mostViewed");
        Intrinsics.checkNotNullParameter(populars, "populars");
        Intrinsics.checkNotNullParameter(becauseYouWatched, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou, "newForYou");
        return new HomeUiState(isLoaded, keepWatching, episodesRecent, animesRecent, latinos, castellanos, mostViewed, populars, becauseYouWatchedTitle, becauseYouWatched, newForYou, showPopulars, showMostViewed, isRefreshing, error, isPremium, userEmail);
    }

    public final String toString() {
        return "HomeUiState(isLoaded=" + this.isLoaded + ", keepWatching=" + this.keepWatching + ", episodesRecent=" + this.episodesRecent + ", animesRecent=" + this.animesRecent + ", latinos=" + this.latinos + ", castellanos=" + this.castellanos + ", mostViewed=" + this.mostViewed + ", populars=" + this.populars + ", becauseYouWatchedTitle=" + this.becauseYouWatchedTitle + ", becauseYouWatched=" + this.becauseYouWatched + ", newForYou=" + this.newForYou + ", showPopulars=" + this.showPopulars + ", showMostViewed=" + this.showMostViewed + ", isRefreshing=" + this.isRefreshing + ", error=" + this.error + ", isPremium=" + this.isPremium + ", userEmail=" + this.userEmail + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((Boolean.hashCode(this.isLoaded) * 31) + this.keepWatching.hashCode()) * 31) + this.episodesRecent.hashCode()) * 31) + this.animesRecent.hashCode()) * 31) + this.latinos.hashCode()) * 31) + this.castellanos.hashCode()) * 31) + this.mostViewed.hashCode()) * 31) + this.populars.hashCode()) * 31) + (this.becauseYouWatchedTitle == null ? 0 : this.becauseYouWatchedTitle.hashCode())) * 31) + this.becauseYouWatched.hashCode()) * 31) + this.newForYou.hashCode()) * 31) + Boolean.hashCode(this.showPopulars)) * 31) + Boolean.hashCode(this.showMostViewed)) * 31) + Boolean.hashCode(this.isRefreshing)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Boolean.hashCode(this.isPremium)) * 31) + (this.userEmail == null ? 0 : this.userEmail.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeUiState)) {
            return false;
        }
        HomeUiState homeUiState = (HomeUiState) other;
        return this.isLoaded == homeUiState.isLoaded && Intrinsics.areEqual(this.keepWatching, homeUiState.keepWatching) && Intrinsics.areEqual(this.episodesRecent, homeUiState.episodesRecent) && Intrinsics.areEqual(this.animesRecent, homeUiState.animesRecent) && Intrinsics.areEqual(this.latinos, homeUiState.latinos) && Intrinsics.areEqual(this.castellanos, homeUiState.castellanos) && Intrinsics.areEqual(this.mostViewed, homeUiState.mostViewed) && Intrinsics.areEqual(this.populars, homeUiState.populars) && Intrinsics.areEqual(this.becauseYouWatchedTitle, homeUiState.becauseYouWatchedTitle) && Intrinsics.areEqual(this.becauseYouWatched, homeUiState.becauseYouWatched) && Intrinsics.areEqual(this.newForYou, homeUiState.newForYou) && this.showPopulars == homeUiState.showPopulars && this.showMostViewed == homeUiState.showMostViewed && this.isRefreshing == homeUiState.isRefreshing && Intrinsics.areEqual(this.error, homeUiState.error) && this.isPremium == homeUiState.isPremium && Intrinsics.areEqual(this.userEmail, homeUiState.userEmail);
    }

    public HomeUiState() {
        this(false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, null, 131071);
    }

    private HomeUiState(boolean isLoaded, List<KeepWatchingItem> list, List<EpisodeWithAnime> list2, List<Anime> list3, List<AnimeWithCount> list4, List<AnimeWithCount> list5, List<Anime> list6, List<Anime> list7, String becauseYouWatchedTitle, List<Anime> list8, List<Anime> list9, boolean showPopulars, boolean showMostViewed, boolean isRefreshing, String error, boolean isPremium, String userEmail) {
        Intrinsics.checkNotNullParameter(list, "keepWatching");
        Intrinsics.checkNotNullParameter(list2, "episodesRecent");
        Intrinsics.checkNotNullParameter(list3, "animesRecent");
        Intrinsics.checkNotNullParameter(list4, "latinos");
        Intrinsics.checkNotNullParameter(list5, "castellanos");
        Intrinsics.checkNotNullParameter(list6, "mostViewed");
        Intrinsics.checkNotNullParameter(list7, "populars");
        Intrinsics.checkNotNullParameter(list8, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(list9, "newForYou");
        this.isLoaded = isLoaded;
        this.keepWatching = list;
        this.episodesRecent = list2;
        this.animesRecent = list3;
        this.latinos = list4;
        this.castellanos = list5;
        this.mostViewed = list6;
        this.populars = list7;
        this.becauseYouWatchedTitle = becauseYouWatchedTitle;
        this.becauseYouWatched = list8;
        this.newForYou = list9;
        this.showPopulars = showPopulars;
        this.showMostViewed = showMostViewed;
        this.isRefreshing = isRefreshing;
        this.error = error;
        this.isPremium = isPremium;
        this.userEmail = userEmail;
    }

    public /* synthetic */ HomeUiState(boolean z, List list, List list2, List list3, List list4, List list5, List list6, List list7, String str, List list8, List list9, boolean z2, boolean z3, boolean z4, String str2, boolean z5, String str3, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3, (i & 16) != 0 ? CollectionsKt.emptyList() : list4, (i & 32) != 0 ? CollectionsKt.emptyList() : list5, (i & 64) != 0 ? CollectionsKt.emptyList() : list6, (i & 128) != 0 ? CollectionsKt.emptyList() : list7, (i & 256) != 0 ? null : str, (i & 512) != 0 ? CollectionsKt.emptyList() : list8, (i & 1024) != 0 ? CollectionsKt.emptyList() : list9, (i & 2048) != 0 ? true : z2, (i & 4096) != 0 ? true : z3, false, null, (i & 32768) != 0 ? false : z5, (i & 65536) != 0 ? null : str3);
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final List<KeepWatchingItem> getKeepWatching() {
        return this.keepWatching;
    }

    public final List<EpisodeWithAnime> getEpisodesRecent() {
        return this.episodesRecent;
    }

    public final List<Anime> getAnimesRecent() {
        return this.animesRecent;
    }

    public final List<AnimeWithCount> getLatinos() {
        return this.latinos;
    }

    public final List<AnimeWithCount> getCastellanos() {
        return this.castellanos;
    }

    public final List<Anime> getMostViewed() {
        return this.mostViewed;
    }

    public final List<Anime> getPopulars() {
        return this.populars;
    }

    public final String getBecauseYouWatchedTitle() {
        return this.becauseYouWatchedTitle;
    }

    public final List<Anime> getBecauseYouWatched() {
        return this.becauseYouWatched;
    }

    public final List<Anime> getNewForYou() {
        return this.newForYou;
    }

    public final boolean getShowPopulars() {
        return this.showPopulars;
    }

    public final boolean getShowMostViewed() {
        return this.showMostViewed;
    }

    private boolean isRefreshing() {
        return this.isRefreshing;
    }

    private String getError() {
        return this.error;
    }

    private boolean isPremium() {
        return this.isPremium;
    }

    private String getUserEmail() {
        return this.userEmail;
    }

    private boolean getHasVisibleContent() {
        if (!this.isLoaded) {
            return false;
        }
        if (!this.keepWatching.isEmpty()) {
            return true;
        }
        if (!this.episodesRecent.isEmpty()) {
            return true;
        }
        if (!this.animesRecent.isEmpty()) {
            return true;
        }
        if (!this.latinos.isEmpty()) {
            return true;
        }
        if (!this.castellanos.isEmpty()) {
            return true;
        }
        if (!this.becauseYouWatched.isEmpty()) {
            return true;
        }
        if (!this.newForYou.isEmpty()) {
            return true;
        }
        if (this.showPopulars) {
            if (!this.populars.isEmpty()) {
                return true;
            }
        }
        if (this.showMostViewed) {
            return !this.mostViewed.isEmpty();
        }
        return false;
    }

    private static /* synthetic */ HomeUiState copy$default$3b313f79(HomeUiState homeUiState, boolean z, List list, List list2, List list3, List list4, List list5, List list6, List list7, String str, List list8, List list9, boolean z2, boolean z3, boolean z4, String str2, boolean z5, String str3, int i) {
        if ((i & 1) != 0) {
            z = homeUiState.isLoaded;
        }
        if ((i & 2) != 0) {
            list = homeUiState.keepWatching;
        }
        if ((i & 4) != 0) {
            list2 = homeUiState.episodesRecent;
        }
        if ((i & 8) != 0) {
            list3 = homeUiState.animesRecent;
        }
        if ((i & 16) != 0) {
            list4 = homeUiState.latinos;
        }
        if ((i & 32) != 0) {
            list5 = homeUiState.castellanos;
        }
        if ((i & 64) != 0) {
            list6 = homeUiState.mostViewed;
        }
        if ((i & 128) != 0) {
            list7 = homeUiState.populars;
        }
        if ((i & 256) != 0) {
            str = homeUiState.becauseYouWatchedTitle;
        }
        if ((i & 512) != 0) {
            list8 = homeUiState.becauseYouWatched;
        }
        if ((i & 1024) != 0) {
            list9 = homeUiState.newForYou;
        }
        if ((i & 2048) != 0) {
            z2 = homeUiState.showPopulars;
        }
        if ((i & 4096) != 0) {
            z3 = homeUiState.showMostViewed;
        }
        if ((i & 8192) != 0) {
            z4 = homeUiState.isRefreshing;
        }
        if ((i & 16384) != 0) {
            str2 = homeUiState.error;
        }
        if ((i & 32768) != 0) {
            z5 = homeUiState.isPremium;
        }
        if ((i & 65536) != 0) {
            str3 = homeUiState.userEmail;
        }
        List list10 = list;
        List list11 = list2;
        List list12 = list3;
        List list13 = list4;
        List list14 = list5;
        List list15 = list6;
        List list16 = list7;
        List list17 = list8;
        List list18 = list9;
        Intrinsics.checkNotNullParameter(list10, "keepWatching");
        Intrinsics.checkNotNullParameter(list11, "episodesRecent");
        Intrinsics.checkNotNullParameter(list12, "animesRecent");
        Intrinsics.checkNotNullParameter(list13, "latinos");
        Intrinsics.checkNotNullParameter(list14, "castellanos");
        Intrinsics.checkNotNullParameter(list15, "mostViewed");
        Intrinsics.checkNotNullParameter(list16, "populars");
        Intrinsics.checkNotNullParameter(list17, "becauseYouWatched");
        Intrinsics.checkNotNullParameter(list18, "newForYou");
        return new HomeUiState(z, list10, list11, list12, list13, list14, list15, list16, str, list17, list18, z2, z3, z4, str2, z5, str3);
    }
}
