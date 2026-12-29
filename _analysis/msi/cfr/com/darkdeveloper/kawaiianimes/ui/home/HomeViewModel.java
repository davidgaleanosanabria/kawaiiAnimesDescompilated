/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.flow.internal.CombineKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.User;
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
import com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendations;
import com.darkdeveloper.kawaiianimes.ui.home.HomeUiState;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$3$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00f6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u00b7\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u00a2\u0006\u0004\b.\u0010/J\u0006\u0010B\u001a\u00020CJ\u0006\u0010N\u001a\u00020CJ=\u0010O\u001a\b\u0012\u0004\u0012\u0002HQ0P\"\u0004\b\u0000\u0010Q2\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002HQ0P0S2\u0006\u0010T\u001a\u0002HQ2\u0006\u0010U\u001a\u00020VH\u0002\u00a2\u0006\u0002\u0010WJ\b\u0010X\u001a\u00020CH\u0014J\u000e\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020[J\u0006\u0010\\\u001a\u00020CJ\u000e\u0010]\u001a\u00020=H\u0082@\u00a2\u0006\u0002\u0010^R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020403\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0908X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0908X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020=08X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020=03\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00106R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020=08X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020=03\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0016\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E08X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E03\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u00106R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020I03\u00a2\u0006\u000e\n\u0000\u0012\u0004\bJ\u0010K\u001a\u0004\bL\u00106R\u000e\u0010M\u001a\u00020=X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b`\u0012\b\ba\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006_"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "getKeepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/GetKeepWatchingUseCase;", "getRecentEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetRecentEpisodesUseCase;", "getRecentAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;", "getLatinos", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;", "getCastellanos", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/ObserveRecommendationCandidatesUseCase;", "getRecommendationAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;", "observeFavorites", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveFavoritesUseCase;", "observeWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveWatchingUseCase;", "observeViews", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewsUseCase;", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "getMostViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "syncUserLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase;", "refreshUserLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RefreshUserListsUseCase;", "hasAnyLocalLists", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/HasAnyLocalListsUseCase;", "needsReverseSync", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/NeedsReverseSyncUseCase;", "migrateGuestData", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MigrateGuestDataUseCase;", "deleteAnimeProgress", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteAnimeProgressUseCase;", "syncCatalog", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/SyncCatalogUseCase;", "observeSyncState", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/ObserveSyncStateUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/GetKeepWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetRecentEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/ObserveRecommendationCandidatesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveFavoritesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RefreshUserListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/HasAnyLocalListsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/NeedsReverseSyncUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MigrateGuestDataUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteAnimeProgressUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/SyncCatalogUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/ObserveSyncStateUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "syncState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "getSyncState", "()Lkotlinx/coroutines/flow/StateFlow;", "_populars", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "_mostViewed", "_isRefreshing", "", "isRefreshing", "_adFreeNoticeDismissed", "adFreeNoticeDismissed", "getAdFreeNoticeDismissed", "dismissAdFreeNotice", "", "_refreshOutcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "refreshOutcome", "getRefreshOutcome", "homeState", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeUiState;", "getHomeState$annotations", "()V", "getHomeState", "initialRefreshStarted", "refreshFromNotification", "resilientFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "source", "Lkotlin/Function0;", "fallback", "name", "", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "onCleared", "deleteKeepWatching", "animeId", "", "refresh", "syncUserListsInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n233#2:388\n235#2:390\n105#3:389\n102#4,2:391\n104#4:402\n102#4,2:403\n104#4:414\n102#4,2:415\n104#4:426\n133#4,2:427\n135#4:438\n71#4,2:439\n73#4:450\n102#4,2:451\n104#4:462\n102#4,2:464\n104#4:475\n133#4,2:476\n135#4:487\n71#4,2:488\n73#4:499\n133#4,2:500\n135#4:511\n102#4,2:512\n104#4:523\n133#4,2:524\n135#4:535\n102#4,2:536\n104#4:547\n133#4,2:548\n135#4:559\n31#5,9:393\n31#5,9:405\n31#5,9:417\n31#5,9:429\n31#5,9:441\n31#5,9:453\n31#5,9:466\n31#5,9:478\n31#5,9:490\n31#5,9:502\n31#5,9:514\n31#5,9:526\n31#5,9:538\n31#5,9:550\n1#6:463\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n*L\n123#1:388\n123#1:390\n123#1:389\n191#1:391,2\n191#1:402\n235#1:403,2\n235#1:414\n307#1:415,2\n307#1:426\n312#1:427,2\n312#1:438\n317#1:439,2\n317#1:450\n320#1:451,2\n320#1:462\n322#1:464,2\n322#1:475\n326#1:476,2\n326#1:487\n330#1:488,2\n330#1:499\n334#1:500,2\n334#1:511\n335#1:512,2\n335#1:523\n340#1:524,2\n340#1:535\n345#1:536,2\n345#1:547\n350#1:548,2\n350#1:559\n191#1:393,9\n235#1:405,9\n307#1:417,9\n312#1:429,9\n317#1:441,9\n320#1:453,9\n322#1:466,9\n326#1:478,9\n330#1:490,9\n334#1:502,9\n335#1:514,9\n340#1:526,9\n345#1:538,9\n350#1:550,9\n*E\n"})
public final class HomeViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public HomeViewModel(GetKeepWatchingUseCase getKeepWatching, GetRecentEpisodesUseCase getRecentEpisodes, GetRecentAnimesUseCase getRecentAnimes, GetLatinoAnimesUseCase getLatinos, GetCastellanoAnimesUseCase getCastellanos, ObserveRecommendationCandidatesUseCase observeRecommendationCandidates, GetRelatedAnimesUseCase getRecommendationAnimes, ObserveFavoritesUseCase observeFavorites, ObserveWatchingUseCase observeWatching, ObserveViewsUseCase observeViews, ObserveSearchHistoryUseCase observeSearchHistory, GetPopularAnimesUseCase getPopular, GetMostViewedUseCase getMostViewed, SessionManager sessionManager, SyncUserListsUseCase syncUserLists, RefreshUserListsUseCase refreshUserLists, HasAnyLocalListsUseCase hasAnyLocalLists2, NeedsReverseSyncUseCase needsReverseSync2, MigrateGuestDataUseCase migrateGuestData2, DeleteAnimeProgressUseCase deleteAnimeProgress2, SyncCatalogUseCase syncCatalog, ObserveSyncStateUseCase observeSyncState) {
        void var2_2;
        void var1_1;
        void flows$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)getKeepWatching, (String)"getKeepWatching");
        Intrinsics.checkNotNullParameter((Object)getRecentEpisodes, (String)"getRecentEpisodes");
        Intrinsics.checkNotNullParameter((Object)getRecentAnimes, (String)"getRecentAnimes");
        Intrinsics.checkNotNullParameter((Object)getLatinos, (String)"getLatinos");
        Intrinsics.checkNotNullParameter((Object)getCastellanos, (String)"getCastellanos");
        Intrinsics.checkNotNullParameter((Object)observeRecommendationCandidates, (String)"observeRecommendationCandidates");
        Intrinsics.checkNotNullParameter((Object)getRecommendationAnimes, (String)"getRecommendationAnimes");
        Intrinsics.checkNotNullParameter((Object)observeFavorites, (String)"observeFavorites");
        Intrinsics.checkNotNullParameter((Object)observeWatching, (String)"observeWatching");
        Intrinsics.checkNotNullParameter((Object)observeViews, (String)"observeViews");
        Intrinsics.checkNotNullParameter((Object)observeSearchHistory, (String)"observeSearchHistory");
        Intrinsics.checkNotNullParameter((Object)getPopular, (String)"getPopular");
        Intrinsics.checkNotNullParameter((Object)getMostViewed, (String)"getMostViewed");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)syncUserLists, (String)"syncUserLists");
        Intrinsics.checkNotNullParameter((Object)refreshUserLists, (String)"refreshUserLists");
        Intrinsics.checkNotNullParameter((Object)hasAnyLocalLists2, (String)"hasAnyLocalLists");
        Intrinsics.checkNotNullParameter((Object)needsReverseSync2, (String)"needsReverseSync");
        Intrinsics.checkNotNullParameter((Object)migrateGuestData2, (String)"migrateGuestData");
        Intrinsics.checkNotNullParameter((Object)deleteAnimeProgress2, (String)"deleteAnimeProgress");
        Intrinsics.checkNotNullParameter((Object)syncCatalog, (String)"syncCatalog");
        Intrinsics.checkNotNullParameter((Object)observeSyncState, (String)"observeSyncState");
        this.getRecommendationAnimes = getRecommendationAnimes;
        this.getPopular = getPopular;
        this.getMostViewed = getMostViewed;
        this.sessionManager = sessionManager;
        this.syncUserLists = syncUserLists;
        this.refreshUserLists = refreshUserLists;
        this.hasAnyLocalLists = hasAnyLocalLists2;
        this.needsReverseSync = needsReverseSync2;
        this.migrateGuestData = migrateGuestData2;
        this.deleteAnimeProgress = deleteAnimeProgress2;
        this.syncCatalog = syncCatalog;
        this.log = Logger.Companion.withTag("HomeViewModel");
        this.syncState = FlowKt.stateIn(this.resilientFlow(() -> HomeViewModel.syncState$lambda$0(observeSyncState), SyncState.Idle.INSTANCE, "syncState"), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)SyncState.Idle.INSTANCE);
        this._populars = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
        this._mostViewed = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
        this._isRefreshing = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.isRefreshing = (StateFlow)this._isRefreshing;
        this._adFreeNoticeDismissed = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.adFreeNoticeDismissed = (StateFlow)this._adFreeNoticeDismissed;
        this._refreshOutcome = StateFlowKt.MutableStateFlow(null);
        this.refreshOutcome = (StateFlow)this._refreshOutcome;
        Flow[] flowArray = new Flow[12];
        getRecommendationAnimes = flowArray;
        flowArray[0] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$0(getKeepWatching), CollectionsKt.emptyList(), "keepWatching");
        getRecommendationAnimes[1] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$1(getRecentEpisodes), CollectionsKt.emptyList(), "recentEpisodes");
        getRecommendationAnimes[2] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$2((GetRecentAnimesUseCase)var3_3), CollectionsKt.emptyList(), "recentAnimes");
        getRecommendationAnimes[3] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$3(getLatinos), CollectionsKt.emptyList(), "latinos");
        getRecommendationAnimes[4] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$4(getCastellanos), CollectionsKt.emptyList(), "castellanos");
        getRecommendationAnimes[5] = this._populars;
        getRecommendationAnimes[6] = this._mostViewed;
        getRecommendationAnimes[7] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$5(observeRecommendationCandidates), CollectionsKt.emptyList(), "recommendationCandidates");
        getRecommendationAnimes[8] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$6(observeFavorites), CollectionsKt.emptyList(), "favorites");
        getRecommendationAnimes[9] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$7(observeWatching), CollectionsKt.emptyList(), "watching");
        getRecommendationAnimes[10] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$8(observeViews), CollectionsKt.emptyList(), "views");
        getRecommendationAnimes[11] = this.resilientFlow(() -> HomeViewModel.homeState$lambda$9(observeSearchHistory), CollectionsKt.emptyList(), "searchHistory");
        this.homeState = FlowKt.stateIn((Flow)((Flow)new Flow<HomeUiState>((Flow[])flows$iv, this){
            private /* synthetic */ Flow[] $flows$inlined;
            private /* synthetic */ HomeViewModel this$0;
            {
                this.$flows$inlined = flowArray;
                this.this$0 = homeViewModel;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion /* !! */  instanceof special$$inlined$combine$1$1)) ** GOTO lbl-1000
                var3_3 = $completion /* !! */ ;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$combine$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        {
                            void var2_2;
                            void var1_1;
                            this.this$0 = var1_1;
                            super((Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            this.result = var1_1;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect(null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $completion /* !! */  = $continuation;
                        $this$combine_u24lambda_u244 = collector;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$combine_u24lambda_u244);
                        $continuation.label = 1;
                        if (CombineKt.combineInternal((FlowCollector)$this$combine_u24lambda_u244, (Flow[])this.$flows$inlined, (Function0)((Function0)new Function0<List<? extends Object>[]>(this.$flows$inlined){
                            private /* synthetic */ Flow[] $flows;
                            {
                                void var1_1;
                                this.$flows = var1_1;
                            }

                            private List<? extends Object>[] invoke() {
                                return new List[this.$flows.length];
                            }
                        }), (Function3)((Function3)new Function3<FlowCollector<? super HomeUiState>, List<? extends Object>[], Continuation<? super Unit>, Object>(null, this.this$0){
                            private FlowCollector L$2$5f790d9c;
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ Object L$1;
                            private /* synthetic */ HomeViewModel this$0;
                            private Object L$3;
                            private Object L$4;
                            private User L$5$5f790d9c;
                            private Object L$6;
                            private Object L$7;
                            private Object L$8;
                            {
                                void var1_1;
                                this.this$0 = homeViewModel;
                                super(3, (Continuation)var1_1);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_2 = (FlowCollector)this.L$0;
                                var3_3 = (Object[])this.L$1;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        var5_5 = $this$combineInternal;
                                        var6_6 = (Continuation)this;
                                        values = (List[])it;
                                        currentUser = HomeViewModel.access$getSessionManager$p(this.this$0).getCurrentUser();
                                        v0 = values[0];
                                        Intrinsics.checkNotNull((Object)v0, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem>");
                                        keepWatching = v0;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$combineInternal);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)it);
                                        this.L$2$5f790d9c = var5_5;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        this.L$4 = values;
                                        this.L$5$5f790d9c = currentUser;
                                        this.L$6 = keepWatching;
                                        this.label = 1;
                                        v1 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getDefault()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HomeRecommendations>, Object>(values, (List<KeepWatchingItem>)keepWatching, null){
                                            private int label;
                                            private /* synthetic */ List<Object>[] $values;
                                            private /* synthetic */ List<KeepWatchingItem> $keepWatching;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$values = var1_1;
                                                this.$keepWatching = var2_2;
                                                super(2, (Continuation)var3_3);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                void var1_1;
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)var1_1);
                                                List<Object> list = this.$values[7];
                                                Intrinsics.checkNotNull(list, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate>");
                                                List<Object> list2 = this.$values[8];
                                                Intrinsics.checkNotNull(list2, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                                                List<Object> list3 = this.$values[9];
                                                Intrinsics.checkNotNull(list3, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                                                List<Object> list4 = this.$values[10];
                                                Intrinsics.checkNotNull(list4, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                                                List<Object> list5 = this.$values[11];
                                                Intrinsics.checkNotNull(list5, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime>");
                                                return HomeRecommendationEngine.INSTANCE.build(list, this.$keepWatching, list2, list3, list4, list5);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                void var2_2;
                                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            private Object invoke(CoroutineScope p1, Continuation<? super HomeRecommendations> p2) {
                                                void var2_2;
                                                void var1_1;
                                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                            }
                                        }), (Continuation)this);
                                        if (v1 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl34
                                    }
                                    case 1: {
                                        keepWatching = (List)this.L$6;
                                        currentUser = this.L$5$5f790d9c;
                                        values = (List[])this.L$4;
                                        $completion = (Continuation)this.L$3;
                                        var5_5 = this.L$2$5f790d9c;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl34:
                                        // 2 sources

                                        recommendations = (HomeRecommendations)v1;
                                        var11_11 = $this$map$iv = (Iterable)CollectionsKt.plus((Collection)recommendations.getBecauseYouWatched(), (Iterable)recommendations.getNewForYou());
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        var14_16 = $this$mapTo$iv$iv.iterator();
                                        while (var14_16.hasNext()) {
                                            item$iv$iv = var14_16.next();
                                            var16_18 = (AnimeRecommendationCandidate)item$iv$iv;
                                            $this$map$iv = destination$iv$iv;
                                            $this$map$iv.add(Boxing.boxInt((int)it.getId()));
                                        }
                                        ids = CollectionsKt.distinct((Iterable)((List)destination$iv$iv));
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$combineInternal);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)it);
                                        this.L$2$5f790d9c = var5_5;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        this.L$4 = values;
                                        this.L$5$5f790d9c = currentUser;
                                        this.L$6 = recommendations;
                                        this.L$7 = keepWatching;
                                        this.L$8 = SpillingKt.nullOutSpilledVariable((Object)ids);
                                        this.label = 2;
                                        v2 = HomeViewModel.access$getGetRecommendationAnimes$p(this.this$0).invoke((List<Integer>)ids, (Continuation<? super List<Anime>>)this);
                                        ** if (v2 != var4_4) goto lbl60
lbl59:
                                        // 1 sources

                                        return var4_4;
lbl60:
                                        // 1 sources

                                        ** GOTO lbl74
                                    }
                                    case 2: {
                                        (List)this.L$8;
                                        keepWatching = (List)this.L$7;
                                        recommendations = (HomeRecommendations)this.L$6;
                                        currentUser = this.L$5$5f790d9c;
                                        values = (List[])this.L$4;
                                        (Continuation)this.L$3;
                                        var5_5 = this.L$2$5f790d9c;
                                        try {
                                            ResultKt.throwOnFailure((Object)ids);
                                            v2 = ids;
lbl74:
                                            // 2 sources

                                            $this$associateBy$iv = (Iterable)v2;
                                            capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                                            var13_19 = $this$associateBy$iv;
                                            destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                                            for (E element$iv$iv : $this$associateByTo$iv$iv) {
                                                var18_21 = (Anime)element$iv$iv;
                                                ids = destination$iv$iv;
                                                ids.put(Boxing.boxInt((int)p0.getId()), element$iv$iv);
                                            }
                                            $this$associateBy$iv = destination$iv$iv;
                                        }
                                        catch (CancellationException v3) {
                                            $this$mapTo$iv$iv = v3;
                                            throw v3;
                                        }
                                        catch (Exception error) {
                                            capacity$iv = HomeViewModel.access$getLog$p(this.this$0);
                                            (Throwable)error;
                                            $this$iv.getTag();
                                            it = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Error;
                                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                            $this$associateBy$iv = MapsKt.emptyMap();
                                        }
                                        selected = $this$associateBy$iv;
                                        $this$associateByTo$iv$iv = error = (Iterable)recommendations.getBecauseYouWatched();
                                        destination$iv$iv = new ArrayList<E>();
                                        var16_18 = $this$mapNotNullTo$iv$iv;
                                        var18_21 = var16_18.iterator();
                                        while (var18_21.hasNext()) {
                                            var19_22 = var18_21.next();
                                            var20_24 = var19_22;
                                            it = (AnimeRecommendationCandidate)var19_22;
                                            if ((Anime)selected.get(Boxing.boxInt((int)it.getId())) == null) continue;
                                            destination$iv$iv.add(it$iv$iv);
                                        }
                                        becauseYouWatched = (List)destination$iv$iv;
                                        var12_15 = recommendations.getNewForYou();
                                        destination$iv$iv = var12_15;
                                        destination$iv$iv = new ArrayList<E>();
                                        var17_20 = $this$mapNotNullTo$iv$iv;
                                        var19_22 = var17_20.iterator();
                                        while (var19_22.hasNext()) {
                                            var21_27 = var20_24 = var19_22.next();
                                            it = (AnimeRecommendationCandidate)var20_24;
                                            if ((Anime)selected.get(Boxing.boxInt((int)it.getId())) == null) continue;
                                            destination$iv$iv.add(it$iv$iv);
                                        }
                                        newForYou = (List)destination$iv$iv;
                                        v4 = values[1];
                                        Intrinsics.checkNotNull((Object)v4, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime>");
                                        var12_15 = v4;
                                        v5 = values[2];
                                        Intrinsics.checkNotNull((Object)v5, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                        var13_19 = v5;
                                        v6 = values[3];
                                        Intrinsics.checkNotNull((Object)v6, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                        var14_16 = v6;
                                        v7 = values[4];
                                        Intrinsics.checkNotNull((Object)v7, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                        var15_17 = v7;
                                        v8 = values[5];
                                        Intrinsics.checkNotNull((Object)v8, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                        var16_18 = v8;
                                        v9 = values[6];
                                        Intrinsics.checkNotNull((Object)v9, (String)"null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                        var17_20 = v9;
                                        var18_21 = recommendations.getBecauseYouWatchedTitle();
                                        var19_23 = becauseYouWatched.isEmpty();
                                        var20_25 = newForYou.isEmpty();
                                        var21_28 = HomeViewModel.access$getSessionManager$p(this.this$0).isPremium();
                                        v10 = currentUser;
                                        var22_26 = v10 != null ? v10.getEmail() : null;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                                        this.L$2$5f790d9c = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5$5f790d9c = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.label = 3;
                                        if (var5_5.emit((Object)new HomeUiState(true, keepWatching, (List)var12_15, (List)var13_19, (List)var14_16, var15_17, var17_20, (List)var16_18, (String)var18_21, becauseYouWatched, newForYou, var19_23 != false, var20_25 != false, false, null, var21_28 != false, var22_26, 24576), (Continuation)this) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl166
                                    }
                                    case 3: {
                                        ResultKt.throwOnFailure((Object)var1_1);
lbl166:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            private Object invoke(FlowCollector p1, Object[] p2, Continuation p3) {
                                void var2_2;
                                void var1_1;
                                var var3_3;
                                var3_3 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                var3_3.L$1 = var2_2;
                                return var3_3.invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)$continuation) == var4_4) {
                            return var4_4;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        (FlowCollector)$continuation.L$2;
                        $continuation.L$1;
                        (FlowCollector)var3_3.L$0;
                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)new HomeUiState(false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, null, 131071));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        getKeepWatching = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private MutableStateFlow L$0$5f790d9c;
            private int label;
            private /* synthetic */ HomeViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0$5f790d9c = var2_3 = HomeViewModel.access$get_populars$p(this.this$0);
                        this.label = 1;
                        v0 = FlowKt.first(HomeViewModel.access$getGetPopular$p(this.this$0).invoke(20), (Continuation)((Continuation)this));
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl15
                    }
                    case 1: {
                        var2_3 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        var2_3.setValue(v0);
                        this.L$0$5f790d9c = var2_3 = HomeViewModel.access$get_mostViewed$p(this.this$0);
                        this.label = 2;
                        v1 = FlowKt.first(HomeViewModel.access$getGetMostViewed$p(this.this$0).invoke(30), (Continuation)((Continuation)this));
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl26
                    }
                    case 2: {
                        var2_3 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl26:
                        // 2 sources

                        var2_3.setValue(v1);
                        this.L$0$5f790d9c = null;
                        this.label = 3;
                        if (DelayKt.delay((long)500L, (Continuation)((Continuation)this)) == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl34
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl34:
                        // 2 sources

                        HomeViewModel.access$setInitialRefreshStarted$p(this.this$0, true);
                        this.this$0.refresh();
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ HomeViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        Flow $this$unsafeTransform$iv$iv = (Flow)this.this$0.sessionManager.getSessionState();
                        this.label = 1;
                        if (FlowKt.drop((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Boolean>((Flow)var1_1){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof 3$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ 3$invokeSuspend$$inlined$map$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.collect(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                            {
                                                void var1_1;
                                                this.$this_unsafeFlow = var1_1;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof 3$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        Object L$0;
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        Object L$1;
                                                        Object L$2;
                                                        Object L$3;
                                                        private Object L$4;
                                                        private int I$0;
                                                        private /* synthetic */ 3$invokeSuspend$$inlined$map$1$2 this$0;
                                                        {
                                                            void var2_2;
                                                            void var1_1;
                                                            this.this$0 = var1_1;
                                                            super((Continuation)var2_2);
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        public final Object invokeSuspend(Object $result) {
                                                            void var1_1;
                                                            this.result = var1_1;
                                                            this.label |= Integer.MIN_VALUE;
                                                            return this.this$0.emit(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        var5_5 = value;
                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        (Continuation)$continuation;
                                                        var8_8 = (SessionState)value;
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)Boxing.boxBoolean((boolean)(var8_8 instanceof SessionState.LoggedIn)), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl36
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl29
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$2;
                                        $continuation.L$1;
                                        (FlowCollector)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        })), (int)1).collect(new FlowCollector(this.this$0){
                            private /* synthetic */ HomeViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$6d3773ff$7191fab0(boolean isLoggedIn) {
                                void var3_3;
                                void var2_2;
                                Logger $this$iv = this.this$0.log;
                                $this$iv.getTag();
                                $this$iv = (BaseLogger)$this$iv;
                                Severity severity$iv$iv = Severity.Info;
                                if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                                    void var1_1;
                                    String cfr_ignored_0 = "Auth state changed: isLoggedIn=" + (boolean)var1_1 + " \u2014 auto-refresh";
                                }
                                this.this$0.refresh();
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final StateFlow<SyncState> getSyncState() {
        return this.syncState;
    }

    public final StateFlow<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    private StateFlow<Boolean> getAdFreeNoticeDismissed() {
        return this.adFreeNoticeDismissed;
    }

    private void dismissAdFreeNotice() {
        this._adFreeNoticeDismissed.setValue((Object)Boolean.TRUE);
    }

    public final StateFlow<RefreshOutcome> getRefreshOutcome() {
        return this.refreshOutcome;
    }

    public final StateFlow<HomeUiState> getHomeState() {
        return this.homeState;
    }

    private static /* synthetic */ void getHomeState$annotations() {
    }

    private void refreshFromNotification() {
        if (this.initialRefreshStarted && !((Boolean)this._isRefreshing.getValue()).booleanValue()) {
            this.refresh();
        }
    }

    /*
     * WARNING - void declaration
     */
    private final <T> Flow<T> resilientFlow(Function0<? extends Flow<? extends T>> source, T fallback, String name) {
        void var3_3;
        void var2_2;
        void var1_1;
        return FlowKt.catch((Flow)FlowKt.flow((Function2)new Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1_1, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Function0<Flow<T>> $source;
            {
                void var2_2;
                void var1_1;
                this.$source = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$flow;
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)((Flow)this.$source.invoke()), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                resilientFlow.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super T> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Function3)new Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object>(this, var2_2, (String)var3_3, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ HomeViewModel this$0;
            private /* synthetic */ T $fallback;
            private /* synthetic */ String $name;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$fallback = var2_2;
                this.$name = var3_3;
                super(3, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Throwable throwable = (Throwable)this.L$1;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$catch;
                        void var1_1;
                        BaseLogger $this$iv;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = HomeViewModel.access$getLog$p(this.this$0);
                        String string2 = this.$name;
                        $this$iv.getTag();
                        $this$iv = $this$iv;
                        Severity severity$iv$iv = Severity.Error;
                        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            String cfr_ignored_0 = "No se pudo observar " + string2 + "; usando estado vac\u00edo";
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)throwable);
                        this.label = 1;
                        if ($this$catch.emit(this.$fallback, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super T> p1, Throwable p2, Continuation<? super Unit> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void deleteKeepWatching(int animeId) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ HomeViewModel this$0;
            private /* synthetic */ int $animeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (HomeViewModel.access$getDeleteAnimeProgress$p(this.this$0).invoke-gIAlu-s(this.$animeId, (Continuation<? super Result<Unit>>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        ((Result)var1_1).unbox-impl();
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final void refresh() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$1;
            private Object L$2;
            private int I$0;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ HomeViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final Object invokeSuspend(Object $result) {
                block17: {
                    var2_3 = (CoroutineScope)this.L$0;
                    var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            HomeViewModel.access$get_isRefreshing$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)true));
                            HomeViewModel.access$get_refreshOutcome$p(this.this$0).setValue(null);
                            var3_5 = HomeViewModel.access$getLog$p(this.this$0);
                            var5_7 = this.this$0;
                            $this$iv.getTag();
                            $result = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Info;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "refresh() START \u2014 isLoggedIn=" + HomeViewModel.access$getSessionManager$p(var5_7).isLoggedIn();
                            }
                            accountRefresh = BuildersKt.launch$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ HomeViewModel this$0;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.this$0 = var1_1;
                                    super(2, (Continuation)var2_2);
                                }

                                /*
                                 * WARNING - void declaration
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            if (!HomeViewModel.access$getSessionManager$p(this.this$0).isLoggedIn()) return Unit.INSTANCE;
                                            this.label = 1;
                                            if (HomeViewModel.access$getSessionManager$p(this.this$0).validateSession(true, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                            return object;
                                        }
                                        case 1: {
                                            void var1_1;
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var2_2;
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                            this.L$1 = accountRefresh;
                            this.label = 1;
                            v0 = HomeViewModel.access$getSyncCatalog$p(this.this$0).invoke-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                            v1 = v0;
                            if (v0 == var7_4) {
                                return var7_4;
                            }
                            ** GOTO lbl34
                        }
                        case 1: {
                            accountRefresh = (Job)this.L$1;
                            {
                                ResultKt.throwOnFailure((Object)this_$iv$iv);
                                v1 = ((Result)this_$iv$iv).unbox-impl();
lbl34:
                                // 2 sources

                                catalogResult = v1;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)accountRefresh);
                                this.L$2 = catalogResult;
                                this.label = 2;
                                if (accountRefresh.join((Continuation)this) == var7_4) {
                                    return var7_4;
                                }
                                ** GOTO lbl46
                            }
                        }
                        case 2: {
                            catalogResult = this.L$2;
                            accountRefresh = (Job)this.L$1;
                            {
                                ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl46:
                                // 2 sources

                                accountOk = true;
                                if (!HomeViewModel.access$getSessionManager$p(this.this$0).isLoggedIn()) break;
                                $this$iv = HomeViewModel.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                $this$iv = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Debug;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                                this.L$2 = catalogResult;
                                this.I$0 = 1;
                                this.label = 3;
                                v2 = HomeViewModel.access$syncUserListsInternal(this.this$0, (Continuation)this);
                                ** if (v2 != var7_4) goto lbl63
                            }
lbl62:
                            // 1 sources

                            return var7_4;
lbl63:
                            // 1 sources

                            ** GOTO lbl72
                        }
                        case 3: {
                            catalogResult = this.L$2;
                            (Job)this.L$1;
                            ** try [egrp 3[TRYBLOCK] [3 : 422->607)] { 
lbl70:
                            // 1 sources

                            ResultKt.throwOnFailure((Object)accountOk);
                            v2 = accountOk;
lbl72:
                            // 2 sources

                            accountOk = (Boolean)v2;
                            $this$iv = HomeViewModel.access$getLog$p(this.this$0);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            break block17;
                        }
                    }
                    $this$iv = HomeViewModel.access$getLog$p(this.this$0);
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                }
                $this$iv = HomeViewModel.access$getLog$p(this.this$0);
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                HomeViewModel.access$get_refreshOutcome$p(this.this$0).setValue((Object)new RefreshOutcome(Result.isSuccess-impl((Object)catalogResult), var1_2 != false, 0L, 4));
                return Unit.INSTANCE;
lbl98:
                // 1 sources

                finally {
                    if (HomeViewModel.access$get_refreshOutcome$p(this.this$0).getValue() == null) {
                        HomeViewModel.access$get_refreshOutcome$p(this.this$0).setValue((Object)new RefreshOutcome(false, false, 0L, 4));
                    }
                    HomeViewModel.access$get_isRefreshing$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                refresh.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object syncUserListsInternal(Continuation<? super Boolean> $completion) {
        block38: {
            if (!($completion instanceof syncUserListsInternal.1)) ** GOTO lbl-1000
            var8_2 = $completion;
            if ((var8_2.label & -2147483648) != 0) {
                var8_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Ref.BooleanRef L$0$5f790d9c;
                    Object L$1;
                    Object L$2;
                    boolean Z$0;
                    boolean Z$1;
                    /* synthetic */ Object result;
                    private /* synthetic */ HomeViewModel this$0;
                    int label;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        super((Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        this.result = var1_1;
                        this.label |= Integer.MIN_VALUE;
                        return HomeViewModel.access$syncUserListsInternal(this.this$0, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    success = new Ref.BooleanRef();
                    new Ref.BooleanRef().element = true;
                    $continuation.L$0$5f790d9c = success;
                    $continuation.label = 1;
                    v0 = this.migrateGuestData.invoke$72b156b5($continuation);
                    ** if (v0 != var9_4) goto lbl20
lbl19:
                    // 1 sources

                    return var9_4;
lbl20:
                    // 1 sources

                    ** GOTO lbl26
                }
                case 1: {
                    success = $continuation.L$0$5f790d9c;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl26:
                        // 2 sources

                        if ((migrated = ((Number)v0).intValue()) > 0) {
                            $this$iv = this.log;
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Info;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "\u2705 Migraci\u00f3n invitado completada: " + migrated + " items";
                            }
                        }
                    }
                    catch (Exception v1) {
                        e = v1;
                        if (v1 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean((boolean)false);
                        }
                        success.element = false;
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl49
                        "\u26a0\ufe0f Error en migraci\u00f3n invitado: " + e.getMessage();
                    }
lbl49:
                    // 3 sources

                    $continuation.L$0$5f790d9c = success;
                    $continuation.label = 2;
                    v2 = this.needsReverseSync.invoke$72b156b5($continuation);
                    if (v2 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl59
                }
                case 2: {
                    success = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl59:
                    // 2 sources

                    needs = (Boolean)v2;
                    $continuation.L$0$5f790d9c = success;
                    $continuation.Z$0 = needs;
                    $continuation.label = 3;
                    v3 = this.hasAnyLocalLists.invoke$72b156b5($continuation);
                    if (v3 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl72
                }
                case 3: {
                    needs = $continuation.Z$0;
                    success = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl72:
                    // 2 sources

                    hasLocal = (Boolean)v3;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "syncUserListsInternal() \u2014 needsReverseSync=" + (needs != false) + ", hasAnyLocalLists=" + (hasLocal != false);
                    }
                    if (!needs) break;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    this_$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Info;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    $continuation.L$0$5f790d9c = success;
                    $continuation.Z$0 = needs;
                    $continuation.Z$1 = hasLocal;
                    $continuation.label = 4;
                    v4 = this.refreshUserLists.invoke-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
                    if (v4 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl105
                }
                case 4: {
                    $continuation.Z$1;
                    $continuation.Z$0;
                    success = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)severity$iv$iv);
                    v4 = severity$iv$iv = ((Result)severity$iv$iv).unbox-impl();
lbl105:
                    // 2 sources

                    if (Result.isSuccess-impl((Object)v4)) {
                        (Unit)severity$iv$iv;
                        $this$iv = this.log;
                        $this$iv.getTag();
                        needs = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Info;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    }
                    v5 = Result.exceptionOrNull-impl((Object)severity$iv$iv);
                    if (v5 != null) {
                        var5_14 = v5;
                        error = v5;
                        if (v5 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean((boolean)false);
                        }
                        success.element = false;
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "refreshUserLists FAILED: " + error.getMessage();
                        }
                    }
                    ** GOTO lbl255
                }
            }
            if (!hasLocal) break block38;
            $this$iv = this.log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            $continuation.L$0$5f790d9c = success;
            $continuation.Z$0 = needs;
            $continuation.Z$1 = hasLocal;
            $continuation.label = 5;
            v6 = this.syncUserLists.invoke-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
            if (v6 == var9_4) {
                return var9_4;
            }
            ** GOTO lbl153
            {
                case 5: {
                    hasLocal = $continuation.Z$1;
                    needs = $continuation.Z$0;
                    success = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)severity$iv$iv);
                    v6 = ((Result)severity$iv$iv).unbox-impl();
lbl153:
                    // 2 sources

                    severity$iv$iv = v6;
                    v7 = Result.exceptionOrNull-impl((Object)v6);
                    if (v7 == null) break;
                    error = v7;
                    error = v7;
                    if (v7 instanceof InvalidTokenException) {
                        return Boxing.boxBoolean((boolean)false);
                    }
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Error sync delta listas: " + error.getMessage();
                    }
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Info;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    $continuation.L$0$5f790d9c = success;
                    $continuation.L$1 = severity$iv$iv;
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)error);
                    $continuation.Z$0 = needs;
                    $continuation.Z$1 = hasLocal;
                    $continuation.label = 6;
                    v8 = this.refreshUserLists.invoke-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
                    if (v8 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl197
                }
                case 6: {
                    $continuation.Z$1;
                    $continuation.Z$0;
                    (Throwable)$continuation.L$2;
                    $continuation.L$1;
                    success = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)severity$iv$iv);
                    v8 = ((Result)severity$iv$iv).unbox-impl();
lbl197:
                    // 2 sources

                    this_$iv$iv = v8;
                    v9 = Result.exceptionOrNull-impl((Object)v8);
                    if (v9 != null) {
                        severity$iv$iv = v9;
                        fallbackError = v9;
                        if (v9 instanceof InvalidTokenException) {
                            return Boxing.boxBoolean((boolean)false);
                        }
                        success.element = false;
                        $this$iv = this.log;
                        $this$iv.getTag();
                        hasLocal = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Error refresh completo listas: " + fallbackError.getMessage();
                        }
                    }
                    ** GOTO lbl255
                }
            }
            ** GOTO lbl255
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Info;
        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        $continuation.L$0$5f790d9c = success;
        $continuation.Z$0 = var2_5;
        $continuation.Z$1 = var3_10;
        $continuation.label = 7;
        v10 = this.refreshUserLists.invoke-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
        if (v10 == var9_4) {
            return var9_4;
        }
        ** GOTO lbl239
        {
            case 7: {
                $continuation.Z$1;
                $continuation.Z$0;
                success = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var4_3);
                v10 = ((Result)var4_3).unbox-impl();
lbl239:
                // 2 sources

                var4_3 = v10;
                v11 = Result.exceptionOrNull-impl((Object)v10);
                if (v11 != null) {
                    error = v11;
                    error = v11;
                    if (v11 instanceof InvalidTokenException) {
                        return Boxing.boxBoolean((boolean)false);
                    }
                    success.element = false;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Error refresh completo listas: " + error.getMessage();
                    }
                }
lbl255:
                // 8 sources

                return Boxing.boxBoolean((boolean)var1_1.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final Flow syncState$lambda$0(ObserveSyncStateUseCase $observeSyncState) {
        return $observeSyncState.invoke();
    }

    private static final Flow homeState$lambda$0(GetKeepWatchingUseCase $getKeepWatching) {
        return $getKeepWatching.invoke();
    }

    private static final Flow homeState$lambda$1(GetRecentEpisodesUseCase $getRecentEpisodes) {
        return GetRecentEpisodesUseCase.invoke$default$654c7650($getRecentEpisodes, 0, 1);
    }

    private static final Flow homeState$lambda$2(GetRecentAnimesUseCase $getRecentAnimes) {
        return GetRecentAnimesUseCase.invoke$default$564a11f0($getRecentAnimes, 0, 1);
    }

    private static final Flow homeState$lambda$3(GetLatinoAnimesUseCase $getLatinos) {
        return GetLatinoAnimesUseCase.invoke$default$7b08d3a0($getLatinos, 0, 1);
    }

    private static final Flow homeState$lambda$4(GetCastellanoAnimesUseCase $getCastellanos) {
        return GetCastellanoAnimesUseCase.invoke$default$5fe53acf($getCastellanos, 0, 1);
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
        return ObserveSearchHistoryUseCase.invoke$default$417347ef($observeSearchHistory, 0, 1);
    }

    public static final /* synthetic */ GetRelatedAnimesUseCase access$getGetRecommendationAnimes$p(HomeViewModel $this) {
        return $this.getRecommendationAnimes;
    }

    public static final /* synthetic */ DeleteAnimeProgressUseCase access$getDeleteAnimeProgress$p(HomeViewModel $this) {
        return $this.deleteAnimeProgress;
    }

    public static final /* synthetic */ MutableStateFlow access$get_isRefreshing$p(HomeViewModel $this) {
        return $this._isRefreshing;
    }

    public static final /* synthetic */ MutableStateFlow access$get_refreshOutcome$p(HomeViewModel $this) {
        return $this._refreshOutcome;
    }

    public static final /* synthetic */ SyncCatalogUseCase access$getSyncCatalog$p(HomeViewModel $this) {
        return $this.syncCatalog;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$syncUserListsInternal(HomeViewModel $this, Continuation $completion) {
        void var1_1;
        return $this.syncUserListsInternal((Continuation<? super Boolean>)var1_1);
    }

    public static final /* synthetic */ MutableStateFlow access$get_populars$p(HomeViewModel $this) {
        return $this._populars;
    }

    public static final /* synthetic */ GetPopularAnimesUseCase access$getGetPopular$p(HomeViewModel $this) {
        return $this.getPopular;
    }

    public static final /* synthetic */ MutableStateFlow access$get_mostViewed$p(HomeViewModel $this) {
        return $this._mostViewed;
    }

    public static final /* synthetic */ GetMostViewedUseCase access$getGetMostViewed$p(HomeViewModel $this) {
        return $this.getMostViewed;
    }

    public static final /* synthetic */ void access$setInitialRefreshStarted$p(HomeViewModel $this, boolean bl) {
        $this.initialRefreshStarted = true;
    }
}

