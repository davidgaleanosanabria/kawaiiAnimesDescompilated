package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: AnimeRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003H&J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\nH&JU\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0017\u001a\u00020\u000eH&J\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0010\u001a\u00020\nH&J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\f\u001a\u00020\nH&J\u001e\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\"\u001a\u00020\u000eH&J \u0010#\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040$0\u0003H&J\u001e\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010)\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010*J.\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040$2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H¦@¢\u0006\u0002\u0010-J6\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH¦@¢\u0006\u0002\u00101J\"\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H¦@¢\u0006\u0002\u0010-J\u001e\u00104\u001a\u0002052\u0006\u0010)\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000eH¦@¢\u0006\u0002\u00107J\u001c\u00108\u001a\u0002052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0002\u0010-¨\u0006:À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "", "observeAnimes", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "searchAnimes", "query", "", "searchAdvanced", "type", "status", "", "year", "genre", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchWithFilters", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimeById", "id", "getAnimesByGenre", "getAnimesByStatus", "getAnimesByType", "getRecentAnimes", "limit", "getNewAnimes", "getMostViewed", "getPopular", "getMovies", "getCalendar", "broadcastDay", "getCalendarWeek", "", "getWithLatino", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "getWithCastellano", "getLanguagesForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguagesForAnimes", "animeIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendations", "genre1", "genre2", "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelatedAnimes", "ids", "setViewsAnime", "", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertAnimes", "animes", "KawaiiAnimesKMP:composeApp"})
public interface AnimeRepository {
    Flow<List<Anime>> observeAnimes();

    Flow<List<AnimeRecommendationCandidate>> observeRecommendationCandidates();

    Flow<List<Anime>> searchAnimes(String query);

    Flow<List<Anime>> searchAdvanced(String query, String type, Integer status, String year, String genre);

    Object searchWithFilters(FilterOptions filterOptions, Continuation<? super List<Anime>> continuation);

    Flow<Anime> getAnimeById(int id);

    Flow<List<Anime>> getAnimesByGenre(String genre);

    Flow<List<Anime>> getAnimesByStatus(int status);

    Flow<List<Anime>> getAnimesByType(String type);

    Flow<List<Anime>> getRecentAnimes(int limit);

    Flow<List<Anime>> getNewAnimes(int limit);

    Flow<List<Anime>> getMostViewed(int limit);

    Flow<List<Anime>> getPopular(int limit);

    Flow<List<Anime>> getMovies(int limit);

    Flow<List<Anime>> getCalendar(int broadcastDay);

    Flow<Map<Integer, List<Anime>>> getCalendarWeek();

    Flow<List<AnimeWithCount>> getWithLatino(int limit);

    Flow<List<AnimeWithCount>> getWithCastellano(int limit);

    Object getLanguagesForAnime(int i, Continuation<? super List<String>> continuation);

    Object getLanguagesForAnimes(List<Integer> list, Continuation<? super Map<Integer, ? extends List<String>>> continuation);

    Object getRecommendations(int i, String str, String str2, int i2, Continuation<? super List<Anime>> continuation);

    Object getRelatedAnimes(List<Integer> list, Continuation<? super List<Anime>> continuation);

    Object setViewsAnime(int i, int i2, Continuation<? super Unit> continuation);

    Object upsertAnimes$b54a7a$83f29b(List<Anime> list);

    /* JADX INFO: compiled from: AnimeRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Flow searchAdvanced$default(AnimeRepository animeRepository, String str, String str2, Integer num, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchAdvanced");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        return animeRepository.searchAdvanced(str, str2, num, str3, str4);
    }

    static /* synthetic */ Flow getRecentAnimes$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecentAnimes");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return animeRepository.getRecentAnimes(i);
    }

    static /* synthetic */ Flow getNewAnimes$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewAnimes");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return animeRepository.getNewAnimes(i);
    }

    static /* synthetic */ Flow getMostViewed$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMostViewed");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return animeRepository.getMostViewed(i);
    }

    static /* synthetic */ Flow getPopular$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPopular");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return animeRepository.getPopular(i);
    }

    static /* synthetic */ Flow getMovies$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return animeRepository.getMovies(i);
    }

    static /* synthetic */ Flow getWithLatino$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWithLatino");
        }
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return animeRepository.getWithLatino(i);
    }

    static /* synthetic */ Flow getWithCastellano$default(AnimeRepository animeRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWithCastellano");
        }
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return animeRepository.getWithCastellano(i);
    }

    static /* synthetic */ Object getRecommendations$default(AnimeRepository animeRepository, int i, String str, String str2, int i2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecommendations");
        }
        if ((i3 & 8) != 0) {
            i2 = 10;
        }
        return animeRepository.getRecommendations(i, str, str2, i2, continuation);
    }
}
