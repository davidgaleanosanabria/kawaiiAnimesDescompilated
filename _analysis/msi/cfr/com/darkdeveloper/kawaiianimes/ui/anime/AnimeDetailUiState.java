/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b-\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00fb\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u000fH\u00c6\u0003J\t\u0010<\u001a\u00020\u000fH\u00c6\u0003J\t\u0010=\u001a\u00020\u000fH\u00c6\u0003J\t\u0010>\u001a\u00020\u000fH\u00c6\u0003J\t\u0010?\u001a\u00020\u000fH\u00c6\u0003J\t\u0010@\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\u001b\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019H\u00c6\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u00c6\u0003J\u00fd\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u00192\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u00c6\u0001J\u0014\u0010F\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010H\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010I\u001a\u00020\u0006H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010*R\u0011\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010*R\u0011\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010*R\u0011\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010*R\u0011\u0010\u0013\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010*R\u0011\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010*R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R#\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102\u00ca\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006J"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "", "", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "prequelAnime", "sequelAnime", "franchiseTimeline", "related", "recommendations", "isLoading", "", "isLoggedIn", "isFavorite", "isWatching", "isView", "isWatchLater", "toastMessage", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeLanguages", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZZZZZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/util/Map;Ljava/util/Set;)V", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "getLanguages", "()Ljava/util/List;", "getEpisodes", "getPrequelAnime", "getSequelAnime", "getFranchiseTimeline", "getRelated", "getRecommendations", "()Z", "getToastMessage", "()Ljava/lang/String;", "getLastProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getEpisodeLanguages", "()Ljava/util/Map;", "getViewedEpisodeIds", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AnimeDetailUiState {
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

    /*
     * WARNING - void declaration
     */
    private AnimeDetailUiState(Anime anime, List<String> languages, List<Episode> episodes, Anime prequelAnime, Anime sequelAnime, List<Anime> franchiseTimeline2, List<Anime> related, List<Anime> recommendations2, boolean isLoading, boolean isLoggedIn, boolean isFavorite2, boolean isWatching2, boolean isView2, boolean isWatchLater2, String toastMessage, WatchProgress lastProgress, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(franchiseTimeline2, (String)"franchiseTimeline");
        Intrinsics.checkNotNullParameter(related, (String)"related");
        Intrinsics.checkNotNullParameter(recommendations2, (String)"recommendations");
        Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
        Intrinsics.checkNotNullParameter(viewedEpisodeIds, (String)"viewedEpisodeIds");
        this.anime = var1_1;
        this.languages = var2_2;
        this.episodes = var3_3;
        this.prequelAnime = prequelAnime;
        this.sequelAnime = sequelAnime;
        this.franchiseTimeline = franchiseTimeline2;
        this.related = related;
        this.recommendations = recommendations2;
        this.isLoading = isLoading;
        this.isLoggedIn = isLoggedIn;
        this.isFavorite = isFavorite2;
        this.isWatching = isWatching2;
        this.isView = isView2;
        this.isWatchLater = isWatchLater2;
        this.toastMessage = toastMessage;
        this.lastProgress = lastProgress;
        this.episodeLanguages = episodeLanguages;
        this.viewedEpisodeIds = viewedEpisodeIds;
    }

    public /* synthetic */ AnimeDetailUiState(Anime anime, List list, List list2, Anime anime2, Anime anime3, List list3, List list4, List list5, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, String string2, WatchProgress watchProgress, Map map2, Set set, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        list4 = CollectionsKt.emptyList();
        list5 = CollectionsKt.emptyList();
        map2 = MapsKt.emptyMap();
        set = SetsKt.emptySet();
        this(null, list, list2, null, null, list3, list4, list5, true, false, false, false, false, false, null, null, map2, set);
    }

    public final Anime getAnime() {
        return this.anime;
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

    /*
     * WARNING - void declaration
     */
    private static AnimeDetailUiState copy(Anime anime, List<String> languages, List<Episode> episodes, Anime prequelAnime, Anime sequelAnime, List<Anime> franchiseTimeline2, List<Anime> related, List<Anime> recommendations2, boolean isLoading, boolean isLoggedIn, boolean isFavorite2, boolean isWatching2, boolean isView2, boolean isWatchLater2, String toastMessage, WatchProgress lastProgress, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds) {
        void var3_3;
        void var2_2;
        void var1_1;
        Anime anime2;
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(franchiseTimeline2, (String)"franchiseTimeline");
        Intrinsics.checkNotNullParameter(related, (String)"related");
        Intrinsics.checkNotNullParameter(recommendations2, (String)"recommendations");
        Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
        Intrinsics.checkNotNullParameter(viewedEpisodeIds, (String)"viewedEpisodeIds");
        return new AnimeDetailUiState(anime2, (List<String>)var1_1, (List<Episode>)var2_2, (Anime)var3_3, sequelAnime, franchiseTimeline2, related, recommendations2, isLoading, isLoggedIn, isFavorite2, isWatching2, isView2, isWatchLater2, toastMessage, lastProgress, episodeLanguages, viewedEpisodeIds);
    }

    public static /* synthetic */ AnimeDetailUiState copy$default$50d5c4ef(AnimeDetailUiState object, Anime object2, List list, List object3, Anime anime, Anime object4, List list2, List list3, List list4, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, String object5, WatchProgress object6, Map object7, Set set, int n) {
        if ((n & 1) != 0) {
            object2 = ((AnimeDetailUiState)object).anime;
        }
        if ((n & 2) != 0) {
            list = ((AnimeDetailUiState)object).languages;
        }
        if ((n & 4) != 0) {
            object3 = ((AnimeDetailUiState)object).episodes;
        }
        if ((n & 8) != 0) {
            anime = ((AnimeDetailUiState)object).prequelAnime;
        }
        if ((n & 0x10) != 0) {
            object4 = ((AnimeDetailUiState)object).sequelAnime;
        }
        if ((n & 0x20) != 0) {
            list2 = ((AnimeDetailUiState)object).franchiseTimeline;
        }
        if ((n & 0x40) != 0) {
            list3 = ((AnimeDetailUiState)object).related;
        }
        if ((n & 0x80) != 0) {
            list4 = ((AnimeDetailUiState)object).recommendations;
        }
        if ((n & 0x100) != 0) {
            bl = ((AnimeDetailUiState)object).isLoading;
        }
        if ((n & 0x200) != 0) {
            bl2 = ((AnimeDetailUiState)object).isLoggedIn;
        }
        if ((n & 0x400) != 0) {
            bl3 = ((AnimeDetailUiState)object).isFavorite;
        }
        if ((n & 0x800) != 0) {
            bl4 = ((AnimeDetailUiState)object).isWatching;
        }
        if ((n & 0x1000) != 0) {
            bl5 = ((AnimeDetailUiState)object).isView;
        }
        if ((n & 0x2000) != 0) {
            bl6 = ((AnimeDetailUiState)object).isWatchLater;
        }
        if ((n & 0x4000) != 0) {
            object5 = ((AnimeDetailUiState)object).toastMessage;
        }
        if ((n & 0x8000) != 0) {
            object6 = ((AnimeDetailUiState)object).lastProgress;
        }
        if ((n & 0x10000) != 0) {
            object7 = ((AnimeDetailUiState)object).episodeLanguages;
        }
        if ((n & 0x20000) != 0) {
            set = ((AnimeDetailUiState)object).viewedEpisodeIds;
        }
        Anime anime2 = object2;
        List<String> list5 = list;
        List<Episode> list6 = object3;
        Anime anime3 = anime;
        Anime anime4 = object4;
        List<Anime> list7 = list2;
        List<Anime> list8 = list3;
        boolean bl7 = bl;
        boolean bl8 = bl2;
        boolean bl9 = bl3;
        boolean bl10 = bl4;
        boolean bl11 = bl5;
        String string2 = object5;
        WatchProgress watchProgress = object6;
        Map<Integer, List<AnimeLanguage>> map2 = object7;
        object7 = set;
        object6 = map2;
        object5 = watchProgress;
        String string3 = string2;
        bl5 = bl6;
        bl4 = bl11;
        bl3 = bl10;
        bl2 = bl9;
        bl = bl8;
        boolean bl12 = bl7;
        list3 = list4;
        list2 = list8;
        object4 = list7;
        anime = anime4;
        object3 = anime3;
        list = list6;
        object2 = list5;
        object = anime2;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"languages");
        Intrinsics.checkNotNullParameter(list, (String)"episodes");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"franchiseTimeline");
        Intrinsics.checkNotNullParameter(list2, (String)"related");
        Intrinsics.checkNotNullParameter(list3, (String)"recommendations");
        Intrinsics.checkNotNullParameter((Object)object6, (String)"episodeLanguages");
        Intrinsics.checkNotNullParameter((Object)object7, (String)"viewedEpisodeIds");
        return new AnimeDetailUiState((Anime)object, (List<String>)object2, list, (Anime)object3, anime, (List<Anime>)object4, list2, list3, bl12, bl, bl2, bl3, bl4, bl5, string3, (WatchProgress)object5, (Map<Integer, ? extends List<? extends AnimeLanguage>>)object6, (Set<Integer>)object7);
    }

    public final String toString() {
        return "AnimeDetailUiState(anime=" + this.anime + ", languages=" + this.languages + ", episodes=" + this.episodes + ", prequelAnime=" + this.prequelAnime + ", sequelAnime=" + this.sequelAnime + ", franchiseTimeline=" + this.franchiseTimeline + ", related=" + this.related + ", recommendations=" + this.recommendations + ", isLoading=" + this.isLoading + ", isLoggedIn=" + this.isLoggedIn + ", isFavorite=" + this.isFavorite + ", isWatching=" + this.isWatching + ", isView=" + this.isView + ", isWatchLater=" + this.isWatchLater + ", toastMessage=" + this.toastMessage + ", lastProgress=" + this.lastProgress + ", episodeLanguages=" + this.episodeLanguages + ", viewedEpisodeIds=" + this.viewedEpisodeIds + ")";
    }

    public final int hashCode() {
        int n = this.anime == null ? 0 : this.anime.hashCode();
        n = n * 31 + ((Object)this.languages).hashCode();
        n = n * 31 + ((Object)this.episodes).hashCode();
        n = n * 31 + (this.prequelAnime == null ? 0 : this.prequelAnime.hashCode());
        n = n * 31 + (this.sequelAnime == null ? 0 : this.sequelAnime.hashCode());
        n = n * 31 + ((Object)this.franchiseTimeline).hashCode();
        n = n * 31 + ((Object)this.related).hashCode();
        n = n * 31 + ((Object)this.recommendations).hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoading);
        n = n * 31 + Boolean.hashCode(this.isLoggedIn);
        n = n * 31 + Boolean.hashCode(this.isFavorite);
        n = n * 31 + Boolean.hashCode(this.isWatching);
        n = n * 31 + Boolean.hashCode(this.isView);
        n = n * 31 + Boolean.hashCode(this.isWatchLater);
        n = n * 31 + (this.toastMessage == null ? 0 : this.toastMessage.hashCode());
        n = n * 31 + (this.lastProgress == null ? 0 : this.lastProgress.hashCode());
        n = n * 31 + ((Object)this.episodeLanguages).hashCode();
        n = n * 31 + ((Object)this.viewedEpisodeIds).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AnimeDetailUiState animeDetailUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDetailUiState)) {
            return false;
        }
        animeDetailUiState = animeDetailUiState;
        if (!Intrinsics.areEqual((Object)this.anime, (Object)animeDetailUiState.anime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.languages, animeDetailUiState.languages)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.episodes, animeDetailUiState.episodes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.prequelAnime, (Object)animeDetailUiState.prequelAnime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sequelAnime, (Object)animeDetailUiState.sequelAnime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.franchiseTimeline, animeDetailUiState.franchiseTimeline)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.related, animeDetailUiState.related)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.recommendations, animeDetailUiState.recommendations)) {
            return false;
        }
        if (this.isLoading != animeDetailUiState.isLoading) {
            return false;
        }
        if (this.isLoggedIn != animeDetailUiState.isLoggedIn) {
            return false;
        }
        if (this.isFavorite != animeDetailUiState.isFavorite) {
            return false;
        }
        if (this.isWatching != animeDetailUiState.isWatching) {
            return false;
        }
        if (this.isView != animeDetailUiState.isView) {
            return false;
        }
        if (this.isWatchLater != animeDetailUiState.isWatchLater) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.toastMessage, (Object)animeDetailUiState.toastMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastProgress, (Object)animeDetailUiState.lastProgress)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.episodeLanguages, animeDetailUiState.episodeLanguages)) {
            return false;
        }
        return Intrinsics.areEqual(this.viewedEpisodeIds, animeDetailUiState.viewedEpisodeIds);
    }

    public AnimeDetailUiState() {
        this(null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262143);
    }
}

