/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u0003H&J,\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J,\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00172\u0006\u0010\u0013\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\nJ$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0010H\u00a6@\u00a2\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a6@\u00a2\u0006\u0002\u0010!J\u001c\u0010\"\u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004H\u00a6@\u00a2\u0006\u0002\u0010!\u00a8\u0006$\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "", "getPlayersForEpisode", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "episodeId", "", "getPlayerById", "playerId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayersForEpisodeAndLanguage", "language", "", "getAvailableLanguages", "getServers", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "getServersForPlayer", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "animeId", "number", "getPlaybackServersForPlayer", "getEpisodeLanguagesForAnime", "", "getAvailableLanguagesByAnimeNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPlayerUrl", "player", "server", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Player;Lcom/darkdeveloper/kawaiianimes/domain/model/Server;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertPlayers", "", "players", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertServers", "servers", "KawaiiAnimesKMP:composeApp"})
public interface PlayerRepository {
    public Flow<List<Player>> getPlayersForEpisode(int var1);

    public Object getPlayerById(int var1, Continuation<? super Player> var2);

    public Flow<List<Player>> getPlayersForEpisodeAndLanguage(int var1, String var2);

    public Object getAvailableLanguages(int var1, Continuation<? super List<String>> var2);

    public Flow<List<Server>> getServers();

    public Flow<List<ServerPlayer>> getServersForPlayer(int var1, int var2, String var3);

    /*
     * WARNING - void declaration
     */
    default public Flow<List<ServerPlayer>> getPlaybackServersForPlayer(int animeId, int number, String language) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        return this.getServersForPlayer((int)var1_1, (int)var2_2, (String)var3_3);
    }

    public Object getEpisodeLanguagesForAnime(int var1, Continuation<? super Map<Integer, ? extends List<String>>> var2);

    public Object getAvailableLanguagesByAnimeNumber(int var1, int var2, Continuation<? super List<String>> var3);

    public Object buildPlayerUrl$2baa7a65(Player var1, Server var2);

    public Object upsertPlayers$b54a7a$83f29b(List<Player> var1);

    public Object upsertServers$b54a7a$83f29b(List<Server> var1);

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Flow access$getPlaybackServersForPlayer$jd(PlayerRepository $this, int animeId, int number, String language) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.getPlaybackServersForPlayer((int)var1_1, (int)var2_2, (String)var3_3);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Flow<List<ServerPlayer>> getPlaybackServersForPlayer(PlayerRepository $this, int animeId, int number, String language) {
            void var3_3;
            void var2_2;
            void var1_1;
            PlayerRepository playerRepository;
            Intrinsics.checkNotNullParameter((Object)language, (String)"language");
            return PlayerRepository.access$getPlaybackServersForPlayer$jd(playerRepository, (int)var1_1, (int)var2_2, (String)var3_3);
        }
    }
}

