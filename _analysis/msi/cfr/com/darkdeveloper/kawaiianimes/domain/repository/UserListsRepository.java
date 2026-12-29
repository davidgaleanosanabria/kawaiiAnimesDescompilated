/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function3
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0003H\u0016J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u0003H\u0016J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b\u001c\u0010\u0015J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b\u001e\u0010\u0015J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b \u0010\u0015J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b\"\u0010\u0015J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b$\u0010\u0015J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b&\u0010\u0015J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b(\u0010\u0015J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b*\u0010\u0015J\u000e\u0010+\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u00a6@\u00a2\u0006\u0004\b/\u0010,J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u00a6@\u00a2\u0006\u0004\b1\u0010,J\u000e\u00102\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010,J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u00a6@\u00a2\u0006\u0004\b4\u0010,J\u0014\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00040\u0003H&J\u0018\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010<\u001a\u000208H\u00a6@\u00a2\u0006\u0004\b=\u0010>J\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010<\u001a\u000208H\u00a6@\u00a2\u0006\u0004\b@\u0010>J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u00109\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\bB\u0010\u0015J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\bD\u0010\u0015J\u001c\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u0016\u0010F\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010G\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010HJ\u0016\u0010I\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u00040\u00032\b\b\u0002\u0010L\u001a\u00020\u0005H&J\u0016\u0010M\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010N\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010O\u001a\u00020\u001bH\u00a6@\u00a2\u0006\u0002\u0010,J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u00a6@\u00a2\u0006\u0004\bQ\u0010,J\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u00a6@\u00a2\u0006\u0004\bS\u0010,J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u00a6@\u00a2\u0006\u0004\bU\u0010,\u00a8\u0006V\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "", "observeFavorites", "Lkotlinx/coroutines/flow/Flow;", "", "", "observeWatching", "observeViews", "observeWatchLater", "observeWatchedDownloadIds", "", "", "observeFollowedAnimeIds", "observeFavoritesWithAnime", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "observeWatchingWithAnime", "observeViewsWithAnime", "observeWatchLaterWithAnime", "isFavorite", "", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWatching", "isView", "isWatchLater", "addFavorite", "Lkotlin/Result;", "", "addFavorite-gIAlu-s", "removeFavorite", "removeFavorite-gIAlu-s", "addWatching", "addWatching-gIAlu-s", "removeWatching", "removeWatching-gIAlu-s", "addView", "addView-gIAlu-s", "removeView", "removeView-gIAlu-s", "addWatchLater", "addWatchLater-gIAlu-s", "removeWatchLater", "removeWatchLater-gIAlu-s", "hasAnyLocalLists", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsReverseSync", "syncAllLists", "syncAllLists-IoAF18A", "refreshAllLists", "refreshAllLists-IoAF18A", "migrateGuestData", "uploadLocalProgress", "uploadLocalProgress-IoAF18A", "observeKeepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "getProgressForEpisode", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeId", "observeProgressForAnime", "updateProgress", "progress", "updateProgress-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgressLocally", "updateProgressLocally-gIAlu-s", "deleteEpisodeProgress", "deleteEpisodeProgress-gIAlu-s", "deleteAnimeProgress", "deleteAnimeProgress-gIAlu-s", "observeViewedEpisodes", "isEpisodeViewed", "markEpisodeViewed", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unmarkEpisodeViewed", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "limit", "addToSearchHistory", "removeFromSearchHistory", "clearSearchHistory", "getMigrationRescueJson", "getMigrationRescueJson-IoAF18A", "getSyncDiagnosticLog", "getSyncDiagnosticLog-IoAF18A", "clearMigrationRescue", "clearMigrationRescue-IoAF18A", "KawaiiAnimesKMP:composeApp"})
public interface UserListsRepository {
    public Flow<List<Integer>> observeFavorites();

    public Flow<List<Integer>> observeWatching();

    public Flow<List<Integer>> observeViews();

    public Flow<List<Integer>> observeWatchLater();

    default public Flow<Set<String>> observeWatchedDownloadIds() {
        return FlowKt.flowOf((Object)SetsKt.emptySet());
    }

    default public Flow<Set<Integer>> observeFollowedAnimeIds() {
        return FlowKt.combine(this.observeWatching(), this.observeWatchLater(), (Function3)((Function3)new Function3<List<? extends Integer>, List<? extends Integer>, Continuation<? super Set<? extends Integer>>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                List list = (List)this.L$0;
                List list2 = (List)this.L$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return CollectionsKt.toSet((Iterable)CollectionsKt.plus((Collection)list, (Iterable)list2));
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(List<Integer> p1, List<Integer> p2, Continuation<? super Set<Integer>> p3) {
                void var1_1;
                List<Integer> list;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = list;
                var2_2.L$1 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public Flow<List<ProfileAnimeItem>> observeFavoritesWithAnime();

    public Flow<List<ProfileAnimeItem>> observeWatchingWithAnime();

    public Flow<List<ProfileAnimeItem>> observeViewsWithAnime();

    public Flow<List<ProfileAnimeItem>> observeWatchLaterWithAnime();

    public Object isFavorite(int var1, Continuation<? super Boolean> var2);

    public Object isWatching(int var1, Continuation<? super Boolean> var2);

    public Object isView(int var1, Continuation<? super Boolean> var2);

    public Object isWatchLater(int var1, Continuation<? super Boolean> var2);

    public Object addFavorite-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object removeFavorite-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object addWatching-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object removeWatching-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object addView-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object removeView-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object addWatchLater-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object removeWatchLater-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object hasAnyLocalLists(Continuation<? super Boolean> var1);

    public Object needsReverseSync(Continuation<? super Boolean> var1);

    public Object syncAllLists-IoAF18A(Continuation<? super Result<Unit>> var1);

    public Object refreshAllLists-IoAF18A(Continuation<? super Result<Unit>> var1);

    public Object migrateGuestData(Continuation<? super Integer> var1);

    public Object uploadLocalProgress-IoAF18A(Continuation<? super Result<Unit>> var1);

    public Flow<List<KeepWatchingItem>> observeKeepWatching();

    public Object getProgressForEpisode(int var1, Continuation<? super WatchProgress> var2);

    public Flow<WatchProgress> observeProgressForAnime(int var1);

    public Object updateProgress-gIAlu-s(WatchProgress var1, Continuation<? super Result<Unit>> var2);

    public Object updateProgressLocally-gIAlu-s(WatchProgress var1, Continuation<? super Result<Unit>> var2);

    public Object deleteEpisodeProgress-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Object deleteAnimeProgress-gIAlu-s(int var1, Continuation<? super Result<Unit>> var2);

    public Flow<List<Integer>> observeViewedEpisodes(int var1);

    public Object isEpisodeViewed(int var1, Continuation<? super Boolean> var2);

    public Object markEpisodeViewed(int var1, int var2, Continuation<? super Unit> var3);

    public Object unmarkEpisodeViewed(int var1, Continuation<? super Unit> var2);

    public Flow<List<SearchedAnime>> observeSearchHistory(int var1);

    public static /* synthetic */ Flow observeSearchHistory$default(UserListsRepository userListsRepository, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeSearchHistory");
        }
        if ((n2 & 1) != 0) {
            n = 30;
        }
        return userListsRepository.observeSearchHistory(n);
    }

    public Object addToSearchHistory(int var1, Continuation<? super Unit> var2);

    public Object removeFromSearchHistory(int var1, Continuation<? super Unit> var2);

    public Object clearSearchHistory(Continuation<? super Unit> var1);

    public Object getMigrationRescueJson-IoAF18A(Continuation<? super Result<String>> var1);

    public Object getSyncDiagnosticLog-IoAF18A(Continuation<? super Result<String>> var1);

    public Object clearMigrationRescue-IoAF18A(Continuation<? super Result<Unit>> var1);

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        @Deprecated
        private static Flow<Set<String>> observeWatchedDownloadIds(UserListsRepository $this) {
            return $this.observeWatchedDownloadIds();
        }

        @Deprecated
        private static Flow<Set<Integer>> observeFollowedAnimeIds(UserListsRepository $this) {
            return $this.observeFollowedAnimeIds();
        }

        private static /* synthetic */ Flow observeSearchHistory$default(UserListsRepository userListsRepository, int n, int n2, Object object) {
            return UserListsRepository.observeSearchHistory$default(userListsRepository, n, n2, object);
        }
    }
}

