package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: UserListsRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0003H\u0016J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u0003H\u0016J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H&J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u001c\u0010\u0015J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u001e\u0010\u0015J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b \u0010\u0015J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b\"\u0010\u0015J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b$\u0010\u0015J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b&\u0010\u0015J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b(\u0010\u0015J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\b*\u0010\u0015J\u000e\u0010+\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH¦@¢\u0006\u0004\b/\u0010,J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH¦@¢\u0006\u0004\b1\u0010,J\u000e\u00102\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010,J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH¦@¢\u0006\u0004\b4\u0010,J\u0014\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00040\u0003H&J\u0018\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u0018\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010<\u001a\u000208H¦@¢\u0006\u0004\b=\u0010>J\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010<\u001a\u000208H¦@¢\u0006\u0004\b@\u0010>J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u00109\u001a\u00020\u0005H¦@¢\u0006\u0004\bB\u0010\u0015J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0004\bD\u0010\u0015J\u001c\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u0016\u0010F\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010G\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010HJ\u0016\u0010I\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u00040\u00032\b\b\u0002\u0010L\u001a\u00020\u0005H&J\u0016\u0010M\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010N\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u000e\u0010O\u001a\u00020\u001bH¦@¢\u0006\u0002\u0010,J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH¦@¢\u0006\u0004\bQ\u0010,J\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH¦@¢\u0006\u0004\bS\u0010,J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH¦@¢\u0006\u0004\bU\u0010,¨\u0006VÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "", "observeFavorites", "Lkotlinx/coroutines/flow/Flow;", "", "", "observeWatching", "observeViews", "observeWatchLater", "observeWatchedDownloadIds", "", "", "observeFollowedAnimeIds", "observeFavoritesWithAnime", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "observeWatchingWithAnime", "observeViewsWithAnime", "observeWatchLaterWithAnime", "isFavorite", "", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWatching", "isView", "isWatchLater", "addFavorite", "Lkotlin/Result;", "", "addFavorite-gIAlu-s", "removeFavorite", "removeFavorite-gIAlu-s", "addWatching", "addWatching-gIAlu-s", "removeWatching", "removeWatching-gIAlu-s", "addView", "addView-gIAlu-s", "removeView", "removeView-gIAlu-s", "addWatchLater", "addWatchLater-gIAlu-s", "removeWatchLater", "removeWatchLater-gIAlu-s", "hasAnyLocalLists", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsReverseSync", "syncAllLists", "syncAllLists-IoAF18A", "refreshAllLists", "refreshAllLists-IoAF18A", "migrateGuestData", "uploadLocalProgress", "uploadLocalProgress-IoAF18A", "observeKeepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "getProgressForEpisode", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeId", "observeProgressForAnime", "updateProgress", "progress", "updateProgress-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgressLocally", "updateProgressLocally-gIAlu-s", "deleteEpisodeProgress", "deleteEpisodeProgress-gIAlu-s", "deleteAnimeProgress", "deleteAnimeProgress-gIAlu-s", "observeViewedEpisodes", "isEpisodeViewed", "markEpisodeViewed", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unmarkEpisodeViewed", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "limit", "addToSearchHistory", "removeFromSearchHistory", "clearSearchHistory", "getMigrationRescueJson", "getMigrationRescueJson-IoAF18A", "getSyncDiagnosticLog", "getSyncDiagnosticLog-IoAF18A", "clearMigrationRescue", "clearMigrationRescue-IoAF18A", "KawaiiAnimesKMP:composeApp"})
public interface UserListsRepository {
    Flow<List<Integer>> observeFavorites();

    Flow<List<Integer>> observeWatching();

    Flow<List<Integer>> observeViews();

    Flow<List<Integer>> observeWatchLater();

    Flow<List<ProfileAnimeItem>> observeFavoritesWithAnime();

    Flow<List<ProfileAnimeItem>> observeWatchingWithAnime();

    Flow<List<ProfileAnimeItem>> observeViewsWithAnime();

    Flow<List<ProfileAnimeItem>> observeWatchLaterWithAnime();

    Object isFavorite(int i, Continuation<? super Boolean> continuation);

    Object isWatching(int i, Continuation<? super Boolean> continuation);

    Object isView(int i, Continuation<? super Boolean> continuation);

    Object isWatchLater(int i, Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: addFavorite-gIAlu-s */
    Object mo284addFavoritegIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeFavorite-gIAlu-s */
    Object mo285removeFavoritegIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: addWatching-gIAlu-s */
    Object mo286addWatchinggIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeWatching-gIAlu-s */
    Object mo287removeWatchinggIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: addView-gIAlu-s */
    Object mo288addViewgIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeView-gIAlu-s */
    Object mo289removeViewgIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: addWatchLater-gIAlu-s */
    Object mo290addWatchLatergIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: removeWatchLater-gIAlu-s */
    Object mo291removeWatchLatergIAlus(int i, Continuation<? super Result<Unit>> continuation);

    Object hasAnyLocalLists(Continuation<? super Boolean> continuation);

    Object needsReverseSync(Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: syncAllLists-IoAF18A */
    Object mo294syncAllListsIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: refreshAllLists-IoAF18A */
    Object mo296refreshAllListsIoAF18A(Continuation<? super Result<Unit>> continuation);

    Object migrateGuestData(Continuation<? super Integer> continuation);

    /* JADX INFO: renamed from: uploadLocalProgress-IoAF18A */
    Object mo298uploadLocalProgressIoAF18A(Continuation<? super Result<Unit>> continuation);

    Flow<List<KeepWatchingItem>> observeKeepWatching();

    Object getProgressForEpisode(int i, Continuation<? super WatchProgress> continuation);

    Flow<WatchProgress> observeProgressForAnime(int animeId);

    /* JADX INFO: renamed from: updateProgress-gIAlu-s */
    Object mo299updateProgressgIAlus(WatchProgress watchProgress, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: updateProgressLocally-gIAlu-s */
    Object mo300updateProgressLocallygIAlus(WatchProgress watchProgress, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteEpisodeProgress-gIAlu-s */
    Object mo301deleteEpisodeProgressgIAlus(int i, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteAnimeProgress-gIAlu-s */
    Object mo302deleteAnimeProgressgIAlus(int i, Continuation<? super Result<Unit>> continuation);

    Flow<List<Integer>> observeViewedEpisodes(int animeId);

    Object isEpisodeViewed(int i, Continuation<? super Boolean> continuation);

    Object markEpisodeViewed(int i, int i2, Continuation<? super Unit> continuation);

    Object unmarkEpisodeViewed(int i, Continuation<? super Unit> continuation);

    Flow<List<SearchedAnime>> observeSearchHistory(int limit);

    Object addToSearchHistory(int i, Continuation<? super Unit> continuation);

    Object removeFromSearchHistory(int i, Continuation<? super Unit> continuation);

    Object clearSearchHistory(Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: getMigrationRescueJson-IoAF18A */
    Object mo303getMigrationRescueJsonIoAF18A(Continuation<? super Result<String>> continuation);

    /* JADX INFO: renamed from: getSyncDiagnosticLog-IoAF18A */
    Object mo304getSyncDiagnosticLogIoAF18A(Continuation<? super Result<String>> continuation);

    /* JADX INFO: renamed from: clearMigrationRescue-IoAF18A */
    Object mo305clearMigrationRescueIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: compiled from: UserListsRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Flow<Set<String>> observeWatchedDownloadIds(UserListsRepository $this) {
            return $this.observeWatchedDownloadIds();
        }

        @Deprecated
        private static Flow<Set<Integer>> observeFollowedAnimeIds(UserListsRepository $this) {
            return $this.observeFollowedAnimeIds();
        }
    }

    default Flow<Set<String>> observeWatchedDownloadIds() {
        return FlowKt.flowOf(SetsKt.emptySet());
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository$observeFollowedAnimeIds$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserListsRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository$observeFollowedAnimeIds$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "watching", "", "later"})
    @DebugMetadata(f = "UserListsRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository$observeFollowedAnimeIds$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends Integer>, List<? extends Integer>, Continuation<? super Set<? extends Integer>>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        private static Object invoke(List<Integer> list, List<Integer> list2, Continuation<? super Set<Integer>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = list2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            List watching = (List) this.L$0;
            List later = (List) this.L$1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return CollectionsKt.toSet(CollectionsKt.plus(watching, later));
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) p3);
            anonymousClass1.L$0 = (List) p1;
            anonymousClass1.L$1 = (List) p2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }
    }

    default Flow<Set<Integer>> observeFollowedAnimeIds() {
        return FlowKt.combine(observeWatching(), observeWatchLater(), new AnonymousClass1(null));
    }

    static /* synthetic */ Flow observeSearchHistory$default(UserListsRepository userListsRepository, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeSearchHistory");
        }
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return userListsRepository.observeSearchHistory(i);
    }
}
