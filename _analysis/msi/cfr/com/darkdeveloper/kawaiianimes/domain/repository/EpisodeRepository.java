/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlinx.coroutines.flow.Flow
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007H&J\u001a\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\f0\u0003H&J \u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ \u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\"\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "", "getEpisodesForAnime", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "animeId", "", "getRecentEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "limit", "getCalendarLatestEpisodes", "", "getEpisode", "number", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreviousEpisode", "currentNumber", "getNextEpisode", "getLanguagesForEpisode", "", "episodeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEpisodeWithAnime", "countEpisodesForAnime", "", "upsertEpisodes", "", "episodes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAdRewarded", "markPointUnlocked", "isPointUnlocked", "", "KawaiiAnimesKMP:composeApp"})
public interface EpisodeRepository {
    public Flow<List<Episode>> getEpisodesForAnime(int var1);

    public Flow<List<EpisodeWithAnime>> getRecentEpisodes(int var1);

    public static /* synthetic */ Flow getRecentEpisodes$default(EpisodeRepository episodeRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecentEpisodes");
        }
        if ((n2 & 1) != 0) {
            n = 20;
        }
        return episodeRepository.getRecentEpisodes(n);
    }

    public Flow<Map<Integer, Episode>> getCalendarLatestEpisodes();

    public Object getEpisode(int var1, int var2, Continuation<? super Episode> var3);

    public Object getPreviousEpisode(int var1, int var2, Continuation<? super Episode> var3);

    public Object getNextEpisode(int var1, int var2, Continuation<? super Episode> var3);

    public Object getLanguagesForEpisode(int var1, Continuation<? super List<String>> var2);

    public Object getEpisodeWithAnime(int var1, int var2, Continuation<? super EpisodeWithAnime> var3);

    public Object countEpisodesForAnime(int var1, Continuation<? super Long> var2);

    public Object upsertEpisodes$b54a7a$83f29b(List<Episode> var1);

    public Object markAdRewarded(int var1, Continuation<? super Unit> var2);

    public Object markPointUnlocked(int var1, Continuation<? super Unit> var2);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Object isPointUnlocked$7899b44e(int var1, ContinuationImpl var2);

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        private static /* synthetic */ Flow getRecentEpisodes$default(EpisodeRepository episodeRepository, int n, int n2, Object object) {
            return EpisodeRepository.getRecentEpisodes$default(episodeRepository, n, n2, object);
        }
    }
}

