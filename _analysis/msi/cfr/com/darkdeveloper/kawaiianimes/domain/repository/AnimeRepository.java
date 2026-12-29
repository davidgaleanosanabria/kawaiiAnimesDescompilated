/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlinx.coroutines.flow.Flow
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003H&J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\nH&JU\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nH&\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u0014H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0017\u001a\u00020\u000eH&J\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0010\u001a\u00020\nH&J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\f\u001a\u00020\nH&J\u001e\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\"\u001a\u00020\u000eH&J \u0010#\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040$0\u0003H&J\u001e\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001e\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000eH&J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010)\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010*J.\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040$2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u00a6@\u00a2\u0006\u0002\u0010-J6\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u00101J\"\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u00a6@\u00a2\u0006\u0002\u0010-J\u001e\u00104\u001a\u0002052\u0006\u0010)\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u00107J\u001c\u00108\u001a\u0002052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a6@\u00a2\u0006\u0002\u0010-\u00a8\u0006:\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "", "observeAnimes", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "searchAnimes", "query", "", "searchAdvanced", "type", "status", "", "year", "genre", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchWithFilters", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimeById", "id", "getAnimesByGenre", "getAnimesByStatus", "getAnimesByType", "getRecentAnimes", "limit", "getNewAnimes", "getMostViewed", "getPopular", "getMovies", "getCalendar", "broadcastDay", "getCalendarWeek", "", "getWithLatino", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "getWithCastellano", "getLanguagesForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguagesForAnimes", "animeIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendations", "genre1", "genre2", "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelatedAnimes", "ids", "setViewsAnime", "", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertAnimes", "animes", "KawaiiAnimesKMP:composeApp"})
public interface AnimeRepository {
    public Flow<List<Anime>> observeAnimes();

    public Flow<List<AnimeRecommendationCandidate>> observeRecommendationCandidates();

    public Flow<List<Anime>> searchAnimes(String var1);

    public Flow<List<Anime>> searchAdvanced(String var1, String var2, Integer var3, String var4, String var5);

    public static /* synthetic */ Flow searchAdvanced$default(AnimeRepository animeRepository, String string2, String string3, Integer n, String string4, String string5, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchAdvanced");
        }
        if ((n2 & 1) != 0) {
            string2 = null;
        }
        if ((n2 & 2) != 0) {
            string3 = null;
        }
        if ((n2 & 4) != 0) {
            n = null;
        }
        if ((n2 & 8) != 0) {
            string4 = null;
        }
        if ((n2 & 0x10) != 0) {
            string5 = null;
        }
        return animeRepository.searchAdvanced(string2, string3, n, string4, string5);
    }

    public Object searchWithFilters(FilterOptions var1, Continuation<? super List<Anime>> var2);

    public Flow<Anime> getAnimeById(int var1);

    public Flow<List<Anime>> getAnimesByGenre(String var1);

    public Flow<List<Anime>> getAnimesByStatus(int var1);

    public Flow<List<Anime>> getAnimesByType(String var1);

    public Flow<List<Anime>> getRecentAnimes(int var1);

    public static /* synthetic */ Flow getRecentAnimes$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecentAnimes");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return animeRepository.getRecentAnimes(n);
    }

    public Flow<List<Anime>> getNewAnimes(int var1);

    public static /* synthetic */ Flow getNewAnimes$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewAnimes");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return animeRepository.getNewAnimes(n);
    }

    public Flow<List<Anime>> getMostViewed(int var1);

    public static /* synthetic */ Flow getMostViewed$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMostViewed");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return animeRepository.getMostViewed(n);
    }

    public Flow<List<Anime>> getPopular(int var1);

    public static /* synthetic */ Flow getPopular$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPopular");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return animeRepository.getPopular(n);
    }

    public Flow<List<Anime>> getMovies(int var1);

    public static /* synthetic */ Flow getMovies$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return animeRepository.getMovies(n);
    }

    public Flow<List<Anime>> getCalendar(int var1);

    public Flow<Map<Integer, List<Anime>>> getCalendarWeek();

    public Flow<List<AnimeWithCount>> getWithLatino(int var1);

    public static /* synthetic */ Flow getWithLatino$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWithLatino");
        }
        if ((n2 & 1) != 0) {
            n = 30;
        }
        return animeRepository.getWithLatino(n);
    }

    public Flow<List<AnimeWithCount>> getWithCastellano(int var1);

    public static /* synthetic */ Flow getWithCastellano$default(AnimeRepository animeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWithCastellano");
        }
        if ((n2 & 1) != 0) {
            n = 30;
        }
        return animeRepository.getWithCastellano(n);
    }

    public Object getLanguagesForAnime(int var1, Continuation<? super List<String>> var2);

    public Object getLanguagesForAnimes(List<Integer> var1, Continuation<? super Map<Integer, ? extends List<String>>> var2);

    public Object getRecommendations(int var1, String var2, String var3, int var4, Continuation<? super List<Anime>> var5);

    public static /* synthetic */ Object getRecommendations$default(AnimeRepository animeRepository, int n, String string2, String string3, int n2, Continuation continuation, int n3, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecommendations");
        }
        if ((n3 & 8) != 0) {
            n2 = 10;
        }
        return animeRepository.getRecommendations(n, string2, string3, n2, (Continuation<? super List<Anime>>)continuation);
    }

    public Object getRelatedAnimes(List<Integer> var1, Continuation<? super List<Anime>> var2);

    public Object setViewsAnime(int var1, int var2, Continuation<? super Unit> var3);

    public Object upsertAnimes$b54a7a$83f29b(List<Anime> var1);

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        private static /* synthetic */ Flow searchAdvanced$default(AnimeRepository animeRepository, String string2, String string3, Integer n, String string4, String string5, int n2, Object object) {
            return AnimeRepository.searchAdvanced$default(animeRepository, string2, string3, n, string4, string5, n2, object);
        }

        private static /* synthetic */ Flow getRecentAnimes$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getRecentAnimes$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getNewAnimes$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getNewAnimes$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getMostViewed$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getMostViewed$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getPopular$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getPopular$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getMovies$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getMovies$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getWithLatino$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getWithLatino$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Flow getWithCastellano$default(AnimeRepository animeRepository, int n, int n2, Object object) {
            return AnimeRepository.getWithCastellano$default(animeRepository, n, n2, object);
        }

        private static /* synthetic */ Object getRecommendations$default(AnimeRepository animeRepository, int n, String string2, String string3, int n2, Continuation continuation, int n3, Object object) {
            return AnimeRepository.getRecommendations$default(animeRepository, n, string2, string3, n2, continuation, n3, object);
        }
    }
}

