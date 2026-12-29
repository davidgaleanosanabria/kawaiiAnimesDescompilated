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
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AnimeDetailViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)¢\u0006\u0004\b*\u0010+J\b\u00107\u001a\u000208H\u0014J\b\u00109\u001a\u000208H\u0002J\b\u0010:\u001a\u000208H\u0002J\u001c\u0010;\u001a\u0002082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0082@¢\u0006\u0002\u0010?J\b\u0010@\u001a\u000208H\u0002J\u000e\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020-J\u0016\u0010C\u001a\u0002082\u0006\u0010D\u001a\u00020EH\u0082@¢\u0006\u0002\u0010FJ\b\u0010G\u001a\u000208H\u0002J\b\u0010H\u001a\u000208H\u0002J\u0006\u0010\u0014\u001a\u000208J\u0006\u0010\u0016\u001a\u000208J\u0006\u0010\u0018\u001a\u000208J\u0006\u0010\u001a\u001a\u000208J+\u0010I\u001a\u0002082\f\u0010J\u001a\b\u0012\u0004\u0012\u0002080K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002¢\u0006\u0002\u0010PJ\u0006\u0010Q\u001a\u000208R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020204¢\u0006\b\n\u0000\u001a\u0004\b5\u00106Ê\u0001\f\bS\u0012\b\bT\u0012\u0004\b\u0003\u0010\u0000¨\u0006R"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getLanguagesForAnime", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLanguagesForAnimeUseCase;", "getRecommendations", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecommendationsUseCase;", "getRelatedAnimes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;", "getEpisodesForAnime", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;", "getEpisodeLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "toggleFavorite", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleFavoriteUseCase;", "toggleWatching", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchingUseCase;", "toggleView", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleViewUseCase;", "toggleWatchLater", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;", "isFavoriteUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsFavoriteUseCase;", "isWatchingUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchingUseCase;", "isViewUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsViewUseCase;", "isWatchLaterUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchLaterUseCase;", "observeViewedEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;", "markEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;", "unmarkEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecommendationsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRelatedAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleFavoriteUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleViewUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsFavoriteUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchingUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsViewUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/IsWatchLaterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;)V", "animeId", "", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadAnime", "loadKeepWatching", "loadEpisodeLanguages", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadViewedEpisodes", "toggleViewed", "episodeId", "loadExtras", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeSession", "loadUserListStates", "handleToggleError", "result", "Lkotlin/Result;", "listName", "", "wasActive", "", "(Ljava/lang/Object;Ljava/lang/String;Z)V", "clearToastMessage", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n102#2,2:402\n104#2:413\n102#2,2:414\n104#2:425\n133#2,2:446\n135#2:457\n133#2,2:525\n135#2:536\n31#3,9:404\n31#3,9:416\n31#3,9:448\n31#3,9:527\n610#4:426\n559#4:427\n1425#5,2:428\n1801#5,10:430\n2199#5:440\n2200#5:442\n1811#5:443\n1227#5:444\n1428#5:445\n1364#5,2:458\n1441#5,4:460\n1820#5,3:474\n832#5:477\n862#5,2:478\n1379#5,2:480\n1408#5,4:482\n363#5,7:489\n363#5,7:496\n1801#5,10:503\n2199#5:513\n2200#5:515\n1811#5:516\n1#6:441\n1#6:514\n1#6:519\n230#7,5:464\n230#7,5:469\n230#7,3:486\n233#7,2:517\n230#7,5:520\n230#7,5:537\n230#7,5:542\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel\n*L\n93#1:402,2\n93#1:413\n102#1:414,2\n102#1:425\n145#1:446,2\n145#1:457\n355#1:525,2\n355#1:536\n93#1:404,9\n102#1:416,9\n145#1:448,9\n355#1:527,9\n139#1:426\n139#1:427\n139#1:428,2\n140#1:430,10\n140#1:440\n140#1:442\n140#1:443\n140#1:444\n139#1:445\n148#1:458,2\n148#1:460,4\n182#1:474,3\n183#1:477\n183#1:478,2\n184#1:480,2\n184#1:482,4\n190#1:489,7\n193#1:496,7\n195#1:503,10\n195#1:513\n195#1:515\n195#1:516\n140#1:441\n195#1:514\n149#1:464,5\n176#1:469,5\n186#1:486,3\n186#1:517,2\n206#1:520,5\n365#1:537,5\n372#1:542,5\n*E\n"})
public final class AnimeDetailViewModel extends ViewModel {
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadEpisodeLanguages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadEpisodeLanguages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {139}, nl = {402}, i = {0}, s = {"L$0"}, n = {"episodes"}, m = "loadEpisodeLanguages", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel", v = 2)
    static final class C03591 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C03591(Continuation<? super C03591> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AnimeDetailViewModel.this.loadEpisodeLanguages(null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadExtras$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadExtras$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {175, 179, 184, 205}, nl = {176, 182, 413, 206}, i = {0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, n = {"anime", "anime", "languages", "anime", "languages", "franchiseTimeline", "timelineIds", "relatedOnlyIds", "anime", "languages", "franchiseTimeline", "timelineIds", "relatedOnlyIds", "relatedById", "selectedGenres", "genre1", "genre2"}, m = "loadExtras", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel", v = 2)
    public static final class C03601 extends ContinuationImpl {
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
        int label;

        C03601(Continuation<? super C03601> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AnimeDetailViewModel.this.loadExtras(null, (Continuation) this);
        }
    }

    public final StateFlow<AnimeDetailUiState> getUiState() {
        return this.uiState;
    }

    public AnimeDetailViewModel(AnimeDetailKey route, GetAnimeByIdUseCase getAnimeById, GetLanguagesForAnimeUseCase getLanguagesForAnime, GetRecommendationsUseCase getRecommendations, GetRelatedAnimesUseCase getRelatedAnimes, GetEpisodesForAnimeUseCase getEpisodesForAnime, GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages, SessionManager sessionManager, UserListsRepository userListsRepository, ToggleFavoriteUseCase toggleFavorite, ToggleWatchingUseCase toggleWatching, ToggleViewUseCase toggleView, ToggleWatchLaterUseCase toggleWatchLater, IsFavoriteUseCase isFavoriteUseCase, IsWatchingUseCase isWatchingUseCase, IsViewUseCase isViewUseCase, IsWatchLaterUseCase isWatchLaterUseCase, ObserveViewedEpisodesUseCase observeViewedEpisodes, MarkEpisodeViewedUseCase markEpisodeViewed, UnmarkEpisodeViewedUseCase unmarkEpisodeViewed) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(getAnimeById, "getAnimeById");
        Intrinsics.checkNotNullParameter(getLanguagesForAnime, "getLanguagesForAnime");
        Intrinsics.checkNotNullParameter(getRecommendations, "getRecommendations");
        Intrinsics.checkNotNullParameter(getRelatedAnimes, "getRelatedAnimes");
        Intrinsics.checkNotNullParameter(getEpisodesForAnime, "getEpisodesForAnime");
        Intrinsics.checkNotNullParameter(getEpisodeLanguages, "getEpisodeLanguages");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(userListsRepository, "userListsRepository");
        Intrinsics.checkNotNullParameter(toggleFavorite, "toggleFavorite");
        Intrinsics.checkNotNullParameter(toggleWatching, "toggleWatching");
        Intrinsics.checkNotNullParameter(toggleView, "toggleView");
        Intrinsics.checkNotNullParameter(toggleWatchLater, "toggleWatchLater");
        Intrinsics.checkNotNullParameter(isFavoriteUseCase, "isFavoriteUseCase");
        Intrinsics.checkNotNullParameter(isWatchingUseCase, "isWatchingUseCase");
        Intrinsics.checkNotNullParameter(isViewUseCase, "isViewUseCase");
        Intrinsics.checkNotNullParameter(isWatchLaterUseCase, "isWatchLaterUseCase");
        Intrinsics.checkNotNullParameter(observeViewedEpisodes, "observeViewedEpisodes");
        Intrinsics.checkNotNullParameter(markEpisodeViewed, "markEpisodeViewed");
        Intrinsics.checkNotNullParameter(unmarkEpisodeViewed, "unmarkEpisodeViewed");
        this.route = route;
        this.getAnimeById = getAnimeById;
        this.getLanguagesForAnime = getLanguagesForAnime;
        this.getRecommendations = getRecommendations;
        this.getRelatedAnimes = getRelatedAnimes;
        this.getEpisodesForAnime = getEpisodesForAnime;
        this.getEpisodeLanguages = getEpisodeLanguages;
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.toggleFavorite = toggleFavorite;
        this.toggleWatching = toggleWatching;
        this.toggleView = toggleView;
        this.toggleWatchLater = toggleWatchLater;
        this.isFavoriteUseCase = isFavoriteUseCase;
        this.isWatchingUseCase = isWatchingUseCase;
        this.isViewUseCase = isViewUseCase;
        this.isWatchLaterUseCase = isWatchLaterUseCase;
        this.observeViewedEpisodes = observeViewedEpisodes;
        this.markEpisodeViewed = markEpisodeViewed;
        this.unmarkEpisodeViewed = unmarkEpisodeViewed;
        this.animeId = this.route.getAnimeId();
        this.log = Logger.Companion.withTag("AnimeDetail");
        this._uiState = StateFlowKt.MutableStateFlow(new AnimeDetailUiState(null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262143));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ CREATED — route=" + this.route + " (animeId=" + this.animeId + ")";
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03641(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03611(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03631(null), 3, (Object) null);
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "❌ DESTROYED — route=" + this.route + " (animeId=" + this.animeId + ")";
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {109}, nl = {117}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;"})
        @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {112}, nl = {114}, i = {0}, s = {"L$0"}, n = {"anime"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n230#2,5:407\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$1$1\n*L\n111#1:402,5\n114#1:407,5\n*E\n"})
        static final class C00161 extends SuspendLambda implements Function2<Anime, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AnimeDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00161(AnimeDetailViewModel $receiver, Continuation<? super C00161> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00161 = new C00161(this.this$0, continuation);
                c00161.L$0 = value;
                return c00161;
            }

            private Object invoke(Anime p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                Object prevValue$iv2;
                Object nextValue$iv2;
                Anime anime = (Anime) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (anime != null) {
                            MutableStateFlow $this$update$iv = this.this$0._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv.getValue();
                                nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv2, anime, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 261886);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(anime);
                            this.label = 1;
                            if (this.this$0.loadExtras(anime, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            MutableStateFlow $this$update$iv2 = this.this$0._uiState;
                            do {
                                prevValue$iv = $this$update$iv2.getValue();
                                nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 261887);
                            } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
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
                return create((Anime) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(AnimeDetailViewModel.this.getAnimeById.invoke(AnimeDetailViewModel.this.animeId), new C00161(AnimeDetailViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    private final void loadAnime() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {120}, nl = {124}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;"})
        @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {122}, nl = {123}, i = {0}, s = {"L$0"}, n = {"episodes"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadAnime$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$2$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadAnime$2$1\n*L\n121#1:402,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends Episode>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AnimeDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AnimeDetailViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = value;
                return anonymousClass1;
            }

            private Object invoke(List<Episode> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                List episodes = (List) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MutableStateFlow $this$update$iv = this.this$0._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, episodes, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262139);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episodes);
                        this.label = 1;
                        if (this.this$0.loadEpisodeLanguages(episodes, (Continuation) this) == coroutine_suspended) {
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
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(AnimeDetailViewModel.this.getEpisodesForAnime.invoke(AnimeDetailViewModel.this.animeId), new AnonymousClass1(AnimeDetailViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadKeepWatching$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadKeepWatching$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {130}, nl = {133}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadKeepWatching$1", v = 2)
    static final class C03611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03611(Continuation<? super C03611> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03611(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadKeepWatching$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadKeepWatching$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;"})
        @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadKeepWatching$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadKeepWatching$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadKeepWatching$1$1\n*L\n131#1:402,5\n*E\n"})
        static final class C00171 extends SuspendLambda implements Function2<WatchProgress, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AnimeDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00171(AnimeDetailViewModel $receiver, Continuation<? super C00171> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00171 = new C00171(this.this$0, continuation);
                c00171.L$0 = value;
                return c00171;
            }

            private Object invoke(WatchProgress p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                WatchProgress progress = (WatchProgress) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, progress, null, null, 229375);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((WatchProgress) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(AnimeDetailViewModel.this.userListsRepository.observeProgressForAnime(AnimeDetailViewModel.this.animeId), new C00171(AnimeDetailViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    private final void loadKeepWatching() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03611(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v73, types: [boolean] */
    public final Object loadEpisodeLanguages(List<Episode> list, Continuation<? super Unit> continuation) {
        C03591 c03591;
        Map mapEmptyMap;
        Object prevValue$iv;
        Object nextValue$iv;
        Object objInvoke$7899b44e;
        if (continuation instanceof C03591) {
            C03591 c03592 = (C03591) continuation;
            c03591 = c03592;
            if ((c03592.label & Integer.MIN_VALUE) != 0) {
                c03591.label -= Integer.MIN_VALUE;
            } else {
                c03591 = new C03591(continuation);
            }
        } else {
            c03591 = new C03591(continuation);
        }
        Object $result = c03591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? HasNext = c03591.label;
        try {
            switch (HasNext) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguagesForAnimeUseCase = this.getEpisodeLanguages;
                    int i = this.animeId;
                    C03591 c03593 = c03591;
                    c03593.L$0 = list;
                    c03591.label = 1;
                    objInvoke$7899b44e = getEpisodeLanguagesForAnimeUseCase.invoke$7899b44e(i, c03593);
                    if (objInvoke$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    list = (List) c03591.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke$7899b44e = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map $this$mapValues$iv = (Map) objInvoke$7899b44e;
            Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
            Iterator it = $this$associateByTo$iv$iv$iv.iterator();
            while (true) {
                HasNext = it.hasNext();
                if (HasNext == 0) {
                    mapEmptyMap = destination$iv$iv;
                    Map byNumber = mapEmptyMap;
                    Iterable $this$associate$iv = list;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                    Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv : $this$associate$iv) {
                        Episode it2 = (Episode) element$iv$iv;
                        Integer numBoxInt = Boxing.boxInt(it2.getId());
                        List listEmptyList = (List) byNumber.get(Boxing.boxInt(it2.getNumber()));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        Pair pair = TuplesKt.to(numBoxInt, listEmptyList);
                        destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
                    }
                    MutableStateFlow<AnimeDetailUiState> mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, destination$iv$iv2, null, 196607);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                }
                Object element$iv$iv$iv = it.next();
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                Iterable<String> $this$mapNotNullTo$iv$iv = (List) ((Map.Entry) element$iv$iv$iv).getValue();
                Collection destination$iv$iv3 = new ArrayList();
                for (String it3 : $this$mapNotNullTo$iv$iv) {
                    AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                    AnimeLanguage animeLanguageFromCode = AnimeLanguage.Companion.fromCode(it3);
                    if (animeLanguageFromCode != null) {
                        destination$iv$iv3.add(animeLanguageFromCode);
                    }
                }
                destination$iv$iv.put(key, CollectionsKt.sortedWith((List) destination$iv$iv3, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadEpisodeLanguages$lambda$0$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        AnimeLanguage it4 = (AnimeLanguage) t2;
                        return ComparisonsKt.compareValues(((AnimeLanguage) t).getCode(), it4.getCode());
                    }
                }));
            }
        } catch (CancellationException e) {
            throw HasNext;
        } catch (Exception error) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            mapEmptyMap = MapsKt.emptyMap();
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadViewedEpisodes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadViewedEpisodes$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {155}, nl = {158}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadViewedEpisodes$1", v = 2)
    static final class C03631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03631(Continuation<? super C03631> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03631(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadViewedEpisodes$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadViewedEpisodes$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "viewedIds", "", ""})
        @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadViewedEpisodes$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadViewedEpisodes$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadViewedEpisodes$1$1\n*L\n156#1:402,5\n*E\n"})
        static final class C00181 extends SuspendLambda implements Function2<List<? extends Integer>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AnimeDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00181(AnimeDetailViewModel $receiver, Continuation<? super C00181> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00181 = new C00181(this.this$0, continuation);
                c00181.L$0 = value;
                return c00181;
            }

            private Object invoke(List<Integer> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                List viewedIds = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, CollectionsKt.toSet(viewedIds), 131071);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(AnimeDetailViewModel.this.observeViewedEpisodes.invoke(AnimeDetailViewModel.this.animeId), new C00181(AnimeDetailViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    private final void loadViewedEpisodes() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03631(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleViewed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleViewed$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {166, 168}, nl = {168, 170}, i = {0, 1}, s = {"Z$0", "Z$0"}, n = {"isViewed", "isViewed"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleViewed$1", v = 2)
    static final class C03671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private boolean Z$0;
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03671(int $episodeId, Continuation<? super C03671> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03671(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    boolean isViewed = ((AnimeDetailUiState) AnimeDetailViewModel.this._uiState.getValue()).getViewedEpisodeIds().contains(Boxing.boxInt(this.$episodeId));
                    if (isViewed) {
                        this.Z$0 = isViewed;
                        this.label = 1;
                        if (AnimeDetailViewModel.this.unmarkEpisodeViewed.invoke(this.$episodeId, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.Z$0 = isViewed;
                        this.label = 2;
                        if (AnimeDetailViewModel.this.markEpisodeViewed.invoke(this.$episodeId, AnimeDetailViewModel.this.animeId, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                case 1:
                    boolean z = this.Z$0;
                    ResultKt.throwOnFailure($result);
                    break;
                case 2:
                    boolean z2 = this.Z$0;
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

    public final void toggleViewed(int episodeId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03671(episodeId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$observeSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$observeSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {222}, nl = {237}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$observeSession$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$observeSession$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,401:1\n49#2:402\n51#2:406\n45#3:403\n49#3:405\n105#4:404\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$observeSession$1\n*L\n220#1:402\n220#1:406\n220#1:403\n220#1:405\n220#1:404\n*E\n"})
    static final class C03641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03641(Continuation<? super C03641> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03641(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow $this$unsafeTransform$iv$iv = AnimeDetailViewModel.this.sessionManager.getSessionState();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new AnimeDetailViewModel$observeSession$1$invokeSuspend$$inlined$map$1($this$unsafeTransform$iv$iv));
                    final AnimeDetailViewModel animeDetailViewModel = AnimeDetailViewModel.this;
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel.observeSession.1.2
                        private Object emit$6d3773ff$7191fab0(boolean loggedIn) {
                            Object prevValue$iv;
                            Object nextValue$iv;
                            Object prevValue$iv2;
                            Object nextValue$iv2;
                            MutableStateFlow $this$update$iv = animeDetailViewModel._uiState;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, loggedIn, false, false, false, false, null, null, null, null, 261631);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            if (!loggedIn) {
                                MutableStateFlow $this$update$iv2 = animeDetailViewModel._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv2, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 246783);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            } else {
                                AnimeDetailViewModel.access$loadUserListStates(animeDetailViewModel);
                            }
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            Object value2;
                            Object value3;
                            boolean zBooleanValue = ((Boolean) value).booleanValue();
                            MutableStateFlow mutableStateFlow = animeDetailViewModel._uiState;
                            do {
                                value2 = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value2, AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) value2, null, null, null, null, null, null, null, null, false, zBooleanValue, false, false, false, false, null, null, null, null, 261631)));
                            if (!zBooleanValue) {
                                MutableStateFlow mutableStateFlow2 = animeDetailViewModel._uiState;
                                do {
                                    value3 = mutableStateFlow2.getValue();
                                } while (!mutableStateFlow2.compareAndSet(value3, AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) value3, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 246783)));
                            } else {
                                AnimeDetailViewModel.access$loadUserListStates(animeDetailViewModel);
                            }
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

    private final void observeSession() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03641(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadUserListStates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadUserListStates$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {250, 251, 252, 253}, nl = {251, 252, 253, 249}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, n = {"$this$launch", "favDef", "watchingDef", "viewDef", "laterDef", "$this$update$iv", "prevValue$iv", "it", "$this$launch", "favDef", "watchingDef", "viewDef", "laterDef", "$this$update$iv", "prevValue$iv", "it", "$this$launch", "favDef", "watchingDef", "viewDef", "laterDef", "$this$update$iv", "prevValue$iv", "it", "$this$launch", "favDef", "watchingDef", "viewDef", "laterDef", "$this$update$iv", "prevValue$iv", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadUserListStates$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadUserListStates$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadUserListStates$1\n*L\n248#1:402,5\n*E\n"})
    static final class C03621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        C03621(Continuation<? super C03621> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c03621 = AnimeDetailViewModel.this.new C03621(continuation);
            c03621.L$0 = value;
            return c03621;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:17:0x02c0  */
        /* JADX WARN: Code duplicated, block: B:22:0x03af  */
        /* JADX WARN: Code duplicated, block: B:27:0x0428  */
        /* JADX WARN: Code duplicated, block: B:28:0x042c  */
        /* JADX WARN: Code duplicated, block: B:31:0x0432  */
        /* JADX WARN: Code duplicated, block: B:32:0x0436  */
        /* JADX WARN: Code duplicated, block: B:35:0x043c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0440  */
        /* JADX WARN: Code duplicated, block: B:39:0x0446  */
        /* JADX WARN: Code duplicated, block: B:40:0x044a  */
        /* JADX WARN: Code duplicated, block: B:43:0x0450  */
        /* JADX WARN: Code duplicated, block: B:44:0x0454  */
        /* JADX WARN: Code duplicated, block: B:47:0x0473  */
        /* JADX WARN: Code duplicated, block: B:7:0x0112  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0470 -> B:5:0x00a4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:47:0x0473
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 1153
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel.C03621.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void loadUserListStates() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03621(null), 3, (Object) null);
    }

    public final void toggleFavorite() {
        AnimeDetailUiState current = (AnimeDetailUiState) this._uiState.getValue();
        if (current.isLoggedIn()) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03651(current, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleFavorite$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleFavorite$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {266}, nl = {267}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleFavorite$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleFavorite$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleFavorite$1\n*L\n269#1:402,5\n*E\n"})
    static final class C03651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AnimeDetailUiState $current;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03651(AnimeDetailUiState $current, Continuation<? super C03651> continuation) {
            super(2, continuation);
            this.$current = $current;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03651(this.$current, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM723invoke0E7RQCE;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM723invoke0E7RQCE = AnimeDetailViewModel.this.toggleFavorite.m723invoke0E7RQCE(AnimeDetailViewModel.this.animeId, this.$current.isFavorite(), (Continuation) this);
                    if (objM723invoke0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM723invoke0E7RQCE = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM723invoke0E7RQCE;
            if (!Result.isSuccess-impl(objM723invoke0E7RQCE)) {
                AnimeDetailViewModel.access$handleToggleError(AnimeDetailViewModel.this, obj, "favorito", this.$current.isFavorite());
            } else {
                boolean newState = !this.$current.isFavorite();
                MutableStateFlow $this$update$iv = AnimeDetailViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, newState, false, false, false, newState ? "Añadido a la lista de Favoritos" : "Eliminado de la lista de Favoritos", null, null, null, 244735);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void toggleWatching() {
        AnimeDetailUiState current = (AnimeDetailUiState) this._uiState.getValue();
        if (current.isLoggedIn()) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03691(current, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleWatching$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatching$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {287}, nl = {288}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleWatching$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatching$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatching$1\n*L\n290#1:402,5\n*E\n"})
    static final class C03691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AnimeDetailUiState $current;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03691(AnimeDetailUiState $current, Continuation<? super C03691> continuation) {
            super(2, continuation);
            this.$current = $current;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03691(this.$current, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM729invoke0E7RQCE;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM729invoke0E7RQCE = AnimeDetailViewModel.this.toggleWatching.m729invoke0E7RQCE(AnimeDetailViewModel.this.animeId, this.$current.isWatching(), (Continuation) this);
                    if (objM729invoke0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM729invoke0E7RQCE = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM729invoke0E7RQCE;
            if (!Result.isSuccess-impl(objM729invoke0E7RQCE)) {
                AnimeDetailViewModel.access$handleToggleError(AnimeDetailViewModel.this, obj, "watching", this.$current.isWatching());
            } else {
                boolean newState = !this.$current.isWatching();
                MutableStateFlow $this$update$iv = AnimeDetailViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, newState, false, false, newState ? "Añadido a la lista de Viendo" : "Eliminado de la lista de Viendo", null, null, null, 243711);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void toggleView() {
        AnimeDetailUiState current = (AnimeDetailUiState) this._uiState.getValue();
        if (current.isLoggedIn()) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03661(current, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleView$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {308}, nl = {309}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleView$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleView$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleView$1\n*L\n311#1:402,5\n*E\n"})
    static final class C03661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AnimeDetailUiState $current;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03661(AnimeDetailUiState $current, Continuation<? super C03661> continuation) {
            super(2, continuation);
            this.$current = $current;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03661(this.$current, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM725invoke0E7RQCE;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM725invoke0E7RQCE = AnimeDetailViewModel.this.toggleView.m725invoke0E7RQCE(AnimeDetailViewModel.this.animeId, this.$current.isView(), (Continuation) this);
                    if (objM725invoke0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM725invoke0E7RQCE = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM725invoke0E7RQCE;
            if (!Result.isSuccess-impl(objM725invoke0E7RQCE)) {
                AnimeDetailViewModel.access$handleToggleError(AnimeDetailViewModel.this, obj, "vista", this.$current.isView());
            } else {
                boolean newState = !this.$current.isView();
                MutableStateFlow $this$update$iv = AnimeDetailViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, newState, false, newState ? "Añadido a la lista de Finalizados" : "Eliminado de la lista de Finalizados", null, null, null, 241663);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void toggleWatchLater() {
        AnimeDetailUiState current = (AnimeDetailUiState) this._uiState.getValue();
        if (current.isLoggedIn()) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03681(current, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleWatchLater$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeDetailViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatchLater$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeDetailViewModel.kt", l = {329}, nl = {330}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$toggleWatchLater$1", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatchLater$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,401:1\n230#2,5:402\n*S KotlinDebug\n*F\n+ 1 AnimeDetailViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$toggleWatchLater$1\n*L\n332#1:402,5\n*E\n"})
    static final class C03681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AnimeDetailUiState $current;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03681(AnimeDetailUiState $current, Continuation<? super C03681> continuation) {
            super(2, continuation);
            this.$current = $current;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeDetailViewModel.this.new C03681(this.$current, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM727invoke0E7RQCE;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM727invoke0E7RQCE = AnimeDetailViewModel.this.toggleWatchLater.m727invoke0E7RQCE(AnimeDetailViewModel.this.animeId, this.$current.isWatchLater(), (Continuation) this);
                    if (objM727invoke0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM727invoke0E7RQCE = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM727invoke0E7RQCE;
            if (!Result.isSuccess-impl(objM727invoke0E7RQCE)) {
                AnimeDetailViewModel.access$handleToggleError(AnimeDetailViewModel.this, obj, "watchlater", this.$current.isWatchLater());
            } else {
                boolean newState = !this.$current.isWatchLater();
                MutableStateFlow $this$update$iv = AnimeDetailViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, newState, newState ? "Añadido a la lista de Ver Después" : "Eliminado de la lista de Ver Después", null, null, null, 237567);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    private final void handleToggleError(Object result, String listName, boolean wasActive) {
        String userFacingMessage;
        Object prevValue$iv;
        Object nextValue$iv;
        Throwable error = Result.exceptionOrNull-impl(result);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
            String str = "Error toggling " + listName + ": " + (error != null ? error.getMessage() : null);
        }
        if (error instanceof InvalidTokenException) {
            return;
        }
        String fallback = "Error " + (wasActive ? "eliminando" : "guardando") + " " + listName;
        if (error instanceof ApiException) {
            int statusCode = ((ApiException) error).getStatusCode();
            boolean z = 500 <= statusCode && statusCode < 600;
            if (z) {
                userFacingMessage = ApiErrorPolicyKt.sanitizeApiErrorMessage(null, ((ApiException) error).getStatusCode());
            } else if (error != null) {
                userFacingMessage = ApiErrorPolicyKt.toUserFacingMessage(error, fallback);
                if (userFacingMessage == null) {
                    userFacingMessage = fallback;
                }
            } else {
                userFacingMessage = fallback;
            }
        } else if (error != null) {
            userFacingMessage = ApiErrorPolicyKt.toUserFacingMessage(error, fallback);
            if (userFacingMessage == null) {
                userFacingMessage = fallback;
            }
        } else {
            userFacingMessage = fallback;
        }
        String message = userFacingMessage;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, message, null, null, null, 245759);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void clearToastMessage() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 245759);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x032d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x03ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0115  */
    /* JADX WARN: Code duplicated, block: B:26:0x015d A[LOOP:1: B:24:0x0153->B:26:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x022e  */
    /* JADX WARN: Code duplicated, block: B:41:0x02a1 A[LOOP:3: B:39:0x0297->B:41:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0300  */
    /* JADX WARN: Code duplicated, block: B:48:0x031a  */
    /* JADX WARN: Code duplicated, block: B:49:0x031e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0327 A[LOOP:5: B:44:0x02f6->B:52:0x0327, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x035a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0374  */
    /* JADX WARN: Code duplicated, block: B:60:0x0378  */
    /* JADX WARN: Code duplicated, block: B:63:0x0381 A[LOOP:6: B:55:0x0350->B:63:0x0381, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0441  */
    /* JADX WARN: Code duplicated, block: B:77:0x0445  */
    /* JADX WARN: Code duplicated, block: B:79:0x0449  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:81:0x0474  */
    /* JADX WARN: Code duplicated, block: B:82:0x0478  */
    /* JADX WARN: Code duplicated, block: B:84:0x047c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0487  */
    /* JADX WARN: Code duplicated, block: B:88:0x0505  */
    public final Object loadExtras(Anime anime, Continuation<? super Unit> continuation) {
        C03601 c03601;
        Object recommendations;
        List<Integer> list;
        Set timelineIds;
        List franchiseTimeline;
        List languages;
        Object objInvoke;
        Object objBuildFranchiseTimeline;
        Object objInvoke$7899b44e;
        List recs;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow;
        Object prevValue$iv;
        Object nextValue$iv;
        Map destination$iv$iv;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow2;
        Object prevValue$iv2;
        int index$iv;
        Iterator it;
        int i;
        int index$iv2;
        Iterator it2;
        int i2;
        Collection destination$iv$iv2;
        Iterator it3;
        Object nextValue$iv2;
        boolean z;
        List selectedGenres;
        String genre1;
        boolean z2;
        Object obj;
        Anime anime2;
        boolean z3;
        boolean z4;
        Collection destination$iv;
        Collection destination$iv$iv3;
        int p0;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow3;
        Object prevValue$iv3;
        Object nextValue$iv3;
        if (continuation instanceof C03601) {
            C03601 c03602 = (C03601) continuation;
            c03601 = c03602;
            if ((c03602.label & Integer.MIN_VALUE) != 0) {
                c03601.label -= Integer.MIN_VALUE;
            } else {
                c03601 = new C03601(continuation);
            }
        } else {
            c03601 = new C03601(continuation);
        }
        Object $result = c03601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03601.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                GetLanguagesForAnimeUseCase getLanguagesForAnimeUseCase = this.getLanguagesForAnime;
                int id = anime.getId();
                C03601 c03603 = c03601;
                c03603.L$0 = anime;
                c03601.label = 1;
                objInvoke$7899b44e = getLanguagesForAnimeUseCase.invoke$7899b44e(id, c03603);
                if (objInvoke$7899b44e == coroutine_suspended) {
                    return coroutine_suspended;
                }
                languages = (List) objInvoke$7899b44e;
                mutableStateFlow3 = this._uiState;
                do {
                    prevValue$iv3 = mutableStateFlow3.getValue();
                    nextValue$iv3 = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv3, null, languages, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262141);
                } while (!mutableStateFlow3.compareAndSet(prevValue$iv3, nextValue$iv3));
                c03601.L$0 = anime;
                c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                c03601.label = 2;
                objBuildFranchiseTimeline = FranchiseTimelineKt.buildFranchiseTimeline(anime, 50, new AnimeDetailViewModel$loadExtras$franchiseTimeline$1(this, null), c03601);
                if (objBuildFranchiseTimeline == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List list2 = (List) objBuildFranchiseTimeline;
                franchiseTimeline = list2;
                List $this$mapTo$iv = list2;
                destination$iv = (Set) new LinkedHashSet();
                for (Object item$iv : $this$mapTo$iv) {
                    Anime p1 = (Anime) item$iv;
                    destination$iv.add(Boxing.boxInt(p1.getId()));
                }
                timelineIds = (Set) destination$iv;
                Iterable $this$filterNotTo$iv$iv = CollectionsKt.distinct(anime.getRelatedIds());
                destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                    p0 = ((Number) element$iv$iv).intValue();
                    if (!timelineIds.contains(Boxing.boxInt(p0))) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                }
                list = (List) destination$iv$iv3;
                GetRelatedAnimesUseCase getRelatedAnimesUseCase = this.getRelatedAnimes;
                C03601 c03604 = c03601;
                c03604.L$0 = anime;
                c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                c03601.L$2 = franchiseTimeline;
                c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                c03601.L$4 = list;
                c03601.label = 3;
                objInvoke = getRelatedAnimesUseCase.invoke(list, c03604);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Iterable $this$associateBy$iv = (Iterable) objInvoke;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv2 : $this$associateBy$iv) {
                    Anime p2 = (Anime) element$iv$iv2;
                    destination$iv$iv.put(Boxing.boxInt(p2.getId()), element$iv$iv2);
                }
                mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv2 = mutableStateFlow2.getValue();
                    AnimeDetailUiState it4 = (AnimeDetailUiState) prevValue$iv2;
                    List $this$indexOfFirst$iv = franchiseTimeline;
                    index$iv = 0;
                    it = $this$indexOfFirst$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Anime) it.next()).getId() == anime.getId()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                i = index$iv;
                            } else {
                                index$iv++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    Anime anime3 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv, i - 1);
                    List $this$indexOfFirst$iv2 = franchiseTimeline;
                    index$iv2 = 0;
                    it2 = $this$indexOfFirst$iv2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Anime) it2.next()).getId() == anime.getId()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i2 = index$iv2;
                            } else {
                                index$iv2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    Anime anime4 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv2, i2 + 1);
                    Iterable $this$mapNotNullTo$iv$iv = list;
                    destination$iv$iv2 = new ArrayList();
                    it3 = $this$mapNotNullTo$iv$iv.iterator();
                    while (it3.hasNext()) {
                        int p3 = ((Number) it3.next()).intValue();
                        anime2 = (Anime) destination$iv$iv.get(Boxing.boxInt(p3));
                        if (anime2 != null) {
                            destination$iv$iv2.add(anime2);
                        }
                    }
                    nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(it4, null, null, null, anime3, anime4, franchiseTimeline, (List) destination$iv$iv2, null, false, false, false, false, false, false, null, null, null, null, 262023);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                if (anime.getGenres().isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    selectedGenres = CollectionsKt.take(CollectionsKt.shuffled(anime.getGenres()), 2);
                    genre1 = (String) CollectionsKt.first(selectedGenres);
                    if (1 < selectedGenres.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        obj = selectedGenres.get(1);
                    } else {
                        obj = genre1;
                    }
                    String genre2 = (String) obj;
                    GetRecommendationsUseCase getRecommendationsUseCase = this.getRecommendations;
                    c03601.L$0 = SpillingKt.nullOutSpilledVariable(anime);
                    c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                    c03601.L$2 = SpillingKt.nullOutSpilledVariable(franchiseTimeline);
                    c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                    c03601.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    c03601.L$5 = SpillingKt.nullOutSpilledVariable(destination$iv$iv);
                    c03601.L$6 = SpillingKt.nullOutSpilledVariable(selectedGenres);
                    c03601.L$7 = SpillingKt.nullOutSpilledVariable(genre1);
                    c03601.L$8 = SpillingKt.nullOutSpilledVariable(genre2);
                    c03601.label = 4;
                    recommendations = getRecommendationsUseCase.repository.getRecommendations(anime.getId(), genre1, genre2, 10, c03601);
                    if (recommendations == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    recs = (List) recommendations;
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 1:
                anime = (Anime) c03601.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke$7899b44e = $result;
                languages = (List) objInvoke$7899b44e;
                mutableStateFlow3 = this._uiState;
                do {
                    prevValue$iv3 = mutableStateFlow3.getValue();
                    nextValue$iv3 = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv3, null, languages, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, 262141);
                } while (!mutableStateFlow3.compareAndSet(prevValue$iv3, nextValue$iv3));
                c03601.L$0 = anime;
                c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                c03601.label = 2;
                objBuildFranchiseTimeline = FranchiseTimelineKt.buildFranchiseTimeline(anime, 50, new AnimeDetailViewModel$loadExtras$franchiseTimeline$1(this, null), c03601);
                if (objBuildFranchiseTimeline == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List list3 = (List) objBuildFranchiseTimeline;
                franchiseTimeline = list3;
                List $this$mapTo$iv2 = list3;
                destination$iv = (Set) new LinkedHashSet();
                while (r0.hasNext()) {
                    Anime p4 = (Anime) item$iv;
                    destination$iv.add(Boxing.boxInt(p4.getId()));
                }
                timelineIds = (Set) destination$iv;
                Iterable $this$filterNotTo$iv$iv2 = CollectionsKt.distinct(anime.getRelatedIds());
                destination$iv$iv3 = new ArrayList();
                while (r0.hasNext()) {
                    p0 = ((Number) element$iv$iv).intValue();
                    if (!timelineIds.contains(Boxing.boxInt(p0))) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                }
                list = (List) destination$iv$iv3;
                GetRelatedAnimesUseCase getRelatedAnimesUseCase2 = this.getRelatedAnimes;
                C03601 c03605 = c03601;
                c03605.L$0 = anime;
                c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                c03601.L$2 = franchiseTimeline;
                c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                c03601.L$4 = list;
                c03601.label = 3;
                objInvoke = getRelatedAnimesUseCase2.invoke(list, c03605);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Iterable $this$associateBy$iv2 = (Iterable) objInvoke;
                int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv2);
                while (r0.hasNext()) {
                    Anime p5 = (Anime) element$iv$iv2;
                    destination$iv$iv.put(Boxing.boxInt(p5.getId()), element$iv$iv2);
                }
                mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv2 = mutableStateFlow2.getValue();
                    AnimeDetailUiState it5 = (AnimeDetailUiState) prevValue$iv2;
                    List $this$indexOfFirst$iv3 = franchiseTimeline;
                    index$iv = 0;
                    it = $this$indexOfFirst$iv3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Anime) it.next()).getId() == anime.getId()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                i = index$iv;
                            } else {
                                index$iv++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    Anime anime5 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv3, i - 1);
                    List $this$indexOfFirst$iv4 = franchiseTimeline;
                    index$iv2 = 0;
                    it2 = $this$indexOfFirst$iv4.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Anime) it2.next()).getId() == anime.getId()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i2 = index$iv2;
                            } else {
                                index$iv2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    Anime anime6 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv4, i2 + 1);
                    Iterable $this$mapNotNullTo$iv$iv2 = list;
                    destination$iv$iv2 = new ArrayList();
                    it3 = $this$mapNotNullTo$iv$iv2.iterator();
                    while (it3.hasNext()) {
                        int p6 = ((Number) it3.next()).intValue();
                        anime2 = (Anime) destination$iv$iv.get(Boxing.boxInt(p6));
                        if (anime2 != null) {
                            destination$iv$iv2.add(anime2);
                        }
                    }
                    nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(it5, null, null, null, anime5, anime6, franchiseTimeline, (List) destination$iv$iv2, null, false, false, false, false, false, false, null, null, null, null, 262023);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                if (anime.getGenres().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    selectedGenres = CollectionsKt.take(CollectionsKt.shuffled(anime.getGenres()), 2);
                    genre1 = (String) CollectionsKt.first(selectedGenres);
                    if (1 < selectedGenres.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        obj = selectedGenres.get(1);
                    } else {
                        obj = genre1;
                    }
                    String genre3 = (String) obj;
                    GetRecommendationsUseCase getRecommendationsUseCase2 = this.getRecommendations;
                    c03601.L$0 = SpillingKt.nullOutSpilledVariable(anime);
                    c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                    c03601.L$2 = SpillingKt.nullOutSpilledVariable(franchiseTimeline);
                    c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                    c03601.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    c03601.L$5 = SpillingKt.nullOutSpilledVariable(destination$iv$iv);
                    c03601.L$6 = SpillingKt.nullOutSpilledVariable(selectedGenres);
                    c03601.L$7 = SpillingKt.nullOutSpilledVariable(genre1);
                    c03601.L$8 = SpillingKt.nullOutSpilledVariable(genre3);
                    c03601.label = 4;
                    recommendations = getRecommendationsUseCase2.repository.getRecommendations(anime.getId(), genre1, genre3, 10, c03601);
                    if (recommendations == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    recs = (List) recommendations;
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 2:
                languages = (List) c03601.L$1;
                anime = (Anime) c03601.L$0;
                ResultKt.throwOnFailure($result);
                objBuildFranchiseTimeline = $result;
                List list4 = (List) objBuildFranchiseTimeline;
                franchiseTimeline = list4;
                List $this$mapTo$iv3 = list4;
                destination$iv = (Set) new LinkedHashSet();
                while (r0.hasNext()) {
                    Anime p7 = (Anime) item$iv;
                    destination$iv.add(Boxing.boxInt(p7.getId()));
                }
                timelineIds = (Set) destination$iv;
                Iterable $this$filterNotTo$iv$iv3 = CollectionsKt.distinct(anime.getRelatedIds());
                destination$iv$iv3 = new ArrayList();
                while (r0.hasNext()) {
                    p0 = ((Number) element$iv$iv).intValue();
                    if (!timelineIds.contains(Boxing.boxInt(p0))) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                }
                list = (List) destination$iv$iv3;
                GetRelatedAnimesUseCase getRelatedAnimesUseCase3 = this.getRelatedAnimes;
                C03601 c03606 = c03601;
                c03606.L$0 = anime;
                c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                c03601.L$2 = franchiseTimeline;
                c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                c03601.L$4 = list;
                c03601.label = 3;
                objInvoke = getRelatedAnimesUseCase3.invoke(list, c03606);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Iterable $this$associateBy$iv3 = (Iterable) objInvoke;
                int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv3);
                while (r0.hasNext()) {
                    Anime p8 = (Anime) element$iv$iv2;
                    destination$iv$iv.put(Boxing.boxInt(p8.getId()), element$iv$iv2);
                }
                mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv2 = mutableStateFlow2.getValue();
                    AnimeDetailUiState it6 = (AnimeDetailUiState) prevValue$iv2;
                    List $this$indexOfFirst$iv5 = franchiseTimeline;
                    index$iv = 0;
                    it = $this$indexOfFirst$iv5.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Anime) it.next()).getId() == anime.getId()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                i = index$iv;
                            } else {
                                index$iv++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    Anime anime7 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv5, i - 1);
                    List $this$indexOfFirst$iv6 = franchiseTimeline;
                    index$iv2 = 0;
                    it2 = $this$indexOfFirst$iv6.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Anime) it2.next()).getId() == anime.getId()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i2 = index$iv2;
                            } else {
                                index$iv2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    Anime anime8 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv6, i2 + 1);
                    Iterable $this$mapNotNullTo$iv$iv3 = list;
                    destination$iv$iv2 = new ArrayList();
                    it3 = $this$mapNotNullTo$iv$iv3.iterator();
                    while (it3.hasNext()) {
                        int p9 = ((Number) it3.next()).intValue();
                        anime2 = (Anime) destination$iv$iv.get(Boxing.boxInt(p9));
                        if (anime2 != null) {
                            destination$iv$iv2.add(anime2);
                        }
                    }
                    nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(it6, null, null, null, anime7, anime8, franchiseTimeline, (List) destination$iv$iv2, null, false, false, false, false, false, false, null, null, null, null, 262023);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                if (anime.getGenres().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    selectedGenres = CollectionsKt.take(CollectionsKt.shuffled(anime.getGenres()), 2);
                    genre1 = (String) CollectionsKt.first(selectedGenres);
                    if (1 < selectedGenres.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        obj = selectedGenres.get(1);
                    } else {
                        obj = genre1;
                    }
                    String genre4 = (String) obj;
                    GetRecommendationsUseCase getRecommendationsUseCase3 = this.getRecommendations;
                    c03601.L$0 = SpillingKt.nullOutSpilledVariable(anime);
                    c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                    c03601.L$2 = SpillingKt.nullOutSpilledVariable(franchiseTimeline);
                    c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                    c03601.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    c03601.L$5 = SpillingKt.nullOutSpilledVariable(destination$iv$iv);
                    c03601.L$6 = SpillingKt.nullOutSpilledVariable(selectedGenres);
                    c03601.L$7 = SpillingKt.nullOutSpilledVariable(genre1);
                    c03601.L$8 = SpillingKt.nullOutSpilledVariable(genre4);
                    c03601.label = 4;
                    recommendations = getRecommendationsUseCase3.repository.getRecommendations(anime.getId(), genre1, genre4, 10, c03601);
                    if (recommendations == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    recs = (List) recommendations;
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 3:
                list = (List) c03601.L$4;
                timelineIds = (Set) c03601.L$3;
                franchiseTimeline = (List) c03601.L$2;
                languages = (List) c03601.L$1;
                anime = (Anime) c03601.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                Iterable $this$associateBy$iv4 = (Iterable) objInvoke;
                int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv4, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv4);
                while (r0.hasNext()) {
                    Anime p10 = (Anime) element$iv$iv2;
                    destination$iv$iv.put(Boxing.boxInt(p10.getId()), element$iv$iv2);
                }
                mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv2 = mutableStateFlow2.getValue();
                    AnimeDetailUiState it7 = (AnimeDetailUiState) prevValue$iv2;
                    List $this$indexOfFirst$iv7 = franchiseTimeline;
                    index$iv = 0;
                    it = $this$indexOfFirst$iv7.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Anime) it.next()).getId() == anime.getId()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                i = index$iv;
                            } else {
                                index$iv++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    Anime anime9 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv7, i - 1);
                    List $this$indexOfFirst$iv8 = franchiseTimeline;
                    index$iv2 = 0;
                    it2 = $this$indexOfFirst$iv8.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Anime) it2.next()).getId() == anime.getId()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i2 = index$iv2;
                            } else {
                                index$iv2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    Anime anime10 = (Anime) CollectionsKt.getOrNull($this$indexOfFirst$iv8, i2 + 1);
                    Iterable $this$mapNotNullTo$iv$iv4 = list;
                    destination$iv$iv2 = new ArrayList();
                    it3 = $this$mapNotNullTo$iv$iv4.iterator();
                    while (it3.hasNext()) {
                        int p11 = ((Number) it3.next()).intValue();
                        anime2 = (Anime) destination$iv$iv.get(Boxing.boxInt(p11));
                        if (anime2 != null) {
                            destination$iv$iv2.add(anime2);
                        }
                    }
                    nextValue$iv2 = AnimeDetailUiState.copy$default$50d5c4ef(it7, null, null, null, anime9, anime10, franchiseTimeline, (List) destination$iv$iv2, null, false, false, false, false, false, false, null, null, null, null, 262023);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                if (anime.getGenres().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    selectedGenres = CollectionsKt.take(CollectionsKt.shuffled(anime.getGenres()), 2);
                    genre1 = (String) CollectionsKt.first(selectedGenres);
                    if (1 < selectedGenres.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        obj = selectedGenres.get(1);
                    } else {
                        obj = genre1;
                    }
                    String genre5 = (String) obj;
                    GetRecommendationsUseCase getRecommendationsUseCase4 = this.getRecommendations;
                    c03601.L$0 = SpillingKt.nullOutSpilledVariable(anime);
                    c03601.L$1 = SpillingKt.nullOutSpilledVariable(languages);
                    c03601.L$2 = SpillingKt.nullOutSpilledVariable(franchiseTimeline);
                    c03601.L$3 = SpillingKt.nullOutSpilledVariable(timelineIds);
                    c03601.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    c03601.L$5 = SpillingKt.nullOutSpilledVariable(destination$iv$iv);
                    c03601.L$6 = SpillingKt.nullOutSpilledVariable(selectedGenres);
                    c03601.L$7 = SpillingKt.nullOutSpilledVariable(genre1);
                    c03601.L$8 = SpillingKt.nullOutSpilledVariable(genre5);
                    c03601.label = 4;
                    recommendations = getRecommendationsUseCase4.repository.getRecommendations(anime.getId(), genre1, genre5, 10, c03601);
                    if (recommendations == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    recs = (List) recommendations;
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                recommendations = $result;
                recs = (List) recommendations;
                mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    nextValue$iv = AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) prevValue$iv, null, null, null, null, null, null, null, recs, false, false, false, false, false, false, null, null, null, null, 262015);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final /* synthetic */ void access$loadUserListStates(AnimeDetailViewModel $this) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, $this.new C03621(null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    public static final /* synthetic */ void access$handleToggleError(AnimeDetailViewModel $this, Object result, String listName, boolean wasActive) {
        String userFacingMessage;
        Object value;
        Throwable th = Result.exceptionOrNull-impl(result);
        BaseLogger baseLogger = $this.log;
        baseLogger.getTag();
        if (baseLogger.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
            String str = "Error toggling " + listName + ": " + (th != null ? th.getMessage() : null);
        }
        if (th instanceof InvalidTokenException) {
            return;
        }
        String str2 = "Error " + (wasActive ? "eliminando" : "guardando") + " " + listName;
        if (th instanceof ApiException) {
            int statusCode = ((ApiException) th).getStatusCode();
            boolean z = 500 <= statusCode && statusCode < 600;
            if (z) {
                userFacingMessage = ApiErrorPolicyKt.sanitizeApiErrorMessage(null, ((ApiException) th).getStatusCode());
            } else if (th != null) {
                userFacingMessage = ApiErrorPolicyKt.toUserFacingMessage(th, str2);
                if (userFacingMessage == null) {
                    userFacingMessage = str2;
                }
            } else {
                userFacingMessage = str2;
            }
        } else if (th != null) {
            userFacingMessage = ApiErrorPolicyKt.toUserFacingMessage(th, str2);
            if (userFacingMessage == null) {
                userFacingMessage = str2;
            }
        } else {
            userFacingMessage = str2;
        }
        String str3 = userFacingMessage;
        MutableStateFlow<AnimeDetailUiState> mutableStateFlow = $this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, AnimeDetailUiState.copy$default$50d5c4ef((AnimeDetailUiState) value, null, null, null, null, null, null, null, null, false, false, false, false, false, false, str3, null, null, null, 245759)));
    }
}
