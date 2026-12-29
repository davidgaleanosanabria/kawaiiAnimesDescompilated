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
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimeByIdUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLanguagesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecommendationsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRelatedAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetEpisodesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetEpisodeLanguagesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsFavoriteUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsViewUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsWatchLaterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.MarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveViewedEpisodesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleFavoriteUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleViewUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchLaterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UnmarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailUiState;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$observeSession$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u00a7\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u00a2\u0006\u0004\b*\u0010+J\b\u00107\u001a\u000208H\u0014J\b\u00109\u001a\u000208H\u0002J\b\u0010:\u001a\u000208H\u0002J\u001c\u0010;\u001a\u0002082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0082@\u00a2\u0006\u0002\u0010?J\b\u0010@\u001a\u000208H\u0002J\u000e\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020-J\u0016\u0010C\u001a\u0002082\u0006\u0010D\u001a\u00020EH\u0082@\u00a2\u0006\u0002\u0010FJ\b\u0010G\u001a\u000208H\u0002J\b\u0010H\u001a\u000208H\u0002J\u0006\u0010\u0014\u001a\u000208J\u0006\u0010\u0016\u001a\u000208J\u0006\u0010\u0018\u001a\u000208J\u0006\u0010\u001a\u001a\u000208J+\u0010I\u001a\u0002082\f\u0010J\u001a\b\u0012\u0004\u0012\u0002080K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002\u00a2\u0006\u0002\u0010PJ\u0006\u0010Q\u001a\u000208R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020204\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106\u00ca\u0001\f\bS\u0012\b\bT\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006R"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getLanguagesForAnime", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLanguagesForAnimeUseCase;", "getRecommendations", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecommendationsUseCase;", "getRelatedAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;", "getEpisodesForAnime", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;", "getEpisodeLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "toggleFavorite", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleFavoriteUseCase;", "toggleWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchingUseCase;", "toggleView", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleViewUseCase;", "toggleWatchLater", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;", "isFavoriteUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsFavoriteUseCase;", "isWatchingUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchingUseCase;", "isViewUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsViewUseCase;", "isWatchLaterUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchLaterUseCase;", "observeViewedEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;", "markEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;", "unmarkEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecommendationsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleFavoriteUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleViewUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsFavoriteUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsViewUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchLaterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;)V", "animeId", "", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadAnime", "loadKeepWatching", "loadEpisodeLanguages", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadViewedEpisodes", "toggleViewed", "episodeId", "loadExtras", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeSession", "loadUserListStates", "handleToggleError", "result", "Lkotlin/Result;", "listName", "", "wasActive", "", "(Ljava/lang/Object;Ljava/lang/String;Z)V", "clearToastMessage", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n102#2,2:402\n104#2:413\n102#2,2:414\n104#2:425\n133#2,2:446\n135#2:457\n133#2,2:525\n135#2:536\n31#3,9:404\n31#3,9:416\n31#3,9:448\n31#3,9:527\n610#4:426\n559#4:427\n1425#5,2:428\n1801#5,10:430\n2199#5:440\n2200#5:442\n1811#5:443\n1227#5:444\n1428#5:445\n1364#5,2:458\n1441#5,4:460\n1820#5,3:474\n832#5:477\n862#5,2:478\n1379#5,2:480\n1408#5,4:482\n363#5,7:489\n363#5,7:496\n1801#5,10:503\n2199#5:513\n2200#5:515\n1811#5:516\n1#6:441\n1#6:514\n1#6:519\n230#7,5:464\n230#7,5:469\n230#7,3:486\n233#7,2:517\n230#7,5:520\n230#7,5:537\n230#7,5:542\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel\n*L\n93#1:402,2\n93#1:413\n102#1:414,2\n102#1:425\n145#1:446,2\n145#1:457\n355#1:525,2\n355#1:536\n93#1:404,9\n102#1:416,9\n145#1:448,9\n355#1:527,9\n139#1:426\n139#1:427\n139#1:428,2\n140#1:430,10\n140#1:440\n140#1:442\n140#1:443\n140#1:444\n139#1:445\n148#1:458,2\n148#1:460,4\n182#1:474,3\n183#1:477\n183#1:478,2\n184#1:480,2\n184#1:482,4\n190#1:489,7\n193#1:496,7\n195#1:503,10\n195#1:513\n195#1:515\n195#1:516\n140#1:441\n195#1:514\n149#1:464,5\n176#1:469,5\n186#1:486,3\n186#1:517,2\n206#1:520,5\n365#1:537,5\n372#1:542,5\n*E\n"})
public final class AnimeDetailViewModel
extends ViewModel {
    private final AnimeDetailKey route;
    private final GetAnimeByIdUseCase getAnimeById;
    private final GetLanguagesForAnimeUseCase getLanguagesForAnime;
    private final GetRecommendationsUseCase getRecommendations;
    private final GetRelatedAnimesUseCase getRelatedAnimes;
    private final GetEpisodesForAnimeUseCase getEpisodesForAnime;
    private final GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages;
    private final SessionManager sessionManager;
    private final UserListsRepository userListsRepository;
    private final ToggleFavoriteUseCase toggleFavorite;
    private final ToggleWatchingUseCase toggleWatching;
    private final ToggleViewUseCase toggleView;
    private final ToggleWatchLaterUseCase toggleWatchLater;
    private final IsFavoriteUseCase isFavoriteUseCase;
    private final IsWatchingUseCase isWatchingUseCase;
    private final IsViewUseCase isViewUseCase;
    private final IsWatchLaterUseCase isWatchLaterUseCase;
    private final ObserveViewedEpisodesUseCase observeViewedEpisodes;
    private final MarkEpisodeViewedUseCase markEpisodeViewed;
    private final UnmarkEpisodeViewedUseCase unmarkEpisodeViewed;
    private final int animeId;
    private final Logger log;
    private final MutableStateFlow<AnimeDetailUiState> _uiState;
    private final StateFlow<AnimeDetailUiState> uiState;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public AnimeDetailViewModel(AnimeDetailKey route, GetAnimeByIdUseCase getAnimeById, GetLanguagesForAnimeUseCase getLanguagesForAnime2, GetRecommendationsUseCase getRecommendations2, GetRelatedAnimesUseCase getRelatedAnimes2, GetEpisodesForAnimeUseCase getEpisodesForAnime, GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages, SessionManager sessionManager, UserListsRepository userListsRepository, ToggleFavoriteUseCase toggleFavorite2, ToggleWatchingUseCase toggleWatching2, ToggleViewUseCase toggleView2, ToggleWatchLaterUseCase toggleWatchLater2, IsFavoriteUseCase isFavoriteUseCase, IsWatchingUseCase isWatchingUseCase, IsViewUseCase isViewUseCase, IsWatchLaterUseCase isWatchLaterUseCase, ObserveViewedEpisodesUseCase observeViewedEpisodes, MarkEpisodeViewedUseCase markEpisodeViewed2, UnmarkEpisodeViewedUseCase unmarkEpisodeViewed2) {
        void var2_2;
        AnimeDetailViewModel animeDetailViewModel;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)getAnimeById, (String)"getAnimeById");
        Intrinsics.checkNotNullParameter((Object)getLanguagesForAnime2, (String)"getLanguagesForAnime");
        Intrinsics.checkNotNullParameter((Object)getRecommendations2, (String)"getRecommendations");
        Intrinsics.checkNotNullParameter((Object)getRelatedAnimes2, (String)"getRelatedAnimes");
        Intrinsics.checkNotNullParameter((Object)getEpisodesForAnime, (String)"getEpisodesForAnime");
        Intrinsics.checkNotNullParameter((Object)getEpisodeLanguages, (String)"getEpisodeLanguages");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)userListsRepository, (String)"userListsRepository");
        Intrinsics.checkNotNullParameter((Object)toggleFavorite2, (String)"toggleFavorite");
        Intrinsics.checkNotNullParameter((Object)toggleWatching2, (String)"toggleWatching");
        Intrinsics.checkNotNullParameter((Object)toggleView2, (String)"toggleView");
        Intrinsics.checkNotNullParameter((Object)toggleWatchLater2, (String)"toggleWatchLater");
        Intrinsics.checkNotNullParameter((Object)isFavoriteUseCase, (String)"isFavoriteUseCase");
        Intrinsics.checkNotNullParameter((Object)isWatchingUseCase, (String)"isWatchingUseCase");
        Intrinsics.checkNotNullParameter((Object)isViewUseCase, (String)"isViewUseCase");
        Intrinsics.checkNotNullParameter((Object)isWatchLaterUseCase, (String)"isWatchLaterUseCase");
        Intrinsics.checkNotNullParameter((Object)observeViewedEpisodes, (String)"observeViewedEpisodes");
        Intrinsics.checkNotNullParameter((Object)markEpisodeViewed2, (String)"markEpisodeViewed");
        Intrinsics.checkNotNullParameter((Object)unmarkEpisodeViewed2, (String)"unmarkEpisodeViewed");
        this.route = route;
        this.getAnimeById = getAnimeById;
        this.getLanguagesForAnime = var3_3;
        this.getRecommendations = getRecommendations2;
        this.getRelatedAnimes = getRelatedAnimes2;
        this.getEpisodesForAnime = getEpisodesForAnime;
        this.getEpisodeLanguages = getEpisodeLanguages;
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.toggleFavorite = toggleFavorite2;
        this.toggleWatching = toggleWatching2;
        this.toggleView = toggleView2;
        this.toggleWatchLater = toggleWatchLater2;
        this.isFavoriteUseCase = isFavoriteUseCase;
        this.isWatchingUseCase = isWatchingUseCase;
        this.isViewUseCase = isViewUseCase;
        this.isWatchLaterUseCase = isWatchLaterUseCase;
        this.observeViewedEpisodes = observeViewedEpisodes;
        this.markEpisodeViewed = markEpisodeViewed2;
        this.unmarkEpisodeViewed = unmarkEpisodeViewed2;
        this.animeId = this.route.getAnimeId();
        this.log = Logger.Companion.withTag("AnimeDetail");
        this._uiState = StateFlowKt.MutableStateFlow((Object)new AnimeDetailUiState(null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262143));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (animeDetailViewModel.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 route=" + this.route + " (animeId=" + this.animeId + ")";
        }
        animeDetailViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animeDetailViewModel, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                        this.label = 1;
                        if (FlowKt.collectLatest(AnimeDetailViewModel.access$getGetAnimeById$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<Anime, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ AnimeDetailViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                block7: {
                                    AnimeDetailUiState nextValue$iv2;
                                    void var3_5;
                                    MutableStateFlow $this$update$iv;
                                    Anime anime = (Anime)this.L$0;
                                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            AnimeDetailUiState animeDetailUiState;
                                            AnimeDetailUiState nextValue$iv2;
                                            Object prevValue$iv;
                                            void anime2;
                                            ResultKt.throwOnFailure((Object)$result);
                                            if (anime2 == null) break;
                                            $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState = (AnimeDetailUiState)prevValue$iv, (Anime)anime2, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 261886)))) {
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)anime);
                                            this.label = 1;
                                            if (AnimeDetailViewModel.access$loadExtras(this.this$0, (Anime)anime2, (Continuation)this) == object) {
                                                return object;
                                            }
                                            break block7;
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$this$update$iv);
                                            break block7;
                                        }
                                    }
                                    $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                    do {
                                        Object prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv2 = (AnimeDetailUiState)prevValue$iv;
                                    } while (!$this$update$iv.compareAndSet((Object)var3_5, (Object)(nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(nextValue$iv2, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 261887))));
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadAnime.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Anime p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animeDetailViewModel, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                        this.label = 1;
                        if (FlowKt.collectLatest(AnimeDetailViewModel.access$getGetEpisodesForAnime$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<List<? extends Episode>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ AnimeDetailViewModel this$0;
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
                                List list = (List)this.L$0;
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void episodes;
                                        Object prevValue$iv;
                                        AnimeDetailUiState animeDetailUiState;
                                        AnimeDetailUiState nextValue$iv;
                                        void var3_4;
                                        ResultKt.throwOnFailure((Object)$result);
                                        MutableStateFlow $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                        while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, (List)episodes, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262139)))) {
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)list);
                                        this.label = 1;
                                        if (AnimeDetailViewModel.access$loadEpisodeLanguages(this.this$0, (List)episodes, (Continuation)this) != object) return Unit.INSTANCE;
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
                                loadAnime.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<Episode> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        animeDetailViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animeDetailViewModel, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                        Flow $this$unsafeTransform$iv$iv = (Flow)AnimeDetailViewModel.access$getSessionManager$p(this.this$0).getSessionState();
                        this.label = 1;
                        if (FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Boolean>((Flow)var1_1){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeSession$1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeSession$1$invokeSuspend$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeSession$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeSession$1$invokeSuspend$$inlined$map$1$2 this$0;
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
                        })).collect(new FlowCollector(this.this$0){
                            private /* synthetic */ AnimeDetailViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$6d3773ff$7191fab0(boolean loggedIn) {
                                void var1_1;
                                AnimeDetailUiState animeDetailUiState;
                                AnimeDetailUiState nextValue$iv;
                                Object prevValue$iv;
                                MutableStateFlow $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState = (AnimeDetailUiState)prevValue$iv, null, null, null, null, null, null, null, null, false, loggedIn, false, false, false, false, null, null, null, null, 261631)))) {
                                }
                                if (var1_1 != false) {
                                    AnimeDetailViewModel.access$loadUserListStates(this.this$0);
                                } else {
                                    void var3_3;
                                    $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv = (AnimeDetailUiState)prevValue$iv;
                                    } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(nextValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 246783))));
                                }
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
        animeDetailViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animeDetailViewModel, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                        this.label = 1;
                        if (FlowKt.collectLatest(AnimeDetailViewModel.access$getUserListsRepository$p(this.this$0).observeProgressForAnime(AnimeDetailViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<WatchProgress, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ AnimeDetailViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void progress;
                                Object prevValue$iv;
                                AnimeDetailUiState animeDetailUiState;
                                AnimeDetailUiState nextValue$iv;
                                void var3_3;
                                WatchProgress watchProgress = (WatchProgress)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, (WatchProgress)progress, null, null, 229375)))) {
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadKeepWatching.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(WatchProgress p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        animeDetailViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animeDetailViewModel, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                        this.label = 1;
                        if (FlowKt.collectLatest(AnimeDetailViewModel.access$getObserveViewedEpisodes$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<List<? extends Integer>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ AnimeDetailViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void viewedIds;
                                Object prevValue$iv;
                                AnimeDetailUiState animeDetailUiState;
                                AnimeDetailUiState nextValue$iv;
                                void var3_3;
                                List list = (List)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, CollectionsKt.toSet((Iterable)((Iterable)viewedIds)), 131071)))) {
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadViewedEpisodes.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<Integer> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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

    public final StateFlow<AnimeDetailUiState> getUiState() {
        return this.uiState;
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
        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\u274c DESTROYED \u2014 route=" + this.route + " (animeId=" + this.animeId + ")";
        }
    }

    private final void loadAnime() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    private final void loadKeepWatching() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object loadEpisodeLanguages(List<Episode> episodes, Continuation<? super Unit> $completion) {
        if (!($completion instanceof loadEpisodeLanguages.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AnimeDetailViewModel this$0;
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
                    return AnimeDetailViewModel.access$loadEpisodeLanguages(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .L$0 = episodes /* !! */ ;
                $continuation /* !! */ .label = 1;
                v0 = this.getEpisodeLanguages.invoke$7899b44e(this.animeId, $continuation /* !! */ );
                ** if (v0 != var4_5) goto lbl18
lbl17:
                // 1 sources

                return var4_5;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                episodes /* !! */  = (List)$continuation /* !! */ .L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    $this$mapValues$iv = (Map)v0;
                    var4_5 = $this$mapValues$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                    $continuation /* !! */  = $this$mapValuesTo$iv$iv.entrySet();
                    destination$iv$iv$iv = destination$iv$iv;
                    destination$iv$iv = $this$associateByTo$iv$iv$iv.iterator();
                    while (destination$iv$iv.hasNext()) {
                        element$iv$iv$iv = destination$iv$iv.next();
                        var7_11 = (Map.Entry)element$iv$iv$iv;
                        $this$associateByTo$iv$iv$iv = destination$iv$iv$iv;
                        $this$associateByTo$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
                        var8_12 = it$iv$iv.getKey();
                        it$iv$iv = $this$associateByTo$iv$iv$iv;
                        $this$associateByTo$iv$iv$iv = (List)$this$associateByTo$iv$iv$iv.getValue();
                        $this$associateByTo$iv$iv$iv = (Iterable)$this$associateByTo$iv$iv$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv.iterator();
                        while ($this$mapNotNullTo$iv$iv.hasNext()) {
                            v1 = $this$mapNotNullTo$iv$iv.next();
                            element$iv$iv$iv = v1;
                            element$iv$iv$iv = v1;
                            it = (String)v1;
                            if (AnimeLanguage.Companion.fromCode(it) == null) continue;
                            destination$iv$iv.add(it$iv$iv);
                        }
                        $this$mapNotNullTo$iv$iv = (List)destination$iv$iv;
                        $this$mapNotNullTo$iv$iv = CollectionsKt.sortedWith((Iterable)$this$mapNotNullTo$iv$iv, (Comparator)new Comparator(){

                            /*
                             * WARNING - void declaration
                             */
                            public final int compare(T a, T b) {
                                void var1_1;
                                Comparable comparable;
                                a = (AnimeLanguage)((Object)a);
                                AnimeLanguage it = (AnimeLanguage)((Object)comparable);
                                comparable = (Comparable)((Object)((AnimeLanguage)((Object)a)).getCode());
                                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var1_1.getCode())));
                            }
                        });
                        it$iv$iv.put(var8_12, $this$mapNotNullTo$iv$iv);
                    }
                }
                catch (CancellationException v2) {
                    $this$mapNotNullTo$iv$iv = v2;
                    throw v2;
                }
                catch (Exception error) {
                    destination$iv$iv = this.log;
                    (Throwable)error;
                    $this$iv.getTag();
                    destination$iv$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    this_$iv$iv = MapsKt.emptyMap();
                }
                $this$associate$iv = episodes /* !! */ ;
                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                episodes /* !! */  = $this$associate$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                var4_5 = $this$associateTo$iv$iv.iterator();
                while (var4_5.hasNext()) {
                    element$iv$iv = var4_5.next();
                    var6_10 = destination$iv$iv;
                    it = (Episode)element$iv$iv;
                    v3 = Boxing.boxInt((int)it.getId());
                    v4 = (List)byNumber.get(Boxing.boxInt((int)it.getNumber()));
                    if (v4 == null) {
                        v4 = CollectionsKt.emptyList();
                    }
                    var7_11 = TuplesKt.to((Object)v3, (Object)v4);
                    var6_10.put(var7_11.getFirst(), var7_11.getSecond());
                }
                languagesMap = destination$iv$iv;
                $this$update$iv = this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    $this$associateTo$iv$iv = (AnimeDetailUiState)prevValue$iv;
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef($this$associateTo$iv$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, languagesMap, null, 196607);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void loadViewedEpisodes() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleViewed(int episodeId) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private boolean Z$0;
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
            private /* synthetic */ int $episodeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$episodeId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                void var1_2;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        boolean isViewed = ((AnimeDetailUiState)AnimeDetailViewModel.access$get_uiState$p(this.this$0).getValue()).getViewedEpisodeIds().contains(Boxing.boxInt((int)this.$episodeId));
                        if (!isViewed) break;
                        this.Z$0 = isViewed;
                        this.label = 1;
                        if (AnimeDetailViewModel.access$getUnmarkEpisodeViewed$p(this.this$0).invoke(this.$episodeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void isViewed;
                        ResultKt.throwOnFailure((Object)isViewed);
                        return Unit.INSTANCE;
                    }
                }
                this.Z$0 = var1_2;
                this.label = 2;
                if (AnimeDetailViewModel.access$getMarkEpisodeViewed$p(this.this$0).invoke(this.$episodeId, AnimeDetailViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                return object;
                {
                    case 2: {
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object loadExtras(Anime anime, Continuation<? super Unit> $completion) {
        if (!($completion instanceof loadExtras.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                private /* synthetic */ AnimeDetailViewModel this$0;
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
                    return AnimeDetailViewModel.access$loadExtras(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = anime;
                $continuation.label = 1;
                v0 = this.getLanguagesForAnime.invoke$7899b44e(anime.getId(), $continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                anime = (Anime)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                languages = (List)v0;
                $this$update$iv = this._uiState;
                while (!$this$update$iv.compareAndSet(prevValue$iv /* !! */  = $this$update$iv.getValue(), (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState)($result = (AnimeDetailUiState)prevValue$iv /* !! */ ), null, languages, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262141)))) {
                }
                $continuation.L$0 = anime;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)languages);
                $continuation.label = 2;
                $this$update$iv = 2;
                prevValue$iv /* !! */  = $continuation;
                var4_10 = (Function2)new Function2<Integer, Continuation<? super Anime>, Object>(this, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ AnimeDetailViewModel this$0;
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
                        int n = this.I$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void id;
                                ResultKt.throwOnFailure((Object)$result);
                                this.I$0 = n;
                                this.label = 1;
                                Object object2 = AnimeDetailViewModel.access$getGetRelatedAnimes$p(this.this$0).invoke(CollectionsKt.listOf((Object)Boxing.boxInt((int)id)), (Continuation<? super List<Anime>>)((Continuation)this));
                                if (object2 != object) return CollectionsKt.firstOrNull((List)((List)object2));
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = var1_1;
                                return CollectionsKt.firstOrNull((List)((List)object2));
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        loadExtras.franchiseTimeline.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = ((Number)var1_1).intValue();
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, Continuation<? super Anime> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create((int)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$update$iv = 0;
                $this$update$iv = anime;
                v1 = FranchiseTimelineKt.buildFranchiseTimeline($this$update$iv, 50, (Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object>)var4_10, (Continuation<? super List<Anime>>)prevValue$iv /* !! */ );
                if (v1 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl43
            }
            case 2: {
                languages = (List)$continuation.L$1;
                anime = (Anime)$continuation.L$0;
                ResultKt.throwOnFailure((Object)nextValue$iv);
                v1 = nextValue$iv;
lbl43:
                // 2 sources

                franchiseTimeline = (List)v1;
                prevValue$iv /* !! */  = franchiseTimeline;
                destination$iv = new LinkedHashSet<E>();
                for (T item$iv : $this$mapTo$iv) {
                    var10_17 = (Anime)item$iv;
                    var7_13 = destination$iv;
                    var7_13.add(Boxing.boxInt((int)p0.getId()));
                }
                timelineIds = (Set)destination$iv;
                var8_11 = destination$iv = (Iterable)CollectionsKt.distinct((Iterable)anime.getRelatedIds());
                destination$iv$iv = new ArrayList<E>();
                for (E element$iv$iv : $this$filterNotTo$iv$iv) {
                    p0 = ((Number)element$iv$iv /* !! */ ).intValue();
                    if (timelineIds.contains(Boxing.boxInt((int)p0))) continue;
                    destination$iv$iv.add(element$iv$iv /* !! */ );
                }
                relatedOnlyIds = (List)destination$iv$iv;
                $continuation.L$0 = anime;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)languages);
                $continuation.L$2 = franchiseTimeline;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)timelineIds);
                $continuation.L$4 = relatedOnlyIds;
                $continuation.label = 3;
                v2 = this.getRelatedAnimes.invoke(relatedOnlyIds, (Continuation<? super List<Anime>>)$continuation);
                if (v2 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl80
            }
            case 3: {
                relatedOnlyIds = (List)$continuation.L$4;
                timelineIds = (Set)$continuation.L$3;
                franchiseTimeline = (List)$continuation.L$2;
                languages = (List)$continuation.L$1;
                anime = (Anime)$continuation.L$0;
                ResultKt.throwOnFailure((Object)destination$iv);
                v2 = destination$iv;
lbl80:
                // 2 sources

                $this$associateBy$iv = (Iterable)v2;
                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                p0 = $this$associateBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                for (T element$iv$iv : $this$associateByTo$iv$iv) {
                    var13_24 = (Anime)element$iv$iv /* !! */ ;
                    $this$associateBy$iv = destination$iv$iv;
                    $this$associateBy$iv.put(Boxing.boxInt((int)p0.getId()), element$iv$iv /* !! */ );
                }
                relatedById = destination$iv$iv;
                $this$update$iv = this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    it = (AnimeDetailUiState)prevValue$iv;
                    element$iv$iv /* !! */  = franchiseTimeline;
                    p0 = element$iv$iv /* !! */ ;
                    index$iv = 0;
                    $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
                    while ($this$indexOfFirst$iv.hasNext()) {
                        element$iv$iv /* !! */  = $this$indexOfFirst$iv.next();
                        var14_27 /* !! */  = (Anime)element$iv$iv /* !! */ ;
                        if (!(var14_27 /* !! */ .getId() == anime.getId())) ** GOTO lbl105
                        v3 = index$iv;
                        ** GOTO lbl108
lbl105:
                        // 1 sources

                        ++index$iv;
                    }
                    v3 = -1;
lbl108:
                    // 2 sources

                    $this$indexOfFirst$iv = v3;
                    var15_28 = (Anime)CollectionsKt.getOrNull((List)p0, (int)($this$indexOfFirst$iv - 1));
                    element$iv$iv /* !! */  = franchiseTimeline;
                    p0 = element$iv$iv /* !! */ ;
                    index$iv = 0;
                    $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
                    while ($this$indexOfFirst$iv.hasNext()) {
                        var14_27 /* !! */  = $this$indexOfFirst$iv.next();
                        var13_26 = var14_27 /* !! */ ;
                        if (!(var13_26.getId() == anime.getId())) ** GOTO lbl120
                        v4 = index$iv;
                        ** GOTO lbl123
lbl120:
                        // 1 sources

                        ++index$iv;
                    }
                    v4 = -1;
lbl123:
                    // 2 sources

                    index$iv = v4;
                    index$iv = (Anime)CollectionsKt.getOrNull((List)p0, (int)(index$iv + 1));
                    $this$indexOfFirst$iv = var13_24 = (Iterable)relatedOnlyIds;
                    destination$iv$iv = new ArrayList<E>();
                    p0 = $this$mapNotNullTo$iv$iv;
                    p0 = p0.iterator();
                    while (p0.hasNext()) {
                        v5 = p0.next();
                        $this$mapNotNullTo$iv$iv = v5;
                        $this$mapNotNullTo$iv$iv = v5;
                        p0 = ((Number)v5).intValue();
                        if ((Anime)relatedById.get(Boxing.boxInt((int)p0)) == null) continue;
                        destination$iv$iv.add(it$iv$iv);
                    }
                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState)it, null, null, null, var15_28, index$iv, franchiseTimeline, (List)(it$iv$iv = (List)destination$iv$iv), null, false, false, false, false, false, false, null, null, null, null, 262023))));
                if (!(((Collection)anime.getGenres()).isEmpty() == false)) ** GOTO lbl183
                selectedGenres = CollectionsKt.take((Iterable)CollectionsKt.shuffled((Iterable)anime.getGenres()), (int)2);
                genre1 = (String)CollectionsKt.first((List)selectedGenres);
                it = selectedGenres;
                genre2 = 1 < it.size() != false ? it.get(1) : genre1;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_8);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)timelineIds);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)relatedOnlyIds);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)relatedById);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)selectedGenres);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)genre1);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)genre2);
                $continuation.label = 4;
                v6 = GetRecommendationsUseCase.invoke$default$42526c1$7575258c(this.getRecommendations, anime.getId(), genre1, genre2, 0, $continuation, 8);
                if (v6 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl179
            }
            case 4: {
                (String)$continuation.L$8;
                (String)$continuation.L$7;
                (List)$continuation.L$6;
                (Map)$continuation.L$5;
                (List)$continuation.L$4;
                (Set)$continuation.L$3;
                (List)$continuation.L$2;
                (List)$continuation.L$1;
                (Anime)$continuation.L$0;
                ResultKt.throwOnFailure((Object)relatedById);
                v6 = relatedById;
lbl179:
                // 2 sources

                recs = (List)v6;
                $this$update$iv = this._uiState;
                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState)(it$iv$iv = (AnimeDetailUiState)prevValue$iv), null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015)))) {
                }
lbl183:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void observeSession() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    private final void loadUserListStates() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Deferred L$1$5f790d9c;
            private Deferred L$2$5f790d9c;
            private Deferred L$3$5f790d9c;
            private Deferred L$4$5f790d9c;
            private MutableStateFlow L$5$5f790d9c;
            private Object L$6;
            private Object L$7;
            private AnimeDetailUiState L$8$5f790d9c;
            private int I$0;
            private int I$1;
            private boolean Z$0;
            private boolean Z$1;
            private boolean Z$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AnimeDetailViewModel this$0;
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
                var2_2 = (CoroutineScope)this.L$0;
                var16_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        favDef = BuildersKt.async$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ AnimeDetailViewModel this$0;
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
                                        this.label = 1;
                                        Object object2 = AnimeDetailViewModel.access$isFavoriteUseCase$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                                        if (object2 != object) return object2;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = var1_1;
                                        return object2;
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        watchingDef = BuildersKt.async$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ AnimeDetailViewModel this$0;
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
                                        this.label = 1;
                                        Object object2 = AnimeDetailViewModel.access$isWatchingUseCase$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                                        if (object2 != object) return object2;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = var1_1;
                                        return object2;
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        viewDef = BuildersKt.async$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ AnimeDetailViewModel this$0;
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
                                        this.label = 1;
                                        Object object2 = AnimeDetailViewModel.access$isViewUseCase$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                                        if (object2 != object) return object2;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = var1_1;
                                        return object2;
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        laterDef = BuildersKt.async$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ AnimeDetailViewModel this$0;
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
                                        this.label = 1;
                                        Object object2 = AnimeDetailViewModel.access$isWatchLaterUseCase$p(this.this$0).invoke(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                                        if (object2 != object) return object2;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = var1_1;
                                        return object2;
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                        while (true) {
                            prevValue$iv = $this$update$iv.getValue();
                            it = (AnimeDetailUiState)prevValue$iv;
                            var10_11 = 0;
                            var11_12 = 0;
                            var12_13 = it;
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                            this.L$1$5f790d9c = favDef;
                            this.L$2$5f790d9c = watchingDef;
                            this.L$3$5f790d9c = viewDef;
                            this.L$4$5f790d9c = laterDef;
                            this.L$5$5f790d9c = $this$update$iv;
                            this.L$6 = prevValue$iv;
                            this.L$7 = SpillingKt.nullOutSpilledVariable((Object)it);
                            this.L$8$5f790d9c = var12_13;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 1;
                            v0 = favDef.await((Continuation)this);
                            if (v0 == var16_3) {
                                return var16_3;
                            }
                            ** GOTO lbl46
                            break;
                        }
                    }
                    case 1: {
                        var11_12 = this.I$1;
                        var10_11 = this.I$0;
                        var12_13 = this.L$8$5f790d9c;
                        it = (AnimeDetailUiState)this.L$7;
                        prevValue$iv = this.L$6;
                        $this$update$iv = this.L$5$5f790d9c;
                        laterDef = this.L$4$5f790d9c;
                        viewDef = this.L$3$5f790d9c;
                        watchingDef = this.L$2$5f790d9c;
                        favDef = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl46:
                        // 2 sources

                        var13_15 = v0;
                        var13_14 = (Boolean)var13_15;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                        this.L$1$5f790d9c = favDef;
                        this.L$2$5f790d9c = watchingDef;
                        this.L$3$5f790d9c = viewDef;
                        this.L$4$5f790d9c = laterDef;
                        this.L$5$5f790d9c = $this$update$iv;
                        this.L$6 = prevValue$iv;
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.L$8$5f790d9c = var12_13;
                        this.I$0 = var10_11;
                        this.I$1 = var11_12;
                        this.Z$0 = var13_14;
                        this.label = 2;
                        v1 = watchingDef.await((Continuation)this);
                        if (v1 == var16_3) {
                            return var16_3;
                        }
                        ** GOTO lbl79
                    }
                    case 2: {
                        var13_14 = this.Z$0;
                        var11_12 = this.I$1;
                        var10_11 = this.I$0;
                        var12_13 = this.L$8$5f790d9c;
                        it = (AnimeDetailUiState)this.L$7;
                        prevValue$iv = this.L$6;
                        $this$update$iv = this.L$5$5f790d9c;
                        laterDef = this.L$4$5f790d9c;
                        viewDef = this.L$3$5f790d9c;
                        watchingDef = this.L$2$5f790d9c;
                        favDef = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl79:
                        // 2 sources

                        var14_17 = v1;
                        var14_16 = (Boolean)var14_17;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                        this.L$1$5f790d9c = favDef;
                        this.L$2$5f790d9c = watchingDef;
                        this.L$3$5f790d9c = viewDef;
                        this.L$4$5f790d9c = laterDef;
                        this.L$5$5f790d9c = $this$update$iv;
                        this.L$6 = prevValue$iv;
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.L$8$5f790d9c = var12_13;
                        this.I$0 = var10_11;
                        this.I$1 = var11_12;
                        this.Z$0 = var13_14;
                        this.Z$1 = var14_16;
                        this.label = 3;
                        v2 = viewDef.await((Continuation)this);
                        if (v2 == var16_3) {
                            return var16_3;
                        }
                        ** GOTO lbl114
                    }
                    case 3: {
                        var14_16 = this.Z$1;
                        var13_14 = this.Z$0;
                        var11_12 = this.I$1;
                        var10_11 = this.I$0;
                        var12_13 = this.L$8$5f790d9c;
                        it = (AnimeDetailUiState)this.L$7;
                        prevValue$iv = this.L$6;
                        $this$update$iv = this.L$5$5f790d9c;
                        laterDef = this.L$4$5f790d9c;
                        viewDef = this.L$3$5f790d9c;
                        watchingDef = this.L$2$5f790d9c;
                        favDef = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl114:
                        // 2 sources

                        var15_19 = v2;
                        var15_18 = (Boolean)var15_19;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                        this.L$1$5f790d9c = favDef;
                        this.L$2$5f790d9c = watchingDef;
                        this.L$3$5f790d9c = viewDef;
                        this.L$4$5f790d9c = laterDef;
                        this.L$5$5f790d9c = $this$update$iv;
                        this.L$6 = prevValue$iv;
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.L$8$5f790d9c = var12_13;
                        this.I$0 = var10_11;
                        this.I$1 = var11_12;
                        this.Z$0 = var13_14;
                        this.Z$1 = var14_16;
                        this.Z$2 = var15_18;
                        this.label = 4;
                        v3 = laterDef.await((Continuation)this);
                        if (v3 == var16_3) {
                            return var16_3;
                        }
                        ** GOTO lbl152
                    }
                    case 4: {
                        var15_18 = this.Z$2;
                        var14_16 = this.Z$1;
                        var13_14 = this.Z$0;
                        var11_12 = this.I$1;
                        var10_11 = this.I$0;
                        var12_13 = this.L$8$5f790d9c;
                        (AnimeDetailUiState)this.L$7;
                        prevValue$iv = this.L$6;
                        $this$update$iv = this.L$5$5f790d9c;
                        laterDef = this.L$4$5f790d9c;
                        viewDef = this.L$3$5f790d9c;
                        watchingDef = this.L$2$5f790d9c;
                        favDef = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl152:
                        // 2 sources

                        $result = v3;
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(var12_13, null, null, null, null, null, null, null, null, var11_12 != 0, var10_11 != 0, var13_14 != false, var14_16 != false, var15_18 != false, (Boolean)$result, null, null, null, null, 246783);
                        if (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1)) ** continue;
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
                loadUserListStates.1 var2_2;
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
     * WARNING - void declaration
     */
    public final void toggleFavorite() {
        void var1_1;
        AnimeDetailUiState current = (AnimeDetailUiState)this._uiState.getValue();
        if (!current.isLoggedIn()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (AnimeDetailUiState)var1_1, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
            private /* synthetic */ AnimeDetailUiState $current;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$current = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = AnimeDetailViewModel.access$getToggleFavorite$p(this.this$0).invoke-0E7RQCE(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), this.$current.isFavorite(), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_3) {
                            return var2_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = result = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        if (Result.isSuccess-impl((Object)v0)) {
                            newState = this.$current.isFavorite() == false;
                            $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(var4_5 = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, newState != false, false, false, false, newState != false ? "A\u00f1adido a la lista de Favoritos" : "Eliminado de la lista de Favoritos", null, null, null, 244735)))) {
                            }
                        } else {
                            AnimeDetailViewModel.access$handleToggleError(this.this$0, var1_1, "favorito", this.$current.isFavorite());
                        }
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

    /*
     * WARNING - void declaration
     */
    public final void toggleWatching() {
        void var1_1;
        AnimeDetailUiState current = (AnimeDetailUiState)this._uiState.getValue();
        if (!current.isLoggedIn()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (AnimeDetailUiState)var1_1, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
            private /* synthetic */ AnimeDetailUiState $current;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$current = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = AnimeDetailViewModel.access$getToggleWatching$p(this.this$0).invoke-0E7RQCE(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), this.$current.isWatching(), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_3) {
                            return var2_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = result = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        if (Result.isSuccess-impl((Object)v0)) {
                            newState = this.$current.isWatching() == false;
                            $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(var4_5 = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, false, newState != false, false, false, newState != false ? "A\u00f1adido a la lista de Viendo" : "Eliminado de la lista de Viendo", null, null, null, 243711)))) {
                            }
                        } else {
                            AnimeDetailViewModel.access$handleToggleError(this.this$0, var1_1, "watching", this.$current.isWatching());
                        }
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

    /*
     * WARNING - void declaration
     */
    public final void toggleView() {
        void var1_1;
        AnimeDetailUiState current = (AnimeDetailUiState)this._uiState.getValue();
        if (!current.isLoggedIn()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (AnimeDetailUiState)var1_1, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
            private /* synthetic */ AnimeDetailUiState $current;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$current = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = AnimeDetailViewModel.access$getToggleView$p(this.this$0).invoke-0E7RQCE(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), this.$current.isView(), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_3) {
                            return var2_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = result = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        if (Result.isSuccess-impl((Object)v0)) {
                            newState = this.$current.isView() == false;
                            $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(var4_5 = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, false, false, newState != false, false, newState != false ? "A\u00f1adido a la lista de Finalizados" : "Eliminado de la lista de Finalizados", null, null, null, 241663)))) {
                            }
                        } else {
                            AnimeDetailViewModel.access$handleToggleError(this.this$0, var1_1, "vista", this.$current.isView());
                        }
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

    /*
     * WARNING - void declaration
     */
    public final void toggleWatchLater() {
        void var1_1;
        AnimeDetailUiState current = (AnimeDetailUiState)this._uiState.getValue();
        if (!current.isLoggedIn()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (AnimeDetailUiState)var1_1, null){
            private int label;
            private /* synthetic */ AnimeDetailViewModel this$0;
            private /* synthetic */ AnimeDetailUiState $current;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$current = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = AnimeDetailViewModel.access$getToggleWatchLater$p(this.this$0).invoke-0E7RQCE(AnimeDetailViewModel.access$getAnimeId$p(this.this$0), this.$current.isWatchLater(), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_3) {
                            return var2_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = result = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        if (Result.isSuccess-impl((Object)v0)) {
                            newState = this.$current.isWatchLater() == false;
                            $this$update$iv = AnimeDetailViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(var4_5 = (AnimeDetailUiState)(prevValue$iv = $this$update$iv.getValue()), null, null, null, null, null, null, null, null, false, false, false, false, false, newState != false, newState != false ? "A\u00f1adido a la lista de Ver Despu\u00e9s" : "Eliminado de la lista de Ver Despu\u00e9s", null, null, null, 237567)))) {
                            }
                        } else {
                            AnimeDetailViewModel.access$handleToggleError(this.this$0, var1_1, "watchlater", this.$current.isWatchLater());
                        }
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

    /*
     * Unable to fully structure code
     */
    private final void handleToggleError(Object result, String listName, boolean wasActive) {
        error = Result.exceptionOrNull-impl((Object)result);
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Warn;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            v0 = error;
            "Error toggling " + listName + ": " + (v0 != null ? v0.getMessage() : null);
        }
        if (error instanceof InvalidTokenException) {
            return;
        }
        var4_5 = wasActive != 0 ? "eliminando" : "guardando";
        fallback = "Error " + var4_5 + " " + listName;
        if (!(error instanceof ApiException)) ** GOTO lbl-1000
        wasActive = ((ApiException)error).getStatusCode();
        v1 = 500 <= wasActive ? wasActive < 600 : false;
        if (v1) {
            v2 = ApiErrorPolicyKt.sanitizeApiErrorMessage(null, ((ApiException)error).getStatusCode());
        } else if ((v2 = error) == null || (v2 = ApiErrorPolicyKt.toUserFacingMessage((Throwable)v2, (String)fallback)) == null) {
            v2 = fallback;
        }
        message = v2;
        $this$update$iv = this._uiState;
        do {
            prevValue$iv = $this$update$iv.getValue();
            fallback = (AnimeDetailUiState)prevValue$iv;
            nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState)fallback, null, null, null, null, null, null, null, null, false, false, false, false, false, false, (String)message, null, null, null, 245759);
        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var2_2));
    }

    /*
     * WARNING - void declaration
     */
    public final void clearToastMessage() {
        AnimeDetailUiState animeDetailUiState;
        void var2_2;
        MutableStateFlow<AnimeDetailUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            animeDetailUiState = (AnimeDetailUiState)prevValue$iv;
            AnimeDetailUiState nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef(animeDetailUiState, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 245759);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)animeDetailUiState));
    }

    public static final /* synthetic */ GetAnimeByIdUseCase access$getGetAnimeById$p(AnimeDetailViewModel $this) {
        return $this.getAnimeById;
    }

    public static final /* synthetic */ int access$getAnimeId$p(AnimeDetailViewModel $this) {
        return $this.animeId;
    }

    public static final /* synthetic */ MutableStateFlow access$get_uiState$p(AnimeDetailViewModel $this) {
        return $this._uiState;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$loadExtras(AnimeDetailViewModel $this, Anime anime, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.loadExtras((Anime)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ GetEpisodesForAnimeUseCase access$getGetEpisodesForAnime$p(AnimeDetailViewModel $this) {
        return $this.getEpisodesForAnime;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$loadEpisodeLanguages(AnimeDetailViewModel $this, List episodes, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.loadEpisodeLanguages((List<Episode>)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ UserListsRepository access$getUserListsRepository$p(AnimeDetailViewModel $this) {
        return $this.userListsRepository;
    }

    public static final /* synthetic */ ObserveViewedEpisodesUseCase access$getObserveViewedEpisodes$p(AnimeDetailViewModel $this) {
        return $this.observeViewedEpisodes;
    }

    public static final /* synthetic */ UnmarkEpisodeViewedUseCase access$getUnmarkEpisodeViewed$p(AnimeDetailViewModel $this) {
        return $this.unmarkEpisodeViewed;
    }

    public static final /* synthetic */ MarkEpisodeViewedUseCase access$getMarkEpisodeViewed$p(AnimeDetailViewModel $this) {
        return $this.markEpisodeViewed;
    }

    public static final /* synthetic */ GetRelatedAnimesUseCase access$getGetRelatedAnimes$p(AnimeDetailViewModel $this) {
        return $this.getRelatedAnimes;
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(AnimeDetailViewModel $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ void access$loadUserListStates(AnimeDetailViewModel $this) {
        AnimeDetailViewModel animeDetailViewModel = $this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)animeDetailViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ IsFavoriteUseCase access$isFavoriteUseCase$p(AnimeDetailViewModel $this) {
        return $this.isFavoriteUseCase;
    }

    public static final /* synthetic */ IsWatchingUseCase access$isWatchingUseCase$p(AnimeDetailViewModel $this) {
        return $this.isWatchingUseCase;
    }

    public static final /* synthetic */ IsViewUseCase access$isViewUseCase$p(AnimeDetailViewModel $this) {
        return $this.isViewUseCase;
    }

    public static final /* synthetic */ IsWatchLaterUseCase access$isWatchLaterUseCase$p(AnimeDetailViewModel $this) {
        return $this.isWatchLaterUseCase;
    }

    public static final /* synthetic */ ToggleFavoriteUseCase access$getToggleFavorite$p(AnimeDetailViewModel $this) {
        return $this.toggleFavorite;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final /* synthetic */ void access$handleToggleError(AnimeDetailViewModel $this, Object result, String listName, boolean wasActive) {
        block5: {
            var0 /* !! */  = $this;
            var1_1 = Result.exceptionOrNull-impl((Object)var1_1);
            var4_5 /* !! */  = var0 /* !! */ .log;
            var4_5 /* !! */ .getTag();
            var4_5 /* !! */  = (BaseLogger)var4_5 /* !! */ ;
            var5_6 /* !! */  = Severity.Warn;
            if (var4_5 /* !! */ .getConfig().getMinSeverity().compareTo((Enum)var5_6 /* !! */ ) <= 0) {
                v0 = var1_1;
                "Error toggling " + (String)var2_2 + ": " + (v0 != null ? v0.getMessage() : null);
            }
            if (var1_1 instanceof InvalidTokenException) break block5;
            var4_5 /* !! */  = var3_3 != 0 ? "eliminando" : "guardando";
            var2_2 = "Error " + (String)var4_5 /* !! */  + " " + (String)var2_2;
            if (!(var1_1 instanceof ApiException)) ** GOTO lbl-1000
            var3_3 = ((ApiException)var1_1).getStatusCode();
            v1 = 500 <= var3_3 ? var3_3 < 600 : false;
            if (v1) {
                v2 = ApiErrorPolicyKt.sanitizeApiErrorMessage(null, ((ApiException)var1_1).getStatusCode());
            } else if ((v2 = var1_1) == null || (v2 = ApiErrorPolicyKt.toUserFacingMessage((Throwable)v2, var2_2)) == null) {
                v2 = var2_2;
            }
            var1_1 = v2;
            var3_4 = var0 /* !! */ ._uiState;
            do {
                var5_6 /* !! */  = var3_4.getValue();
                var0 /* !! */  = (AnimeDetailUiState)var5_6 /* !! */ ;
            } while (!var3_4.compareAndSet((Object)var5_6 /* !! */ , (Object)(var0 /* !! */  = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState)var0 /* !! */ , null, null, null, null, null, null, null, null, false, false, false, false, false, false, (String)var1_1, null, null, null, 245759))));
        }
    }

    public static final /* synthetic */ ToggleWatchingUseCase access$getToggleWatching$p(AnimeDetailViewModel $this) {
        return $this.toggleWatching;
    }

    public static final /* synthetic */ ToggleViewUseCase access$getToggleView$p(AnimeDetailViewModel $this) {
        return $this.toggleView;
    }

    public static final /* synthetic */ ToggleWatchLaterUseCase access$getToggleWatchLater$p(AnimeDetailViewModel $this) {
        return $this.toggleWatchLater;
    }
}

