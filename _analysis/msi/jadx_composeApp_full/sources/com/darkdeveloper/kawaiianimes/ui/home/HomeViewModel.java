package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCastellanoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLatinoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMostViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecentAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRelatedAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.ObserveRecommendationCandidatesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetRecentEpisodesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.ObserveSyncStateUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.SyncCatalogUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.DeleteAnimeProgressUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.GetKeepWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.HasAnyLocalListsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.MigrateGuestDataUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.NeedsReverseSyncUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveFavoritesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveViewsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.RefreshUserListsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.SyncUserListsUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0006\u0010B\u001a\u00020CJ\u0006\u0010N\u001a\u00020CJ=\u0010O\u001a\b\u0012\u0004\u0012\u0002HQ0P\"\u0004\b\u0000\u0010Q2\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002HQ0P0S2\u0006\u0010T\u001a\u0002HQ2\u0006\u0010U\u001a\u00020VH\u0002¢\u0006\u0002\u0010WJ\b\u0010X\u001a\u00020CH\u0014J\u000e\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020[J\u0006\u0010\\\u001a\u00020CJ\u000e\u0010]\u001a\u00020=H\u0082@¢\u0006\u0002\u0010^R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020403¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0908X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0908X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020=08X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020=03¢\u0006\b\n\u0000\u001a\u0004\b>\u00106R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020=08X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020=03¢\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0016\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E08X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E03¢\u0006\b\n\u0000\u001a\u0004\bG\u00106R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020I03¢\u0006\u000e\n\u0000\u0012\u0004\bJ\u0010K\u001a\u0004\bL\u00106R\u000e\u0010M\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b`\u0012\b\ba\u0012\u0004\b\u0003\u0010\u0000¨\u0006_"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "getKeepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/GetKeepWatchingUseCase;", "getRecentEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetRecentEpisodesUseCase;", "getRecentAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;", "getLatinos", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;", "getCastellanos", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/ObserveRecommendationCandidatesUseCase;", "getRecommendationAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;", "observeFavorites", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveFavoritesUseCase;", "observeWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveWatchingUseCase;", "observeViews", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewsUseCase;", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "getMostViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "syncUserLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase;", "refreshUserLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RefreshUserListsUseCase;", "hasAnyLocalLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/HasAnyLocalListsUseCase;", "needsReverseSync", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/NeedsReverseSyncUseCase;", "migrateGuestData", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MigrateGuestDataUseCase;", "deleteAnimeProgress", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteAnimeProgressUseCase;", "syncCatalog", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/SyncCatalogUseCase;", "observeSyncState", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/ObserveSyncStateUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/GetKeepWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetRecentEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/ObserveRecommendationCandidatesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveFavoritesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RefreshUserListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/HasAnyLocalListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/NeedsReverseSyncUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MigrateGuestDataUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteAnimeProgressUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/SyncCatalogUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/ObserveSyncStateUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "syncState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "getSyncState", "()Lkotlinx/coroutines/flow/StateFlow;", "_populars", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "_mostViewed", "_isRefreshing", "", "isRefreshing", "_adFreeNoticeDismissed", "adFreeNoticeDismissed", "getAdFreeNoticeDismissed", "dismissAdFreeNotice", "", "_refreshOutcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "refreshOutcome", "getRefreshOutcome", "homeState", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeUiState;", "getHomeState$annotations", "()V", "getHomeState", "initialRefreshStarted", "refreshFromNotification", "resilientFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "source", "Lkotlin/Function0;", "fallback", "name", "", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "onCleared", "deleteKeepWatching", "animeId", "", "refresh", "syncUserListsInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n233#2:388\n235#2:390\n105#3:389\n102#4,2:391\n104#4:402\n102#4,2:403\n104#4:414\n102#4,2:415\n104#4:426\n133#4,2:427\n135#4:438\n71#4,2:439\n73#4:450\n102#4,2:451\n104#4:462\n102#4,2:464\n104#4:475\n133#4,2:476\n135#4:487\n71#4,2:488\n73#4:499\n133#4,2:500\n135#4:511\n102#4,2:512\n104#4:523\n133#4,2:524\n135#4:535\n102#4,2:536\n104#4:547\n133#4,2:548\n135#4:559\n31#5,9:393\n31#5,9:405\n31#5,9:417\n31#5,9:429\n31#5,9:441\n31#5,9:453\n31#5,9:466\n31#5,9:478\n31#5,9:490\n31#5,9:502\n31#5,9:514\n31#5,9:526\n31#5,9:538\n31#5,9:550\n1#6:463\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n*L\n123#1:388\n123#1:390\n123#1:389\n191#1:391,2\n191#1:402\n235#1:403,2\n235#1:414\n307#1:415,2\n307#1:426\n312#1:427,2\n312#1:438\n317#1:439,2\n317#1:450\n320#1:451,2\n320#1:462\n322#1:464,2\n322#1:475\n326#1:476,2\n326#1:487\n330#1:488,2\n330#1:499\n334#1:500,2\n334#1:511\n335#1:512,2\n335#1:523\n340#1:524,2\n340#1:535\n345#1:536,2\n345#1:547\n350#1:548,2\n350#1:559\n191#1:393,9\n235#1:405,9\n307#1:417,9\n312#1:429,9\n317#1:441,9\n320#1:453,9\n322#1:466,9\n326#1:478,9\n330#1:490,9\n334#1:502,9\n335#1:514,9\n340#1:526,9\n345#1:538,9\n350#1:550,9\n*E\n"})
public final class HomeViewModel extends ViewModel {
    private final GetRelatedAnimesUseCase getRecommendationAnimes;
    private final GetPopularAnimesUseCase getPopular;
    private final GetMostViewedUseCase getMostViewed;
    private final SessionManager sessionManager;
    private final SyncUserListsUseCase syncUserLists;
    private final RefreshUserListsUseCase refreshUserLists;
    private final HasAnyLocalListsUseCase hasAnyLocalLists;
    private final NeedsReverseSyncUseCase needsReverseSync;
    private final MigrateGuestDataUseCase migrateGuestData;
    private final DeleteAnimeProgressUseCase deleteAnimeProgress;
    private final SyncCatalogUseCase syncCatalog;
    private final Logger log;
    private final StateFlow<SyncState> syncState;
    private final MutableStateFlow<List<Anime>> _populars;
    private final MutableStateFlow<List<Anime>> _mostViewed;
    private final MutableStateFlow<Boolean> _isRefreshing;
    private final StateFlow<Boolean> isRefreshing;
    private final MutableStateFlow<Boolean> _adFreeNoticeDismissed;
    private final StateFlow<Boolean> adFreeNoticeDismissed;
    private final MutableStateFlow<RefreshOutcome> _refreshOutcome;
    private final StateFlow<RefreshOutcome> refreshOutcome;
    private final StateFlow<HomeUiState> homeState;
    private boolean initialRefreshStarted;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$syncUserListsInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$syncUserListsInternal$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HomeViewModel.kt", l = {305, 315, 316, 321, 331, 336, 346}, nl = {306, 316, 317, 322, 332, 337, 347}, i = {0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6}, s = {"L$0", "L$0", "L$0", "Z$0", "L$0", "Z$0", "Z$1", "L$0", "Z$0", "Z$1", "L$0", "L$2", "Z$0", "Z$1", "L$0", "Z$0", "Z$1"}, n = {"success", "success", "success", "needs", "success", "needs", "hasLocal", "success", "needs", "hasLocal", "success", "error", "needs", "hasLocal", "success", "needs", "hasLocal"}, m = "syncUserListsInternal", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel", v = 2)
    static final class C03971 extends ContinuationImpl {
        Ref.BooleanRef L$0$5f790d9c;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        /* synthetic */ Object result;
        int label;

        C03971(Continuation<? super C03971> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.syncUserListsInternal((Continuation) this);
        }
    }

    private static /* synthetic */ void getHomeState$annotations() {
    }

    public HomeViewModel(GetKeepWatchingUseCase getKeepWatching, GetRecentEpisodesUseCase getRecentEpisodes, GetRecentAnimesUseCase getRecentAnimes, GetLatinoAnimesUseCase getLatinos, GetCastellanoAnimesUseCase getCastellanos, ObserveRecommendationCandidatesUseCase observeRecommendationCandidates, GetRelatedAnimesUseCase getRecommendationAnimes, ObserveFavoritesUseCase observeFavorites, ObserveWatchingUseCase observeWatching, ObserveViewsUseCase observeViews, ObserveSearchHistoryUseCase observeSearchHistory, GetPopularAnimesUseCase getPopular, GetMostViewedUseCase getMostViewed, SessionManager sessionManager, SyncUserListsUseCase syncUserLists, RefreshUserListsUseCase refreshUserLists, HasAnyLocalListsUseCase hasAnyLocalLists, NeedsReverseSyncUseCase needsReverseSync, MigrateGuestDataUseCase migrateGuestData, DeleteAnimeProgressUseCase deleteAnimeProgress, SyncCatalogUseCase syncCatalog, ObserveSyncStateUseCase observeSyncState) {
        Intrinsics.checkNotNullParameter(getKeepWatching, "getKeepWatching");
        Intrinsics.checkNotNullParameter(getRecentEpisodes, "getRecentEpisodes");
        Intrinsics.checkNotNullParameter(getRecentAnimes, "getRecentAnimes");
        Intrinsics.checkNotNullParameter(getLatinos, "getLatinos");
        Intrinsics.checkNotNullParameter(getCastellanos, "getCastellanos");
        Intrinsics.checkNotNullParameter(observeRecommendationCandidates, "observeRecommendationCandidates");
        Intrinsics.checkNotNullParameter(getRecommendationAnimes, "getRecommendationAnimes");
        Intrinsics.checkNotNullParameter(observeFavorites, "observeFavorites");
        Intrinsics.checkNotNullParameter(observeWatching, "observeWatching");
        Intrinsics.checkNotNullParameter(observeViews, "observeViews");
        Intrinsics.checkNotNullParameter(observeSearchHistory, "observeSearchHistory");
        Intrinsics.checkNotNullParameter(getPopular, "getPopular");
        Intrinsics.checkNotNullParameter(getMostViewed, "getMostViewed");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(syncUserLists, "syncUserLists");
        Intrinsics.checkNotNullParameter(refreshUserLists, "refreshUserLists");
        Intrinsics.checkNotNullParameter(hasAnyLocalLists, "hasAnyLocalLists");
        Intrinsics.checkNotNullParameter(needsReverseSync, "needsReverseSync");
        Intrinsics.checkNotNullParameter(migrateGuestData, "migrateGuestData");
        Intrinsics.checkNotNullParameter(deleteAnimeProgress, "deleteAnimeProgress");
        Intrinsics.checkNotNullParameter(syncCatalog, "syncCatalog");
        Intrinsics.checkNotNullParameter(observeSyncState, "observeSyncState");
        this.getRecommendationAnimes = getRecommendationAnimes;
        this.getPopular = getPopular;
        this.getMostViewed = getMostViewed;
        this.sessionManager = sessionManager;
        this.syncUserLists = syncUserLists;
        this.refreshUserLists = refreshUserLists;
        this.hasAnyLocalLists = hasAnyLocalLists;
        this.needsReverseSync = needsReverseSync;
        this.migrateGuestData = migrateGuestData;
        this.deleteAnimeProgress = deleteAnimeProgress;
        this.syncCatalog = syncCatalog;
        this.log = Logger.Companion.withTag("HomeViewModel");
        this.syncState = FlowKt.stateIn(resilientFlow(() -> {
            return syncState$lambda$0(r2);
        }, SyncState.Idle.INSTANCE, "syncState"), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), SyncState.Idle.INSTANCE);
        this._populars = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._mostViewed = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._isRefreshing = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isRefreshing = this._isRefreshing;
        this._adFreeNoticeDismissed = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.adFreeNoticeDismissed = this._adFreeNoticeDismissed;
        this._refreshOutcome = StateFlowKt.MutableStateFlow((Object) null);
        this.refreshOutcome = this._refreshOutcome;
        Flow[] flows$iv = {resilientFlow(() -> {
            return homeState$lambda$0(r4);
        }, CollectionsKt.emptyList(), "keepWatching"), resilientFlow(() -> {
            return homeState$lambda$1(r4);
        }, CollectionsKt.emptyList(), "recentEpisodes"), resilientFlow(() -> {
            return homeState$lambda$2(r4);
        }, CollectionsKt.emptyList(), "recentAnimes"), resilientFlow(() -> {
            return homeState$lambda$3(r4);
        }, CollectionsKt.emptyList(), "latinos"), resilientFlow(() -> {
            return homeState$lambda$4(r4);
        }, CollectionsKt.emptyList(), "castellanos"), this._populars, this._mostViewed, resilientFlow(() -> {
            return homeState$lambda$5(r4);
        }, CollectionsKt.emptyList(), "recommendationCandidates"), resilientFlow(() -> {
            return homeState$lambda$6(r4);
        }, CollectionsKt.emptyList(), "favorites"), resilientFlow(() -> {
            return homeState$lambda$7(r4);
        }, CollectionsKt.emptyList(), "watching"), resilientFlow(() -> {
            return homeState$lambda$8(r4);
        }, CollectionsKt.emptyList(), "views"), resilientFlow(() -> {
            return homeState$lambda$9(r4);
        }, CollectionsKt.emptyList(), "searchHistory")};
        this.homeState = FlowKt.stateIn(new HomeViewModel$special$$inlined$combine$1(flows$iv, this), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), new HomeUiState(false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, null, 131071));
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
    }

    public final StateFlow<SyncState> getSyncState() {
        return this.syncState;
    }

    private static final Flow syncState$lambda$0(ObserveSyncStateUseCase $observeSyncState) {
        return $observeSyncState.invoke();
    }

    public final StateFlow<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    private StateFlow<Boolean> getAdFreeNoticeDismissed() {
        return this.adFreeNoticeDismissed;
    }

    private void dismissAdFreeNotice() {
        this._adFreeNoticeDismissed.setValue(Boolean.TRUE);
    }

    public final StateFlow<RefreshOutcome> getRefreshOutcome() {
        return this.refreshOutcome;
    }

    public final StateFlow<HomeUiState> getHomeState() {
        return this.homeState;
    }

    private static final Flow homeState$lambda$0(GetKeepWatchingUseCase $getKeepWatching) {
        return $getKeepWatching.invoke();
    }

    private static final Flow homeState$lambda$1(GetRecentEpisodesUseCase $getRecentEpisodes) {
        return $getRecentEpisodes.repository.getRecentEpisodes(20);
    }

    private static final Flow homeState$lambda$2(GetRecentAnimesUseCase $getRecentAnimes) {
        return $getRecentAnimes.invoke(20);
    }

    private static final Flow homeState$lambda$3(GetLatinoAnimesUseCase $getLatinos) {
        return $getLatinos.invoke(30);
    }

    private static final Flow homeState$lambda$4(GetCastellanoAnimesUseCase $getCastellanos) {
        return $getCastellanos.invoke(30);
    }

    private static final Flow homeState$lambda$5(ObserveRecommendationCandidatesUseCase $observeRecommendationCandidates) {
        return $observeRecommendationCandidates.invoke();
    }

    private static final Flow homeState$lambda$6(ObserveFavoritesUseCase $observeFavorites) {
        return $observeFavorites.invoke();
    }

    private static final Flow homeState$lambda$7(ObserveWatchingUseCase $observeWatching) {
        return $observeWatching.invoke();
    }

    private static final Flow homeState$lambda$8(ObserveViewsUseCase $observeViews) {
        return $observeViews.invoke();
    }

    private static final Flow homeState$lambda$9(ObserveSearchHistoryUseCase $observeSearchHistory) {
        return $observeSearchHistory.repository.observeSearchHistory(30);
    }

    private void refreshFromNotification() {
        if (!this.initialRefreshStarted || ((Boolean) this._isRefreshing.getValue()).booleanValue()) {
            return;
        }
        refresh();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {195, 196, 197}, nl = {196, 197, 198}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private MutableStateFlow L$0$5f790d9c;
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0096  */
        /* JADX WARN: Code duplicated, block: B:16:0x00c4  */
        public final Object invokeSuspend(Object $result) {
            MutableStateFlow mutableStateFlow;
            Object objFirst;
            MutableStateFlow mutableStateFlow2;
            Object objFirst2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mutableStateFlow2 = HomeViewModel.this._populars;
                    this.L$0$5f790d9c = mutableStateFlow2;
                    this.label = 1;
                    objFirst2 = FlowKt.first(HomeViewModel.this.getPopular.invoke(20), (Continuation) this);
                    if (objFirst2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableStateFlow2.setValue(objFirst2);
                    mutableStateFlow = HomeViewModel.this._mostViewed;
                    this.L$0$5f790d9c = mutableStateFlow;
                    this.label = 2;
                    objFirst = FlowKt.first(HomeViewModel.this.getMostViewed.invoke(30), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableStateFlow.setValue(objFirst);
                    this.L$0$5f790d9c = null;
                    this.label = 3;
                    if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    HomeViewModel.this.initialRefreshStarted = true;
                    HomeViewModel.this.refresh();
                    return Unit.INSTANCE;
                case 1:
                    mutableStateFlow2 = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFirst2 = $result;
                    mutableStateFlow2.setValue(objFirst2);
                    mutableStateFlow = HomeViewModel.this._mostViewed;
                    this.L$0$5f790d9c = mutableStateFlow;
                    this.label = 2;
                    objFirst = FlowKt.first(HomeViewModel.this.getMostViewed.invoke(30), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableStateFlow.setValue(objFirst);
                    this.L$0$5f790d9c = null;
                    this.label = 3;
                    if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    HomeViewModel.this.initialRefreshStarted = true;
                    HomeViewModel.this.refresh();
                    return Unit.INSTANCE;
                case 2:
                    mutableStateFlow = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    mutableStateFlow.setValue(objFirst);
                    this.L$0$5f790d9c = null;
                    this.label = 3;
                    if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    HomeViewModel.this.initialRefreshStarted = true;
                    HomeViewModel.this.refresh();
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    HomeViewModel.this.initialRefreshStarted = true;
                    HomeViewModel.this.refresh();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {209}, nl = {213}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$3", v = 2)
    @SourceDebugExtension({"SMAP\nHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$3\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,387:1\n49#2:388\n51#2:392\n45#3:389\n49#3:391\n105#4:390\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$3\n*L\n206#1:388\n206#1:392\n206#1:389\n206#1:391\n206#1:390\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass3(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow $this$unsafeTransform$iv$iv = HomeViewModel.this.sessionManager.getSessionState();
                    Flow flowDrop = FlowKt.drop(FlowKt.distinctUntilChanged(new HomeViewModel$3$invokeSuspend$$inlined$map$1($this$unsafeTransform$iv$iv)), 1);
                    final HomeViewModel homeViewModel = HomeViewModel.this;
                    this.label = 1;
                    if (flowDrop.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel.3.2
                        private Object emit$6d3773ff$7191fab0(boolean isLoggedIn) {
                            BaseLogger baseLogger = homeViewModel.log;
                            baseLogger.getTag();
                            BaseLogger this_$iv$iv = baseLogger;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str = "Auth state changed: isLoggedIn=" + isLoggedIn + " — auto-refresh";
                            }
                            homeViewModel.refresh();
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            boolean zBooleanValue = ((Boolean) value).booleanValue();
                            BaseLogger baseLogger = homeViewModel.log;
                            baseLogger.getTag();
                            BaseLogger baseLogger2 = baseLogger;
                            if (baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str = "Auth state changed: isLoggedIn=" + zBooleanValue + " — auto-refresh";
                            }
                            homeViewModel.refresh();
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$resilientFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$resilientFlow$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {227}, nl = {228}, i = {0}, s = {"L$0"}, n = {"$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$resilientFlow$1", v = 2)
    static final class C03951<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Function0<Flow<T>> $source;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03951(Function0<? extends Flow<? extends T>> function0, Continuation<? super C03951> continuation) {
            super(2, continuation);
            this.$source = function0;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c03951 = new C03951<>(this.$source, continuation);
            c03951.L$0 = value;
            return c03951;
        }

        private Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 1;
                    if (FlowKt.emitAll($this$flow, (Flow) this.$source.invoke(), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final <T> Flow<T> resilientFlow(Function0<? extends Flow<? extends T>> source, T fallback, String name) {
        return FlowKt.catch(FlowKt.flow(new C03951(source, null)), new C03962(fallback, name, null));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$resilientFlow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$resilientFlow$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "error", ""})
    @DebugMetadata(f = "HomeViewModel.kt", l = {230}, nl = {231}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$catch", "error"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$resilientFlow$2", v = 2)
    @SourceDebugExtension({"SMAP\nHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$resilientFlow$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,387:1\n164#2,2:388\n166#2:399\n31#3,9:390\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$resilientFlow$2\n*L\n229#1:388,2\n229#1:399\n229#1:390,9\n*E\n"})
    static final class C03962<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;
        private /* synthetic */ T $fallback;
        private /* synthetic */ String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03962(T t, String $name, Continuation<? super C03962> continuation) {
            super(3, continuation);
            this.$fallback = t;
            this.$name = $name;
        }

        private Object invoke(FlowCollector<? super T> flowCollector, Throwable p2, Continuation<? super Unit> continuation) {
            C03962 c03962 = HomeViewModel.this.new C03962(this.$fallback, this.$name, continuation);
            c03962.L$0 = flowCollector;
            c03962.L$1 = p2;
            return c03962.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$catch = (FlowCollector) this.L$0;
            Throwable error = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger = HomeViewModel.this.log;
                    String str = this.$name;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                        String str2 = "No se pudo observar " + str + "; usando estado vacío";
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$catch);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(error);
                    this.label = 1;
                    if ($this$catch.emit(this.$fallback, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            C03962 c03962 = HomeViewModel.this.new C03962(this.$fallback, this.$name, (Continuation) p3);
            c03962.L$0 = (FlowCollector) p1;
            c03962.L$1 = (Throwable) p2;
            return c03962.invokeSuspend(Unit.INSTANCE);
        }
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$deleteKeepWatching$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$deleteKeepWatching$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {241}, nl = {242}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$deleteKeepWatching$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int $animeId, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (HomeViewModel.this.deleteAnimeProgress.m699invokegIAlus(this.$animeId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void deleteKeepWatching(int animeId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(animeId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$refresh$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {265, 266, 271}, nl = {266, 267, 272}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"}, n = {"$this$launch", "accountRefresh", "$this$launch", "accountRefresh", "catalogResult", "$this$launch", "accountRefresh", "catalogResult", "accountOk"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$refresh$1", v = 2)
    @SourceDebugExtension({"SMAP\nHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$refresh$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,387:1\n102#2,2:388\n104#2:399\n71#2,2:400\n73#2:411\n71#2,2:412\n73#2:423\n71#2,2:424\n73#2:435\n102#2,2:436\n104#2:447\n31#3,9:390\n31#3,9:402\n31#3,9:414\n31#3,9:426\n31#3,9:438\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$refresh$1\n*L\n259#1:388,2\n259#1:399\n270#1:400,2\n270#1:411\n272#1:412,2\n272#1:423\n274#1:424,2\n274#1:435\n277#1:436,2\n277#1:447\n259#1:390,9\n270#1:402,9\n272#1:414,9\n274#1:426,9\n277#1:438,9\n*E\n"})
    static final class C03941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$1;
        private Object L$2;
        private int I$0;
        private int label;
        private /* synthetic */ Object L$0;

        C03941(Continuation<? super C03941> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c03941 = HomeViewModel.this.new C03941(continuation);
            c03941.L$0 = value;
            return c03941;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x010e  */
        /* JADX WARN: Code duplicated, block: B:23:0x0132 A[Catch: all -> 0x0298, TRY_LEAVE, TryCatch #0 {all -> 0x0298, blocks: (B:5:0x0051, B:7:0x0080, B:8:0x008e, B:15:0x00e2, B:21:0x0123, B:23:0x0132, B:30:0x01ab, B:32:0x020f, B:36:0x0255, B:31:0x01e2, B:14:0x00d7, B:20:0x011f, B:29:0x01a6), top: B:51:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0190  */
        /* JADX WARN: Code duplicated, block: B:31:0x01e2 A[Catch: all -> 0x0298, TryCatch #0 {all -> 0x0298, blocks: (B:5:0x0051, B:7:0x0080, B:8:0x008e, B:15:0x00e2, B:21:0x0123, B:23:0x0132, B:30:0x01ab, B:32:0x020f, B:36:0x0255, B:31:0x01e2, B:14:0x00d7, B:20:0x011f, B:29:0x01a6), top: B:51:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0250  */
        /* JADX WARN: Code duplicated, block: B:35:0x0254  */
        /* JADX WARN: Code duplicated, block: B:39:0x026e  */
        public final Object invokeSuspend(Object $result) {
            Object catalogResult;
            Object objSyncUserListsInternal;
            Job accountRefresh;
            Object objM695invokeIoAF18A;
            boolean accountOk;
            boolean z;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(true));
                        HomeViewModel.this._refreshOutcome.setValue((Object) null);
                        BaseLogger baseLogger = HomeViewModel.this.log;
                        HomeViewModel homeViewModel = HomeViewModel.this;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str = "refresh() START — isLoggedIn=" + homeViewModel.sessionManager.isLoggedIn();
                        }
                        accountRefresh = BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new HomeViewModel$refresh$1$accountRefresh$1(HomeViewModel.this, null), 3, (Object) null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = accountRefresh;
                        this.label = 1;
                        objM695invokeIoAF18A = HomeViewModel.this.syncCatalog.m695invokeIoAF18A((Continuation) this);
                        if (objM695invokeIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        catalogResult = objM695invokeIoAF18A;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(accountRefresh);
                        this.L$2 = catalogResult;
                        this.label = 2;
                        if (accountRefresh.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        accountOk = true;
                        if (HomeViewModel.this.sessionManager.isLoggedIn()) {
                            BaseLogger baseLogger2 = HomeViewModel.this.log;
                            baseLogger2.getTag();
                            BaseLogger this_$iv$iv2 = baseLogger2;
                            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(accountRefresh);
                            this.L$2 = catalogResult;
                            this.I$0 = 1;
                            this.label = 3;
                            objSyncUserListsInternal = HomeViewModel.this.syncUserListsInternal((Continuation) this);
                            if (objSyncUserListsInternal == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            accountOk = ((Boolean) objSyncUserListsInternal).booleanValue();
                            BaseLogger baseLogger3 = HomeViewModel.this.log;
                            baseLogger3.getTag();
                            BaseLogger this_$iv$iv3 = baseLogger3;
                            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        } else {
                            BaseLogger baseLogger4 = HomeViewModel.this.log;
                            baseLogger4.getTag();
                            BaseLogger this_$iv$iv4 = baseLogger4;
                            this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        }
                        BaseLogger baseLogger5 = HomeViewModel.this.log;
                        baseLogger5.getTag();
                        BaseLogger this_$iv$iv5 = baseLogger5;
                        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Info);
                        MutableStateFlow mutableStateFlow = HomeViewModel.this._refreshOutcome;
                        boolean z2 = Result.isSuccess-impl(catalogResult);
                        if (accountOk) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mutableStateFlow.setValue(new RefreshOutcome(z2, z, 0L, 4));
                        if (HomeViewModel.this._refreshOutcome.getValue() == null) {
                            HomeViewModel.this._refreshOutcome.setValue(new RefreshOutcome(false, false, 0L, 4));
                        }
                        HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    case 1:
                        accountRefresh = (Job) this.L$1;
                        ResultKt.throwOnFailure($result);
                        objM695invokeIoAF18A = ((Result) $result).unbox-impl();
                        catalogResult = objM695invokeIoAF18A;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(accountRefresh);
                        this.L$2 = catalogResult;
                        this.label = 2;
                        if (accountRefresh.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        accountOk = true;
                        if (HomeViewModel.this.sessionManager.isLoggedIn()) {
                            BaseLogger baseLogger6 = HomeViewModel.this.log;
                            baseLogger6.getTag();
                            BaseLogger this_$iv$iv6 = baseLogger6;
                            this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(accountRefresh);
                            this.L$2 = catalogResult;
                            this.I$0 = 1;
                            this.label = 3;
                            objSyncUserListsInternal = HomeViewModel.this.syncUserListsInternal((Continuation) this);
                            if (objSyncUserListsInternal == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            accountOk = ((Boolean) objSyncUserListsInternal).booleanValue();
                            BaseLogger baseLogger7 = HomeViewModel.this.log;
                            baseLogger7.getTag();
                            BaseLogger this_$iv$iv7 = baseLogger7;
                            this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        } else {
                            BaseLogger baseLogger8 = HomeViewModel.this.log;
                            baseLogger8.getTag();
                            BaseLogger this_$iv$iv8 = baseLogger8;
                            this_$iv$iv8.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        }
                        BaseLogger baseLogger9 = HomeViewModel.this.log;
                        baseLogger9.getTag();
                        BaseLogger this_$iv$iv9 = baseLogger9;
                        this_$iv$iv9.getConfig().getMinSeverity().compareTo(Severity.Info);
                        MutableStateFlow mutableStateFlow2 = HomeViewModel.this._refreshOutcome;
                        boolean z3 = Result.isSuccess-impl(catalogResult);
                        if (accountOk) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mutableStateFlow2.setValue(new RefreshOutcome(z3, z, 0L, 4));
                        if (HomeViewModel.this._refreshOutcome.getValue() == null) {
                            HomeViewModel.this._refreshOutcome.setValue(new RefreshOutcome(false, false, 0L, 4));
                        }
                        HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    case 2:
                        catalogResult = this.L$2;
                        accountRefresh = (Job) this.L$1;
                        ResultKt.throwOnFailure($result);
                        accountOk = true;
                        if (HomeViewModel.this.sessionManager.isLoggedIn()) {
                            BaseLogger baseLogger10 = HomeViewModel.this.log;
                            baseLogger10.getTag();
                            BaseLogger this_$iv$iv10 = baseLogger10;
                            this_$iv$iv10.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(accountRefresh);
                            this.L$2 = catalogResult;
                            this.I$0 = 1;
                            this.label = 3;
                            objSyncUserListsInternal = HomeViewModel.this.syncUserListsInternal((Continuation) this);
                            if (objSyncUserListsInternal == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            accountOk = ((Boolean) objSyncUserListsInternal).booleanValue();
                            BaseLogger baseLogger11 = HomeViewModel.this.log;
                            baseLogger11.getTag();
                            BaseLogger this_$iv$iv11 = baseLogger11;
                            this_$iv$iv11.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        } else {
                            BaseLogger baseLogger12 = HomeViewModel.this.log;
                            baseLogger12.getTag();
                            BaseLogger this_$iv$iv12 = baseLogger12;
                            this_$iv$iv12.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        }
                        BaseLogger baseLogger13 = HomeViewModel.this.log;
                        baseLogger13.getTag();
                        BaseLogger this_$iv$iv13 = baseLogger13;
                        this_$iv$iv13.getConfig().getMinSeverity().compareTo(Severity.Info);
                        MutableStateFlow mutableStateFlow3 = HomeViewModel.this._refreshOutcome;
                        boolean z4 = Result.isSuccess-impl(catalogResult);
                        if (accountOk) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mutableStateFlow3.setValue(new RefreshOutcome(z4, z, 0L, 4));
                        if (HomeViewModel.this._refreshOutcome.getValue() == null) {
                            HomeViewModel.this._refreshOutcome.setValue(new RefreshOutcome(false, false, 0L, 4));
                        }
                        HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    case 3:
                        int i = this.I$0;
                        catalogResult = this.L$2;
                        ResultKt.throwOnFailure($result);
                        objSyncUserListsInternal = $result;
                        accountOk = ((Boolean) objSyncUserListsInternal).booleanValue();
                        BaseLogger baseLogger14 = HomeViewModel.this.log;
                        baseLogger14.getTag();
                        BaseLogger this_$iv$iv14 = baseLogger14;
                        this_$iv$iv14.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        BaseLogger baseLogger15 = HomeViewModel.this.log;
                        baseLogger15.getTag();
                        BaseLogger this_$iv$iv15 = baseLogger15;
                        this_$iv$iv15.getConfig().getMinSeverity().compareTo(Severity.Info);
                        MutableStateFlow mutableStateFlow4 = HomeViewModel.this._refreshOutcome;
                        boolean z5 = Result.isSuccess-impl(catalogResult);
                        if (accountOk) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mutableStateFlow4.setValue(new RefreshOutcome(z5, z, 0L, 4));
                        if (HomeViewModel.this._refreshOutcome.getValue() == null) {
                            HomeViewModel.this._refreshOutcome.setValue(new RefreshOutcome(false, false, 0L, 4));
                        }
                        HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                if (HomeViewModel.this._refreshOutcome.getValue() == null) {
                    HomeViewModel.this._refreshOutcome.setValue(new RefreshOutcome(false, false, 0L, 4));
                }
                HomeViewModel.this._isRefreshing.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void refresh() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03941(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x046e  */
    /* JADX WARN: Code duplicated, block: B:103:0x049d  */
    /* JADX WARN: Code duplicated, block: B:107:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:109:0x0503  */
    /* JADX WARN: Code duplicated, block: B:114:0x0532  */
    /* JADX WARN: Code duplicated, block: B:116:0x053e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0543  */
    /* JADX WARN: Code duplicated, block: B:120:0x0574  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ba A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:11:0x0082, B:18:0x00af, B:20:0x00ba, B:22:0x00e2, B:17:0x00a8), top: B:127:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e2 A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:11:0x0082, B:18:0x00af, B:20:0x00ba, B:22:0x00e2, B:17:0x00a8), top: B:127:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x014a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0184  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x023c  */
    /* JADX WARN: Code duplicated, block: B:62:0x026a  */
    /* JADX WARN: Code duplicated, block: B:65:0x029f  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0347  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:83:0x0376  */
    /* JADX WARN: Code duplicated, block: B:85:0x0382  */
    /* JADX WARN: Code duplicated, block: B:87:0x0387  */
    /* JADX WARN: Code duplicated, block: B:89:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0420  */
    /* JADX WARN: Code duplicated, block: B:97:0x045e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0469  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v280, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final Object syncUserListsInternal(Continuation<? super Boolean> continuation) {
        C03971 c03971;
        Object objM718invokeIoAF18A;
        Throwable error;
        BaseLogger this_$iv$iv;
        Object objM718invokeIoAF18A2;
        Throwable fallbackError;
        BaseLogger this_$iv$iv2;
        boolean hasLocal;
        boolean needs;
        Object objM721invokeIoAF18A;
        Object obj;
        Throwable error2;
        BaseLogger this_$iv$iv3;
        Object objM718invokeIoAF18A3;
        Object obj2;
        Throwable error3;
        BaseLogger this_$iv$iv4;
        Object objInvoke$72b156b5;
        BaseLogger this_$iv$iv5;
        boolean z;
        boolean z2;
        Object objInvoke$72b156b6;
        Object objInvoke$72b156b7;
        int migrated;
        BaseLogger this_$iv$iv6;
        if (continuation instanceof C03971) {
            C03971 c03972 = (C03971) continuation;
            c03971 = c03972;
            if ((c03972.label & Integer.MIN_VALUE) != 0) {
                c03971.label -= Integer.MIN_VALUE;
            } else {
                c03971 = new C03971(continuation);
            }
        } else {
            c03971 = new C03971(continuation);
        }
        Object $result = c03971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = c03971.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super Boolean> booleanRef = new Ref.BooleanRef<>();
                    continuation = booleanRef;
                    ((Ref.BooleanRef) booleanRef).element = true;
                    MigrateGuestDataUseCase migrateGuestDataUseCase = this.migrateGuestData;
                    C03971 c03973 = c03971;
                    c03973.L$0$5f790d9c = continuation;
                    c03971.label = 1;
                    objInvoke$72b156b7 = migrateGuestDataUseCase.invoke$72b156b5(c03973);
                    if (objInvoke$72b156b7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    migrated = ((Number) objInvoke$72b156b7).intValue();
                    if (migrated > 0) {
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        this_$iv$iv6 = baseLogger;
                        if (this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            r0 = "✅ Migración invitado completada: " + migrated + " items";
                        }
                        break;
                    }
                    NeedsReverseSyncUseCase needsReverseSyncUseCase = this.needsReverseSync;
                    C03971 c03974 = c03971;
                    c03974.L$0$5f790d9c = continuation;
                    c03971.label = 2;
                    objInvoke$72b156b6 = needsReverseSyncUseCase.invoke$72b156b5(c03974);
                    if (objInvoke$72b156b6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    needs = ((Boolean) objInvoke$72b156b6).booleanValue();
                    HasAnyLocalListsUseCase hasAnyLocalListsUseCase = this.hasAnyLocalLists;
                    C03971 c03975 = c03971;
                    c03975.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.label = 3;
                    objInvoke$72b156b5 = hasAnyLocalListsUseCase.invoke$72b156b5(c03975);
                    if (objInvoke$72b156b5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hasLocal = ((Boolean) objInvoke$72b156b5).booleanValue();
                    BaseLogger baseLogger2 = this.log;
                    baseLogger2.getTag();
                    this_$iv$iv5 = baseLogger2;
                    if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        if (needs) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (hasLocal) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String str = "syncUserListsInternal() — needsReverseSync=" + z + ", hasAnyLocalLists=" + z2;
                    }
                    if (needs) {
                        BaseLogger baseLogger3 = this.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv7 = baseLogger3;
                        this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase = this.refreshUserLists;
                        C03971 c03976 = c03971;
                        c03976.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 4;
                        objM718invokeIoAF18A3 = refreshUserListsUseCase.m718invokeIoAF18A(c03976);
                        if (objM718invokeIoAF18A3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objM718invokeIoAF18A3;
                        if (Result.isSuccess-impl(objM718invokeIoAF18A3)) {
                            BaseLogger baseLogger4 = this.log;
                            baseLogger4.getTag();
                            BaseLogger this_$iv$iv8 = baseLogger4;
                            this_$iv$iv8.getConfig().getMinSeverity().compareTo(Severity.Info);
                        }
                        error3 = Result.exceptionOrNull-impl(obj2);
                        if (error3 != null) {
                            if (error3 instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger5 = this.log;
                            baseLogger5.getTag();
                            this_$iv$iv4 = baseLogger5;
                            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str2 = "refreshUserLists FAILED: " + error3.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    if (hasLocal) {
                        BaseLogger baseLogger6 = this.log;
                        baseLogger6.getTag();
                        BaseLogger this_$iv$iv9 = baseLogger6;
                        this_$iv$iv9.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase2 = this.refreshUserLists;
                        C03971 c03977 = c03971;
                        c03977.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 7;
                        objM718invokeIoAF18A = refreshUserListsUseCase2.m718invokeIoAF18A(c03977);
                        if (objM718invokeIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        error = Result.exceptionOrNull-impl(objM718invokeIoAF18A);
                        if (error != null) {
                            if (error instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger7 = this.log;
                            baseLogger7.getTag();
                            this_$iv$iv = baseLogger7;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str3 = "Error refresh completo listas: " + error.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    BaseLogger baseLogger8 = this.log;
                    baseLogger8.getTag();
                    BaseLogger this_$iv$iv10 = baseLogger8;
                    this_$iv$iv10.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    SyncUserListsUseCase syncUserListsUseCase = this.syncUserLists;
                    C03971 c03978 = c03971;
                    c03978.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.Z$1 = hasLocal;
                    c03971.label = 5;
                    objM721invokeIoAF18A = syncUserListsUseCase.m721invokeIoAF18A(c03978);
                    if (objM721invokeIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM721invokeIoAF18A;
                    error2 = Result.exceptionOrNull-impl(objM721invokeIoAF18A);
                    if (error2 != null) {
                        if (error2 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        BaseLogger baseLogger9 = this.log;
                        baseLogger9.getTag();
                        this_$iv$iv3 = baseLogger9;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str4 = "Error sync delta listas: " + error2.getMessage();
                        }
                        BaseLogger baseLogger10 = this.log;
                        baseLogger10.getTag();
                        BaseLogger this_$iv$iv11 = baseLogger10;
                        this_$iv$iv11.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase3 = this.refreshUserLists;
                        C03971 c03979 = c03971;
                        c03979.L$0$5f790d9c = continuation;
                        c03971.L$1 = obj;
                        c03971.L$2 = SpillingKt.nullOutSpilledVariable(error2);
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 6;
                        objM718invokeIoAF18A2 = refreshUserListsUseCase3.m718invokeIoAF18A(c03979);
                        if (objM718invokeIoAF18A2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                        if (fallbackError != null) {
                            if (fallbackError instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger11 = this.log;
                            baseLogger11.getTag();
                            this_$iv$iv2 = baseLogger11;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str5 = "Error refresh completo listas: " + fallbackError.getMessage();
                            }
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 1:
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objInvoke$72b156b7 = $result;
                    migrated = ((Number) objInvoke$72b156b7).intValue();
                    if (migrated > 0) {
                        BaseLogger baseLogger12 = this.log;
                        baseLogger12.getTag();
                        this_$iv$iv6 = baseLogger12;
                        if (this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            r0 = "✅ Migración invitado completada: " + migrated + " items";
                        }
                        break;
                    }
                    NeedsReverseSyncUseCase needsReverseSyncUseCase2 = this.needsReverseSync;
                    C03971 c039710 = c03971;
                    c039710.L$0$5f790d9c = continuation;
                    c03971.label = 2;
                    objInvoke$72b156b6 = needsReverseSyncUseCase2.invoke$72b156b5(c039710);
                    if (objInvoke$72b156b6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    needs = ((Boolean) objInvoke$72b156b6).booleanValue();
                    HasAnyLocalListsUseCase hasAnyLocalListsUseCase2 = this.hasAnyLocalLists;
                    C03971 c039711 = c03971;
                    c039711.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.label = 3;
                    objInvoke$72b156b5 = hasAnyLocalListsUseCase2.invoke$72b156b5(c039711);
                    if (objInvoke$72b156b5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hasLocal = ((Boolean) objInvoke$72b156b5).booleanValue();
                    BaseLogger baseLogger13 = this.log;
                    baseLogger13.getTag();
                    this_$iv$iv5 = baseLogger13;
                    if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        if (needs) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (hasLocal) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String str6 = "syncUserListsInternal() — needsReverseSync=" + z + ", hasAnyLocalLists=" + z2;
                    }
                    if (needs) {
                        BaseLogger baseLogger14 = this.log;
                        baseLogger14.getTag();
                        BaseLogger this_$iv$iv12 = baseLogger14;
                        this_$iv$iv12.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase4 = this.refreshUserLists;
                        C03971 c039712 = c03971;
                        c039712.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 4;
                        objM718invokeIoAF18A3 = refreshUserListsUseCase4.m718invokeIoAF18A(c039712);
                        if (objM718invokeIoAF18A3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objM718invokeIoAF18A3;
                        if (Result.isSuccess-impl(objM718invokeIoAF18A3)) {
                            BaseLogger baseLogger15 = this.log;
                            baseLogger15.getTag();
                            BaseLogger this_$iv$iv13 = baseLogger15;
                            this_$iv$iv13.getConfig().getMinSeverity().compareTo(Severity.Info);
                        }
                        error3 = Result.exceptionOrNull-impl(obj2);
                        if (error3 != null) {
                            if (error3 instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger16 = this.log;
                            baseLogger16.getTag();
                            this_$iv$iv4 = baseLogger16;
                            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str7 = "refreshUserLists FAILED: " + error3.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    if (hasLocal) {
                        BaseLogger baseLogger17 = this.log;
                        baseLogger17.getTag();
                        BaseLogger this_$iv$iv14 = baseLogger17;
                        this_$iv$iv14.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase5 = this.refreshUserLists;
                        C03971 c039713 = c03971;
                        c039713.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 7;
                        objM718invokeIoAF18A = refreshUserListsUseCase5.m718invokeIoAF18A(c039713);
                        if (objM718invokeIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        error = Result.exceptionOrNull-impl(objM718invokeIoAF18A);
                        if (error != null) {
                            if (error instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger18 = this.log;
                            baseLogger18.getTag();
                            this_$iv$iv = baseLogger18;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str8 = "Error refresh completo listas: " + error.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    BaseLogger baseLogger19 = this.log;
                    baseLogger19.getTag();
                    BaseLogger this_$iv$iv15 = baseLogger19;
                    this_$iv$iv15.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    SyncUserListsUseCase syncUserListsUseCase2 = this.syncUserLists;
                    C03971 c039714 = c03971;
                    c039714.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.Z$1 = hasLocal;
                    c03971.label = 5;
                    objM721invokeIoAF18A = syncUserListsUseCase2.m721invokeIoAF18A(c039714);
                    if (objM721invokeIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM721invokeIoAF18A;
                    error2 = Result.exceptionOrNull-impl(objM721invokeIoAF18A);
                    if (error2 != null) {
                        if (error2 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        BaseLogger baseLogger20 = this.log;
                        baseLogger20.getTag();
                        this_$iv$iv3 = baseLogger20;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str9 = "Error sync delta listas: " + error2.getMessage();
                        }
                        BaseLogger baseLogger110 = this.log;
                        baseLogger110.getTag();
                        BaseLogger this_$iv$iv16 = baseLogger110;
                        this_$iv$iv16.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase6 = this.refreshUserLists;
                        C03971 c039715 = c03971;
                        c039715.L$0$5f790d9c = continuation;
                        c03971.L$1 = obj;
                        c03971.L$2 = SpillingKt.nullOutSpilledVariable(error2);
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 6;
                        objM718invokeIoAF18A2 = refreshUserListsUseCase6.m718invokeIoAF18A(c039715);
                        if (objM718invokeIoAF18A2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                        if (fallbackError != null) {
                            if (fallbackError instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger111 = this.log;
                            baseLogger111.getTag();
                            this_$iv$iv2 = baseLogger111;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str10 = "Error refresh completo listas: " + fallbackError.getMessage();
                            }
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 2:
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objInvoke$72b156b6 = $result;
                    needs = ((Boolean) objInvoke$72b156b6).booleanValue();
                    HasAnyLocalListsUseCase hasAnyLocalListsUseCase3 = this.hasAnyLocalLists;
                    C03971 c039716 = c03971;
                    c039716.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.label = 3;
                    objInvoke$72b156b5 = hasAnyLocalListsUseCase3.invoke$72b156b5(c039716);
                    if (objInvoke$72b156b5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hasLocal = ((Boolean) objInvoke$72b156b5).booleanValue();
                    BaseLogger baseLogger112 = this.log;
                    baseLogger112.getTag();
                    this_$iv$iv5 = baseLogger112;
                    if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        if (needs) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (hasLocal) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String str11 = "syncUserListsInternal() — needsReverseSync=" + z + ", hasAnyLocalLists=" + z2;
                    }
                    if (needs) {
                        BaseLogger baseLogger113 = this.log;
                        baseLogger113.getTag();
                        BaseLogger this_$iv$iv17 = baseLogger113;
                        this_$iv$iv17.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase7 = this.refreshUserLists;
                        C03971 c039717 = c03971;
                        c039717.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 4;
                        objM718invokeIoAF18A3 = refreshUserListsUseCase7.m718invokeIoAF18A(c039717);
                        if (objM718invokeIoAF18A3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objM718invokeIoAF18A3;
                        if (Result.isSuccess-impl(objM718invokeIoAF18A3)) {
                            BaseLogger baseLogger114 = this.log;
                            baseLogger114.getTag();
                            BaseLogger this_$iv$iv18 = baseLogger114;
                            this_$iv$iv18.getConfig().getMinSeverity().compareTo(Severity.Info);
                        }
                        error3 = Result.exceptionOrNull-impl(obj2);
                        if (error3 != null) {
                            if (error3 instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger115 = this.log;
                            baseLogger115.getTag();
                            this_$iv$iv4 = baseLogger115;
                            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str12 = "refreshUserLists FAILED: " + error3.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    if (hasLocal) {
                        BaseLogger baseLogger116 = this.log;
                        baseLogger116.getTag();
                        BaseLogger this_$iv$iv19 = baseLogger116;
                        this_$iv$iv19.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase8 = this.refreshUserLists;
                        C03971 c039718 = c03971;
                        c039718.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 7;
                        objM718invokeIoAF18A = refreshUserListsUseCase8.m718invokeIoAF18A(c039718);
                        if (objM718invokeIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        error = Result.exceptionOrNull-impl(objM718invokeIoAF18A);
                        if (error != null) {
                            if (error instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger117 = this.log;
                            baseLogger117.getTag();
                            this_$iv$iv = baseLogger117;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str13 = "Error refresh completo listas: " + error.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    BaseLogger baseLogger118 = this.log;
                    baseLogger118.getTag();
                    BaseLogger this_$iv$iv110 = baseLogger118;
                    this_$iv$iv110.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    SyncUserListsUseCase syncUserListsUseCase3 = this.syncUserLists;
                    C03971 c039719 = c03971;
                    c039719.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.Z$1 = hasLocal;
                    c03971.label = 5;
                    objM721invokeIoAF18A = syncUserListsUseCase3.m721invokeIoAF18A(c039719);
                    if (objM721invokeIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM721invokeIoAF18A;
                    error2 = Result.exceptionOrNull-impl(objM721invokeIoAF18A);
                    if (error2 != null) {
                        if (error2 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        BaseLogger baseLogger21 = this.log;
                        baseLogger21.getTag();
                        this_$iv$iv3 = baseLogger21;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str14 = "Error sync delta listas: " + error2.getMessage();
                        }
                        BaseLogger baseLogger119 = this.log;
                        baseLogger119.getTag();
                        BaseLogger this_$iv$iv111 = baseLogger119;
                        this_$iv$iv111.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase9 = this.refreshUserLists;
                        C03971 c0397110 = c03971;
                        c0397110.L$0$5f790d9c = continuation;
                        c03971.L$1 = obj;
                        c03971.L$2 = SpillingKt.nullOutSpilledVariable(error2);
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 6;
                        objM718invokeIoAF18A2 = refreshUserListsUseCase9.m718invokeIoAF18A(c0397110);
                        if (objM718invokeIoAF18A2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                        if (fallbackError != null) {
                            if (fallbackError instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger1110 = this.log;
                            baseLogger1110.getTag();
                            this_$iv$iv2 = baseLogger1110;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str15 = "Error refresh completo listas: " + fallbackError.getMessage();
                            }
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 3:
                    needs = c03971.Z$0;
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objInvoke$72b156b5 = $result;
                    hasLocal = ((Boolean) objInvoke$72b156b5).booleanValue();
                    BaseLogger baseLogger1111 = this.log;
                    baseLogger1111.getTag();
                    this_$iv$iv5 = baseLogger1111;
                    if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        if (needs) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (hasLocal) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String str16 = "syncUserListsInternal() — needsReverseSync=" + z + ", hasAnyLocalLists=" + z2;
                    }
                    if (needs) {
                        BaseLogger baseLogger1112 = this.log;
                        baseLogger1112.getTag();
                        BaseLogger this_$iv$iv112 = baseLogger1112;
                        this_$iv$iv112.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase10 = this.refreshUserLists;
                        C03971 c0397111 = c03971;
                        c0397111.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 4;
                        objM718invokeIoAF18A3 = refreshUserListsUseCase10.m718invokeIoAF18A(c0397111);
                        if (objM718invokeIoAF18A3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objM718invokeIoAF18A3;
                        if (Result.isSuccess-impl(objM718invokeIoAF18A3)) {
                            BaseLogger baseLogger1113 = this.log;
                            baseLogger1113.getTag();
                            BaseLogger this_$iv$iv113 = baseLogger1113;
                            this_$iv$iv113.getConfig().getMinSeverity().compareTo(Severity.Info);
                        }
                        error3 = Result.exceptionOrNull-impl(obj2);
                        if (error3 != null) {
                            if (error3 instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger1114 = this.log;
                            baseLogger1114.getTag();
                            this_$iv$iv4 = baseLogger1114;
                            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str17 = "refreshUserLists FAILED: " + error3.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    if (hasLocal) {
                        BaseLogger baseLogger1115 = this.log;
                        baseLogger1115.getTag();
                        BaseLogger this_$iv$iv114 = baseLogger1115;
                        this_$iv$iv114.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase11 = this.refreshUserLists;
                        C03971 c0397112 = c03971;
                        c0397112.L$0$5f790d9c = continuation;
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 7;
                        objM718invokeIoAF18A = refreshUserListsUseCase11.m718invokeIoAF18A(c0397112);
                        if (objM718invokeIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        error = Result.exceptionOrNull-impl(objM718invokeIoAF18A);
                        if (error != null) {
                            if (error instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger1116 = this.log;
                            baseLogger1116.getTag();
                            this_$iv$iv = baseLogger1116;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str18 = "Error refresh completo listas: " + error.getMessage();
                            }
                        }
                        return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                    }
                    BaseLogger baseLogger1117 = this.log;
                    baseLogger1117.getTag();
                    BaseLogger this_$iv$iv115 = baseLogger1117;
                    this_$iv$iv115.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    SyncUserListsUseCase syncUserListsUseCase4 = this.syncUserLists;
                    C03971 c0397113 = c03971;
                    c0397113.L$0$5f790d9c = continuation;
                    c03971.Z$0 = needs;
                    c03971.Z$1 = hasLocal;
                    c03971.label = 5;
                    objM721invokeIoAF18A = syncUserListsUseCase4.m721invokeIoAF18A(c0397113);
                    if (objM721invokeIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM721invokeIoAF18A;
                    error2 = Result.exceptionOrNull-impl(objM721invokeIoAF18A);
                    if (error2 != null) {
                        if (error2 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        BaseLogger baseLogger22 = this.log;
                        baseLogger22.getTag();
                        this_$iv$iv3 = baseLogger22;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str19 = "Error sync delta listas: " + error2.getMessage();
                        }
                        BaseLogger baseLogger1118 = this.log;
                        baseLogger1118.getTag();
                        BaseLogger this_$iv$iv116 = baseLogger1118;
                        this_$iv$iv116.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase12 = this.refreshUserLists;
                        C03971 c0397114 = c03971;
                        c0397114.L$0$5f790d9c = continuation;
                        c03971.L$1 = obj;
                        c03971.L$2 = SpillingKt.nullOutSpilledVariable(error2);
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 6;
                        objM718invokeIoAF18A2 = refreshUserListsUseCase12.m718invokeIoAF18A(c0397114);
                        if (objM718invokeIoAF18A2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                        if (fallbackError != null) {
                            if (fallbackError instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger1119 = this.log;
                            baseLogger1119.getTag();
                            this_$iv$iv2 = baseLogger1119;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str110 = "Error refresh completo listas: " + fallbackError.getMessage();
                            }
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 4:
                    boolean z3 = c03971.Z$1;
                    boolean z4 = c03971.Z$0;
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objM718invokeIoAF18A3 = ((Result) $result).unbox-impl();
                    obj2 = objM718invokeIoAF18A3;
                    if (Result.isSuccess-impl(objM718invokeIoAF18A3)) {
                        BaseLogger baseLogger11110 = this.log;
                        baseLogger11110.getTag();
                        BaseLogger this_$iv$iv117 = baseLogger11110;
                        this_$iv$iv117.getConfig().getMinSeverity().compareTo(Severity.Info);
                    }
                    error3 = Result.exceptionOrNull-impl(obj2);
                    if (error3 != null) {
                        if (error3 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        ((Ref.BooleanRef) continuation).element = false;
                        BaseLogger baseLogger11111 = this.log;
                        baseLogger11111.getTag();
                        this_$iv$iv4 = baseLogger11111;
                        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str111 = "refreshUserLists FAILED: " + error3.getMessage();
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 5:
                    hasLocal = c03971.Z$1;
                    needs = c03971.Z$0;
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objM721invokeIoAF18A = ((Result) $result).unbox-impl();
                    obj = objM721invokeIoAF18A;
                    error2 = Result.exceptionOrNull-impl(objM721invokeIoAF18A);
                    if (error2 != null) {
                        if (error2 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        BaseLogger baseLogger23 = this.log;
                        baseLogger23.getTag();
                        this_$iv$iv3 = baseLogger23;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str112 = "Error sync delta listas: " + error2.getMessage();
                        }
                        BaseLogger baseLogger11112 = this.log;
                        baseLogger11112.getTag();
                        BaseLogger this_$iv$iv118 = baseLogger11112;
                        this_$iv$iv118.getConfig().getMinSeverity().compareTo(Severity.Info);
                        RefreshUserListsUseCase refreshUserListsUseCase13 = this.refreshUserLists;
                        C03971 c0397115 = c03971;
                        c0397115.L$0$5f790d9c = continuation;
                        c03971.L$1 = obj;
                        c03971.L$2 = SpillingKt.nullOutSpilledVariable(error2);
                        c03971.Z$0 = needs;
                        c03971.Z$1 = hasLocal;
                        c03971.label = 6;
                        objM718invokeIoAF18A2 = refreshUserListsUseCase13.m718invokeIoAF18A(c0397115);
                        if (objM718invokeIoAF18A2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                        if (fallbackError != null) {
                            if (fallbackError instanceof InvalidTokenException) {
                                return Boxing.boxBoolean(false);
                            }
                            ((Ref.BooleanRef) continuation).element = false;
                            BaseLogger baseLogger11113 = this.log;
                            baseLogger11113.getTag();
                            this_$iv$iv2 = baseLogger11113;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                String str113 = "Error refresh completo listas: " + fallbackError.getMessage();
                            }
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 6:
                    boolean z5 = c03971.Z$1;
                    boolean z6 = c03971.Z$0;
                    Object obj3 = c03971.L$1;
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objM718invokeIoAF18A2 = ((Result) $result).unbox-impl();
                    fallbackError = Result.exceptionOrNull-impl(objM718invokeIoAF18A2);
                    if (fallbackError != null) {
                        if (fallbackError instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        ((Ref.BooleanRef) continuation).element = false;
                        BaseLogger baseLogger11114 = this.log;
                        baseLogger11114.getTag();
                        this_$iv$iv2 = baseLogger11114;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str114 = "Error refresh completo listas: " + fallbackError.getMessage();
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                case 7:
                    boolean z7 = c03971.Z$1;
                    boolean z8 = c03971.Z$0;
                    continuation = c03971.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objM718invokeIoAF18A = ((Result) $result).unbox-impl();
                    error = Result.exceptionOrNull-impl(objM718invokeIoAF18A);
                    if (error != null) {
                        if (error instanceof InvalidTokenException) {
                            return Boxing.boxBoolean(false);
                        }
                        ((Ref.BooleanRef) continuation).element = false;
                        BaseLogger baseLogger11115 = this.log;
                        baseLogger11115.getTag();
                        this_$iv$iv = baseLogger11115;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str115 = "Error refresh completo listas: " + error.getMessage();
                        }
                    }
                    return Boxing.boxBoolean(((Ref.BooleanRef) continuation).element);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            if (r0 instanceof InvalidTokenException) {
                return Boxing.boxBoolean(false);
            }
            ((Ref.BooleanRef) continuation).element = false;
            BaseLogger baseLogger24 = this.log;
            baseLogger24.getTag();
            BaseLogger this_$iv$iv20 = baseLogger24;
            if (this_$iv$iv20.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str20 = "⚠️ Error en migración invitado: " + e.getMessage();
            }
        }
    }
}
