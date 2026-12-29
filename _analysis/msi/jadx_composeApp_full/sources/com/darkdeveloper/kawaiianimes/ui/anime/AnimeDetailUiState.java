package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b-\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\t\u0010>\u001a\u00020\u000fHÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003J\t\u0010@\u001a\u00020\u000fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u001b\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dHÆ\u0003Jý\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u00192\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dHÆ\u0001J\u0014\u0010F\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010H\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010I\u001a\u00020\u0006HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010*R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010*R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010*R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010*R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010*R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010*R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R#\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d¢\u0006\b\n\u0000\u001a\u0004\b1\u00102Ê\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0000¨\u0006J"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "", "", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "prequelAnime", "sequelAnime", "franchiseTimeline", "related", "recommendations", "isLoading", "", "isLoggedIn", "isFavorite", "isWatching", "isView", "isWatchLater", "toastMessage", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeLanguages", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZZZZZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/util/Map;Ljava/util/Set;)V", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "getLanguages", "()Ljava/util/List;", "getEpisodes", "getPrequelAnime", "getSequelAnime", "getFranchiseTimeline", "getRelated", "getRecommendations", "()Z", "getToastMessage", "()Ljava/lang/String;", "getLastProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getEpisodeLanguages", "()Ljava/util/Map;", "getViewedEpisodeIds", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeDetailUiState {
    private final Anime anime;
    private final List<String> languages;
    private final List<Episode> episodes;
    private final Anime prequelAnime;
    private final Anime sequelAnime;
    private final List<Anime> franchiseTimeline;
    private final List<Anime> related;
    private final List<Anime> recommendations;
    private final boolean isLoading;
    private final boolean isLoggedIn;
    private final boolean isFavorite;
    private final boolean isWatching;
    private final boolean isView;
    private final boolean isWatchLater;
    private final String toastMessage;
    private final WatchProgress lastProgress;
    private final Map<Integer, List<AnimeLanguage>> episodeLanguages;
    private final Set<Integer> viewedEpisodeIds;

    @JvmField
    private static int $stable;

    private Anime component1() {
        return this.anime;
    }

    private List<String> component2() {
        return this.languages;
    }

    private List<Episode> component3() {
        return this.episodes;
    }

    private Anime component4() {
        return this.prequelAnime;
    }

    private Anime component5() {
        return this.sequelAnime;
    }

    private List<Anime> component6() {
        return this.franchiseTimeline;
    }

    private List<Anime> component7() {
        return this.related;
    }

    private List<Anime> component8() {
        return this.recommendations;
    }

    private boolean component9() {
        return this.isLoading;
    }

    private boolean component10() {
        return this.isLoggedIn;
    }

    private boolean component11() {
        return this.isFavorite;
    }

    private boolean component12() {
        return this.isWatching;
    }

    private boolean component13() {
        return this.isView;
    }

    private boolean component14() {
        return this.isWatchLater;
    }

    private String component15() {
        return this.toastMessage;
    }

    private WatchProgress component16() {
        return this.lastProgress;
    }

    private Map<Integer, List<AnimeLanguage>> component17() {
        return this.episodeLanguages;
    }

    private Set<Integer> component18() {
        return this.viewedEpisodeIds;
    }

    private static AnimeDetailUiState copy(Anime anime, List<String> languages, List<Episode> episodes, Anime prequelAnime, Anime sequelAnime, List<Anime> franchiseTimeline, List<Anime> related, List<Anime> recommendations, boolean isLoading, boolean isLoggedIn, boolean isFavorite, boolean isWatching, boolean isView, boolean isWatchLater, String toastMessage, WatchProgress lastProgress, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds) {
        Intrinsics.checkNotNullParameter(languages, "languages");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(franchiseTimeline, "franchiseTimeline");
        Intrinsics.checkNotNullParameter(related, "related");
        Intrinsics.checkNotNullParameter(recommendations, "recommendations");
        Intrinsics.checkNotNullParameter(episodeLanguages, "episodeLanguages");
        Intrinsics.checkNotNullParameter(viewedEpisodeIds, "viewedEpisodeIds");
        return new AnimeDetailUiState(anime, languages, episodes, prequelAnime, sequelAnime, franchiseTimeline, related, recommendations, isLoading, isLoggedIn, isFavorite, isWatching, isView, isWatchLater, toastMessage, lastProgress, episodeLanguages, viewedEpisodeIds);
    }

    public final String toString() {
        return "AnimeDetailUiState(anime=" + this.anime + ", languages=" + this.languages + ", episodes=" + this.episodes + ", prequelAnime=" + this.prequelAnime + ", sequelAnime=" + this.sequelAnime + ", franchiseTimeline=" + this.franchiseTimeline + ", related=" + this.related + ", recommendations=" + this.recommendations + ", isLoading=" + this.isLoading + ", isLoggedIn=" + this.isLoggedIn + ", isFavorite=" + this.isFavorite + ", isWatching=" + this.isWatching + ", isView=" + this.isView + ", isWatchLater=" + this.isWatchLater + ", toastMessage=" + this.toastMessage + ", lastProgress=" + this.lastProgress + ", episodeLanguages=" + this.episodeLanguages + ", viewedEpisodeIds=" + this.viewedEpisodeIds + ")";
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((((((((((this.anime == null ? 0 : this.anime.hashCode()) * 31) + this.languages.hashCode()) * 31) + this.episodes.hashCode()) * 31) + (this.prequelAnime == null ? 0 : this.prequelAnime.hashCode())) * 31) + (this.sequelAnime == null ? 0 : this.sequelAnime.hashCode())) * 31) + this.franchiseTimeline.hashCode()) * 31) + this.related.hashCode()) * 31) + this.recommendations.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isLoggedIn)) * 31) + Boolean.hashCode(this.isFavorite)) * 31) + Boolean.hashCode(this.isWatching)) * 31) + Boolean.hashCode(this.isView)) * 31) + Boolean.hashCode(this.isWatchLater)) * 31) + (this.toastMessage == null ? 0 : this.toastMessage.hashCode())) * 31) + (this.lastProgress == null ? 0 : this.lastProgress.hashCode())) * 31) + this.episodeLanguages.hashCode()) * 31) + this.viewedEpisodeIds.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDetailUiState)) {
            return false;
        }
        AnimeDetailUiState animeDetailUiState = (AnimeDetailUiState) other;
        return Intrinsics.areEqual(this.anime, animeDetailUiState.anime) && Intrinsics.areEqual(this.languages, animeDetailUiState.languages) && Intrinsics.areEqual(this.episodes, animeDetailUiState.episodes) && Intrinsics.areEqual(this.prequelAnime, animeDetailUiState.prequelAnime) && Intrinsics.areEqual(this.sequelAnime, animeDetailUiState.sequelAnime) && Intrinsics.areEqual(this.franchiseTimeline, animeDetailUiState.franchiseTimeline) && Intrinsics.areEqual(this.related, animeDetailUiState.related) && Intrinsics.areEqual(this.recommendations, animeDetailUiState.recommendations) && this.isLoading == animeDetailUiState.isLoading && this.isLoggedIn == animeDetailUiState.isLoggedIn && this.isFavorite == animeDetailUiState.isFavorite && this.isWatching == animeDetailUiState.isWatching && this.isView == animeDetailUiState.isView && this.isWatchLater == animeDetailUiState.isWatchLater && Intrinsics.areEqual(this.toastMessage, animeDetailUiState.toastMessage) && Intrinsics.areEqual(this.lastProgress, animeDetailUiState.lastProgress) && Intrinsics.areEqual(this.episodeLanguages, animeDetailUiState.episodeLanguages) && Intrinsics.areEqual(this.viewedEpisodeIds, animeDetailUiState.viewedEpisodeIds);
    }

    public AnimeDetailUiState() {
        this(null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262143);
    }

    static {
        int i = WatchProgress.$stable;
        int i2 = Anime.$stable;
        int i3 = Anime.$stable;
        int i4 = Anime.$stable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AnimeDetailUiState(Anime anime, List<String> list, List<Episode> list2, Anime prequelAnime, Anime sequelAnime, List<Anime> list3, List<Anime> list4, List<Anime> list5, boolean isLoading, boolean isLoggedIn, boolean isFavorite, boolean isWatching, boolean isView, boolean isWatchLater, String toastMessage, WatchProgress lastProgress, Map<Integer, ? extends List<? extends AnimeLanguage>> map, Set<Integer> set) {
        Intrinsics.checkNotNullParameter(list, "languages");
        Intrinsics.checkNotNullParameter(list2, "episodes");
        Intrinsics.checkNotNullParameter(list3, "franchiseTimeline");
        Intrinsics.checkNotNullParameter(list4, "related");
        Intrinsics.checkNotNullParameter(list5, "recommendations");
        Intrinsics.checkNotNullParameter(map, "episodeLanguages");
        Intrinsics.checkNotNullParameter(set, "viewedEpisodeIds");
        this.anime = anime;
        this.languages = list;
        this.episodes = list2;
        this.prequelAnime = prequelAnime;
        this.sequelAnime = sequelAnime;
        this.franchiseTimeline = list3;
        this.related = list4;
        this.recommendations = list5;
        this.isLoading = isLoading;
        this.isLoggedIn = isLoggedIn;
        this.isFavorite = isFavorite;
        this.isWatching = isWatching;
        this.isView = isView;
        this.isWatchLater = isWatchLater;
        this.toastMessage = toastMessage;
        this.lastProgress = lastProgress;
        this.episodeLanguages = map;
        this.viewedEpisodeIds = set;
    }

    public final Anime getAnime() {
        return this.anime;
    }

    public /* synthetic */ AnimeDetailUiState(Anime anime, List list, List list2, Anime anime2, Anime anime3, List list3, List list4, List list5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, WatchProgress watchProgress, Map map, Set set, int i) {
        this(null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), true, false, false, false, false, false, null, null, MapsKt.emptyMap(), SetsKt.emptySet());
    }

    public final List<String> getLanguages() {
        return this.languages;
    }

    public final List<Episode> getEpisodes() {
        return this.episodes;
    }

    private Anime getPrequelAnime() {
        return this.prequelAnime;
    }

    private Anime getSequelAnime() {
        return this.sequelAnime;
    }

    public final List<Anime> getFranchiseTimeline() {
        return this.franchiseTimeline;
    }

    public final List<Anime> getRelated() {
        return this.related;
    }

    public final List<Anime> getRecommendations() {
        return this.recommendations;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isWatching() {
        return this.isWatching;
    }

    public final boolean isView() {
        return this.isView;
    }

    public final boolean isWatchLater() {
        return this.isWatchLater;
    }

    public final String getToastMessage() {
        return this.toastMessage;
    }

    public final WatchProgress getLastProgress() {
        return this.lastProgress;
    }

    public final Map<Integer, List<AnimeLanguage>> getEpisodeLanguages() {
        return this.episodeLanguages;
    }

    public final Set<Integer> getViewedEpisodeIds() {
        return this.viewedEpisodeIds;
    }

    public static /* synthetic */ AnimeDetailUiState copy$default$50d5c4ef(AnimeDetailUiState animeDetailUiState, Anime anime, List list, List list2, Anime anime2, Anime anime3, List list3, List list4, List list5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, WatchProgress watchProgress, Map map, Set set, int i) {
        if ((i & 1) != 0) {
            anime = animeDetailUiState.anime;
        }
        if ((i & 2) != 0) {
            list = animeDetailUiState.languages;
        }
        if ((i & 4) != 0) {
            list2 = animeDetailUiState.episodes;
        }
        if ((i & 8) != 0) {
            anime2 = animeDetailUiState.prequelAnime;
        }
        if ((i & 16) != 0) {
            anime3 = animeDetailUiState.sequelAnime;
        }
        if ((i & 32) != 0) {
            list3 = animeDetailUiState.franchiseTimeline;
        }
        if ((i & 64) != 0) {
            list4 = animeDetailUiState.related;
        }
        if ((i & 128) != 0) {
            list5 = animeDetailUiState.recommendations;
        }
        if ((i & 256) != 0) {
            z = animeDetailUiState.isLoading;
        }
        if ((i & 512) != 0) {
            z2 = animeDetailUiState.isLoggedIn;
        }
        if ((i & 1024) != 0) {
            z3 = animeDetailUiState.isFavorite;
        }
        if ((i & 2048) != 0) {
            z4 = animeDetailUiState.isWatching;
        }
        if ((i & 4096) != 0) {
            z5 = animeDetailUiState.isView;
        }
        if ((i & 8192) != 0) {
            z6 = animeDetailUiState.isWatchLater;
        }
        if ((i & 16384) != 0) {
            str = animeDetailUiState.toastMessage;
        }
        if ((i & 32768) != 0) {
            watchProgress = animeDetailUiState.lastProgress;
        }
        if ((i & 65536) != 0) {
            map = animeDetailUiState.episodeLanguages;
        }
        if ((i & 131072) != 0) {
            set = animeDetailUiState.viewedEpisodeIds;
        }
        List list6 = list;
        List list7 = list2;
        List list8 = list3;
        List list9 = list4;
        List list10 = list5;
        Map map2 = map;
        Set set2 = set;
        Intrinsics.checkNotNullParameter(list6, "languages");
        Intrinsics.checkNotNullParameter(list7, "episodes");
        Intrinsics.checkNotNullParameter(list8, "franchiseTimeline");
        Intrinsics.checkNotNullParameter(list9, "related");
        Intrinsics.checkNotNullParameter(list10, "recommendations");
        Intrinsics.checkNotNullParameter(map2, "episodeLanguages");
        Intrinsics.checkNotNullParameter(set2, "viewedEpisodeIds");
        return new AnimeDetailUiState(anime, list6, list7, anime2, anime3, list8, list9, list10, z, z2, z3, z4, z5, z6, str, watchProgress, map2, set2);
    }
}
