package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadBatchKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEpisodeRange;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimeByIdUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.QueueDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetEpisodesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetEpisodeLanguagesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.MarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveViewedEpisodesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UnmarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.io.IOException;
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
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EpisodesViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002OPB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0002J\u001c\u0010(\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0082@¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020&H\u0002J\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u00020&J\u000e\u00100\u001a\u00020&2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u001dJ\u0006\u00105\u001a\u00020&J\u000e\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u00020&J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u0002020*H\u0002J\b\u0010;\u001a\u00020&H\u0002J\u0006\u0010<\u001a\u00020&J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u000208H\u0002J\b\u0010A\u001a\u00020&H\u0002J\b\u0010B\u001a\u00020&H\u0002J\u000e\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020\u001dJ\u0006\u0010E\u001a\u00020&J\u0006\u0010F\u001a\u00020&J\u000e\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020\u001dJ\u000e\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u000208J\u0006\u0010K\u001a\u00020&J\u0006\u0010L\u001a\u00020&J\u0012\u0010M\u001a\u00020\u001d2\b\b\u0002\u0010?\u001a\u00020 H\u0002J\b\u0010N\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$Ê\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0000¨\u0006Q"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;", "getEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getEpisodeLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;", "observeViewedEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;", "markEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;", "unmarkEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "queueDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "log", "Lco/touchlab/kermit/Logger;", "animeId", "", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadEpisodes", "loadLanguages", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observePremiumStatus", "openBulkDownload", "closeBulkDownload", "selectDownloadLanguage", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "selectDownloadRange", "index", "selectCustomDownloadRange", "updateCustomDownloadRange", "value", "", "dismissDownloadMessage", "availableDownloadLanguages", "refreshDownloadRanges", "queueSelectedRange", "resolveCustomDownloadRange", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$CustomDownloadSelection;", "state", "input", "loadViewedEpisodes", "loadKeepWatching", "toggleViewed", "episodeId", "retry", "toggleSort", "updatePageSize", "size", "updateEpisodeSearch", "query", "nextPage", "previousPage", "calculateTotalPages", "applyFilters", "CustomDownloadSelection", "EpisodesUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 8 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,488:1\n102#2,2:489\n104#2:500\n102#2,2:501\n104#2:512\n133#2,2:533\n135#2:544\n31#3,9:491\n31#3,9:503\n31#3,9:535\n610#4:513\n559#4:514\n1425#5,2:515\n1801#5,10:517\n2199#5:527\n2200#5:529\n1811#5:530\n1227#5:531\n1428#5:532\n1364#5,2:545\n1441#5,4:547\n777#5:592\n873#5:593\n2091#5,3:594\n874#5:597\n2199#5:603\n1745#5:604\n1820#5,3:605\n2091#5,3:608\n2200#5:611\n777#5:612\n873#5,2:613\n1379#5,2:615\n1408#5,4:617\n832#5:621\n862#5,2:622\n1801#5,10:624\n2199#5:634\n2200#5:636\n1811#5:637\n1227#5:674\n1239#5:675\n1#6:528\n1#6:635\n230#7,5:551\n230#7,5:556\n230#7,5:561\n230#7,5:566\n230#7,5:571\n230#7,5:582\n230#7,5:587\n230#7,5:598\n230#7,5:638\n230#7,5:643\n230#7,5:648\n230#7,5:659\n230#7,5:664\n230#7,5:669\n230#7,5:676\n441#8:576\n517#8,5:577\n441#8:653\n517#8,5:654\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel\n*L\n66#1:489,2\n66#1:500\n75#1:501,2\n75#1:512\n107#1:533,2\n107#1:544\n66#1:491,9\n75#1:503,9\n107#1:535,9\n101#1:513\n101#1:514\n101#1:515,2\n102#1:517,10\n102#1:527\n102#1:529\n102#1:530\n102#1:531\n101#1:532\n110#1:545,2\n110#1:547,4\n195#1:592\n195#1:593\n196#1:594,3\n195#1:597\n298#1:603\n303#1:604\n303#1:605,3\n304#1:608,3\n298#1:611\n336#1:612\n336#1:613,2\n337#1:615,2\n337#1:617,4\n338#1:621\n338#1:622,2\n348#1:624,10\n348#1:634\n348#1:636\n348#1:637\n435#1:674\n438#1:675\n102#1:528\n348#1:635\n111#1:551,5\n140#1:556,5\n145#1:561,5\n159#1:566,5\n168#1:571,5\n180#1:582,5\n192#1:587,5\n205#1:598,5\n389#1:638,5\n394#1:643,5\n399#1:648,5\n405#1:659,5\n412#1:664,5\n419#1:669,5\n448#1:676,5\n179#1:576\n179#1:577,5\n404#1:653\n404#1:654,5\n*E\n"})
public final class EpisodesViewModel extends ViewModel {
    private final EpisodesKey route;
    private final GetEpisodesForAnimeUseCase getEpisodes;
    private final GetAnimeByIdUseCase getAnimeById;
    private final GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages;
    private final ObserveViewedEpisodesUseCase observeViewedEpisodes;
    private final MarkEpisodeViewedUseCase markEpisodeViewed;
    private final UnmarkEpisodeViewedUseCase unmarkEpisodeViewed;
    private final UserListsRepository userListsRepository;
    private final QueueDownloadUseCase queueDownload;
    private final DownloadRepository downloadRepository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    private final Logger log;
    private final int animeId;
    private final MutableStateFlow<EpisodesUiState> _uiState;
    private final StateFlow<EpisodesUiState> uiState;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadLanguages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadLanguages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {101}, nl = {489}, i = {0}, s = {"L$0"}, n = {"episodes"}, m = "loadLanguages", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel", v = 2)
    static final class C03831 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C03831(Continuation<? super C03831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return EpisodesViewModel.this.loadLanguages(null, (Continuation) this);
        }
    }

    public final StateFlow<EpisodesUiState> getUiState() {
        return this.uiState;
    }

    public EpisodesViewModel(EpisodesKey route, GetEpisodesForAnimeUseCase getEpisodes, GetAnimeByIdUseCase getAnimeById, GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages, ObserveViewedEpisodesUseCase observeViewedEpisodes, MarkEpisodeViewedUseCase markEpisodeViewed, UnmarkEpisodeViewedUseCase unmarkEpisodeViewed, UserListsRepository userListsRepository, QueueDownloadUseCase queueDownload, DownloadRepository downloadRepository, PremiumEntitlementAuthorizer premiumEntitlement) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(getEpisodes, "getEpisodes");
        Intrinsics.checkNotNullParameter(getAnimeById, "getAnimeById");
        Intrinsics.checkNotNullParameter(getEpisodeLanguages, "getEpisodeLanguages");
        Intrinsics.checkNotNullParameter(observeViewedEpisodes, "observeViewedEpisodes");
        Intrinsics.checkNotNullParameter(markEpisodeViewed, "markEpisodeViewed");
        Intrinsics.checkNotNullParameter(unmarkEpisodeViewed, "unmarkEpisodeViewed");
        Intrinsics.checkNotNullParameter(userListsRepository, "userListsRepository");
        Intrinsics.checkNotNullParameter(queueDownload, "queueDownload");
        Intrinsics.checkNotNullParameter(downloadRepository, "downloadRepository");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.route = route;
        this.getEpisodes = getEpisodes;
        this.getAnimeById = getAnimeById;
        this.getEpisodeLanguages = getEpisodeLanguages;
        this.observeViewedEpisodes = observeViewedEpisodes;
        this.markEpisodeViewed = markEpisodeViewed;
        this.unmarkEpisodeViewed = unmarkEpisodeViewed;
        this.userListsRepository = userListsRepository;
        this.queueDownload = queueDownload;
        this.downloadRepository = downloadRepository;
        this.premiumEntitlement = premiumEntitlement;
        this.log = Logger.Companion.withTag("EpisodesVM");
        this.animeId = this.route.getAnimeId();
        this._uiState = StateFlowKt.MutableStateFlow(new EpisodesUiState(false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554431));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ CREATED — route=" + this.route + " (animeId=" + this.animeId + ")";
        }
        loadEpisodes();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03841(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03821(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03851(null), 3, (Object) null);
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$1, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {81}, nl = {86}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EpisodesViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;"})
        @DebugMetadata(f = "EpisodesViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$1$1\n*L\n82#1:489,5\n*E\n"})
        static final class C00211 extends SuspendLambda implements Function2<Anime, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ EpisodesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00211(EpisodesViewModel $receiver, Continuation<? super C00211> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00211 = new C00211(this.this$0, continuation);
                c00211.L$0 = value;
                return c00211;
            }

            private Object invoke(Anime p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                Anime anime = (Anime) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, anime != null ? anime.getName() : null, anime != null ? anime.getPoster() : null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554419);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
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
                    if (FlowKt.collectLatest(EpisodesViewModel.this.getAnimeById.invoke(EpisodesViewModel.this.animeId), new C00211(EpisodesViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    private final void loadEpisodes() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$2, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {90}, nl = {95}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: EpisodesViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;"})
        @DebugMetadata(f = "EpisodesViewModel.kt", l = {93}, nl = {94}, i = {0}, s = {"L$0"}, n = {"episodes"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadEpisodes$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$2$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadEpisodes$2$1\n*L\n91#1:489,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends Episode>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ EpisodesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(EpisodesViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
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
                            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, episodes, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554414);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        this.this$0.applyFilters();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episodes);
                        this.label = 1;
                        if (this.this$0.loadLanguages(episodes, (Continuation) this) == coroutine_suspended) {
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
                    if (FlowKt.collectLatest(EpisodesViewModel.this.getEpisodes.invoke(EpisodesViewModel.this.animeId), new AnonymousClass1(EpisodesViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [boolean] */
    public final Object loadLanguages(List<Episode> list, Continuation<? super Unit> continuation) {
        C03831 c03831;
        Map mapEmptyMap;
        Object prevValue$iv;
        Object nextValue$iv;
        Object objInvoke$7899b44e;
        if (continuation instanceof C03831) {
            C03831 c03832 = (C03831) continuation;
            c03831 = c03832;
            if ((c03832.label & Integer.MIN_VALUE) != 0) {
                c03831.label -= Integer.MIN_VALUE;
            } else {
                c03831 = new C03831(continuation);
            }
        } else {
            c03831 = new C03831(continuation);
        }
        Object $result = c03831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? HasNext = c03831.label;
        try {
            switch (HasNext) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguagesForAnimeUseCase = this.getEpisodeLanguages;
                    int i = this.animeId;
                    C03831 c03833 = c03831;
                    c03833.L$0 = list;
                    c03831.label = 1;
                    objInvoke$7899b44e = getEpisodeLanguagesForAnimeUseCase.invoke$7899b44e(i, c03833);
                    if (objInvoke$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    list = (List) c03831.L$0;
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
                    MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, destination$iv$iv2, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33552383);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                    refreshDownloadRanges();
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
                destination$iv$iv.put(key, CollectionsKt.sortedWith((List) destination$iv$iv3, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadLanguages$lambda$0$$inlined$sortedBy$1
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$observePremiumStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {489}, nl = {490}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$collectLatest$iv", "action$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$observePremiumStatus$1", v = 2)
    @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1\n+ 2 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt\n*L\n1#1,488:1\n129#2,2:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1\n*L\n117#1:489,2\n*E\n"})
    static final class C03851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;

        C03851(Continuation<? super C03851> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03851(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$observePremiumStatus$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EpisodesViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "premium", ""})
        @DebugMetadata(f = "EpisodesViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$observePremiumStatus$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$observePremiumStatus$1$1\n*L\n118#1:489,5\n*E\n"})
        static final class C00241 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ EpisodesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00241(EpisodesViewModel $receiver, Continuation<? super C00241> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00241 = new C00241(this.this$0, continuation);
                c00241.Z$0 = ((Boolean) value).booleanValue();
                return c00241;
            }

            private Object invoke(boolean p1, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                boolean premium = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, premium, false, null, null, 0, false, null, null, null, false, null, 33538047);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create(Boolean.valueOf(((Boolean) p1).booleanValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flow = (SharedFlow) EpisodesViewModel.this.premiumEntitlement.isPremium();
                    Function2 action$iv = new C00241(EpisodesViewModel.this, null);
                    Intrinsics.checkNotNull(flow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flow);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(action$iv);
                    this.label = 1;
                    if (FlowKt.collectLatest(flow, action$iv, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new IllegalStateException("SharedFlow never completes, this call should never return.");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observePremiumStatus() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03851(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$openBulkDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$openBulkDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$openBulkDownload$1", v = 2)
    @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$openBulkDownload$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n230#2,5:494\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$openBulkDownload$1\n*L\n126#1:489,5\n131#1:494,5\n*E\n"})
    static final class C03861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03861(Continuation<? super C03861> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03861(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (!EpisodesViewModel.this.premiumEntitlement.hasValidEntitlement()) {
                MutableStateFlow $this$update$iv = EpisodesViewModel.this._uiState;
                do {
                    prevValue$iv2 = $this$update$iv.getValue();
                    nextValue$iv2 = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv2, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, "Solo usuarios Premium pueden descargar", 16777215);
                } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                return Unit.INSTANCE;
            }
            AnimeLanguage selectedDownloadLanguage = ((EpisodesUiState) EpisodesViewModel.this._uiState.getValue()).getSelectedDownloadLanguage();
            if (selectedDownloadLanguage == null) {
                selectedDownloadLanguage = (AnimeLanguage) CollectionsKt.firstOrNull(EpisodesViewModel.this.availableDownloadLanguages());
            }
            AnimeLanguage language = selectedDownloadLanguage;
            MutableStateFlow $this$update$iv2 = EpisodesViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv2.getValue();
                nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, true, language, null, 0, false, null, null, null, false, null, 33456127);
            } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            EpisodesViewModel.this.refreshDownloadRanges();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void openBulkDownload() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03861(null), 3, (Object) null);
    }

    public final void closeBulkDownload() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (!((EpisodesUiState) this._uiState.getValue()).isQueueingDownloads()) {
            MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33521663);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        }
    }

    public final void selectDownloadLanguage(AnimeLanguage language) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(language, "language");
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, language, null, 0, false, "", CollectionsKt.emptyList(), null, false, null, 25362431);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        refreshDownloadRanges();
    }

    public final void selectDownloadRange(int index) {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            EpisodesUiState it = (EpisodesUiState) prevValue$iv;
            nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, RangesKt.coerceIn(index, 0, RangesKt.coerceAtLeast(it.getDownloadRanges().size() - 1, 0)), false, null, null, null, false, null, 32767999);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void selectCustomDownloadRange() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            EpisodesUiState state = (EpisodesUiState) prevValue$iv;
            CustomDownloadSelection selection = resolveCustomDownloadRange(state, state.getCustomDownloadRangeText());
            nextValue$iv = EpisodesUiState.copy$default$134b3f76(state, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, true, null, selection.getEpisodes(), selection.getError(), false, null, 26738687);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void updateCustomDownloadRange(String value) throws IOException {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(value, "value");
        String $this$filterTo$iv$iv = value;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char it = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(it) || it == '-' || it == ',' || CharsKt.isWhitespace(it)) {
                destination$iv$iv.append(it);
            }
        }
        String normalized = ((StringBuilder) destination$iv$iv).toString();
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            EpisodesUiState state = (EpisodesUiState) prevValue$iv;
            CustomDownloadSelection selection = resolveCustomDownloadRange(state, normalized);
            nextValue$iv = EpisodesUiState.copy$default$134b3f76(state, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, true, normalized, selection.getEpisodes(), selection.getError(), false, null, 25690111);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void dismissDownloadMessage() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 16777215);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AnimeLanguage> availableDownloadLanguages() {
        boolean z;
        Iterable $this$filterTo$iv$iv = AnimeLanguage.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            AnimeLanguage language = (AnimeLanguage) element$iv$iv;
            Iterable $this$any$iv = ((EpisodesUiState) this._uiState.getValue()).getEpisodeLanguages().values();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((List) it.next()).contains(language)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshDownloadRanges() {
        List<DownloadEpisodeRange> listEmptyList;
        Object prevValue$iv;
        Object nextValue$iv;
        EpisodesUiState state = (EpisodesUiState) this._uiState.getValue();
        AnimeLanguage selectedDownloadLanguage = state.getSelectedDownloadLanguage();
        if (selectedDownloadLanguage == null) {
            selectedDownloadLanguage = (AnimeLanguage) CollectionsKt.firstOrNull(availableDownloadLanguages());
        }
        AnimeLanguage language = selectedDownloadLanguage;
        if (selectedDownloadLanguage != null) {
            AnimeLanguage it = selectedDownloadLanguage;
            listEmptyList = DownloadBatchKt.planDownloadRanges(state.getAllEpisodes(), state.getEpisodeLanguages(), it);
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<DownloadEpisodeRange> list = listEmptyList;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            EpisodesUiState current = (EpisodesUiState) prevValue$iv;
            EpisodesUiState updated = EpisodesUiState.copy$default$134b3f76(current, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, language, list, RangesKt.coerceIn(current.getSelectedDownloadRange(), 0, RangesKt.coerceAtLeast(list.size() - 1, 0)), false, null, null, null, false, null, 33095679);
            CustomDownloadSelection customSelection = resolveCustomDownloadRange(updated, updated.getCustomDownloadRangeText());
            nextValue$iv = EpisodesUiState.copy$default$134b3f76(updated, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, customSelection.getEpisodes(), customSelection.getError(), false, null, 27262975);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void queueSelectedRange() {
        List<Episode> episodes;
        EpisodesUiState state = (EpisodesUiState) this._uiState.getValue();
        AnimeLanguage language = state.getSelectedDownloadLanguage();
        if (language == null) {
            return;
        }
        if (!state.isCustomDownloadRange()) {
            DownloadEpisodeRange downloadEpisodeRange = (DownloadEpisodeRange) CollectionsKt.getOrNull(state.getDownloadRanges(), state.getSelectedDownloadRange());
            episodes = downloadEpisodeRange != null ? downloadEpisodeRange.getEpisodes() : null;
            if (episodes == null) {
                episodes = CollectionsKt.emptyList();
            }
        } else {
            episodes = state.getCustomDownloadEpisodes();
        }
        List<Episode> list = episodes;
        if (episodes.isEmpty()) {
            return;
        }
        Integer intOrNull = StringsKt.toIntOrNull(language.getCode());
        if (intOrNull != null) {
            int languageCode = intOrNull.intValue();
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03871(list, state, languageCode, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$queueSelectedRange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$queueSelectedRange$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {239, 261}, nl = {240, 268}, i = {1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, n = {"current", "existing", "candidates", "queued", "failure", "episode", "freeSlots"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$queueSelectedRange$1", v = 2)
    @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$queueSelectedRange$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,488:1\n230#2,5:489\n230#2,5:503\n230#2,5:508\n230#2,5:513\n230#2,5:518\n777#3:494\n873#3,2:495\n1820#3,3:497\n832#3:500\n862#3,2:501\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$queueSelectedRange$1\n*L\n237#1:489,5\n254#1:503,5\n286#1:508,5\n274#1:513,5\n286#1:518,5\n241#1:494\n241#1:495,2\n242#1:497,3\n245#1:500\n245#1:501,2\n*E\n"})
    static final class C03871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Ref.IntRef L$3$5f790d9c;
        private Ref.ObjectRef L$4$5f790d9c;
        private Object L$5;
        private Object L$6;
        private int I$0;
        private int label;
        private /* synthetic */ List<Episode> $selectedEpisodes;
        private /* synthetic */ EpisodesUiState $state;
        private /* synthetic */ int $languageCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03871(List<Episode> list, EpisodesUiState $state, int $languageCode, Continuation<? super C03871> continuation) {
            super(2, continuation);
            this.$selectedEpisodes = list;
            this.$state = $state;
            this.$languageCode = $languageCode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03871(this.$selectedEpisodes, this.$state, this.$languageCode, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x02b9 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:7:0x006c, B:13:0x0092, B:14:0x00b3, B:16:0x00bc, B:21:0x00dc, B:22:0x00e9, B:23:0x010b, B:25:0x0115, B:26:0x014e, B:27:0x0190, B:29:0x0199, B:31:0x01cc, B:32:0x01d9, B:38:0x01fd, B:39:0x0208, B:41:0x0245, B:47:0x0294, B:48:0x02af, B:50:0x02b9, B:53:0x02e0, B:60:0x038b, B:62:0x0396, B:63:0x03b2, B:65:0x03bc, B:67:0x03c6, B:68:0x03cf, B:70:0x0406, B:80:0x0440, B:71:0x0413, B:73:0x041b, B:74:0x0428, B:76:0x0434, B:12:0x008d, B:59:0x0380), top: B:97:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x02de  */
        /* JADX WARN: Code duplicated, block: B:56:0x033b  */
        /* JADX WARN: Code duplicated, block: B:62:0x0396 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:7:0x006c, B:13:0x0092, B:14:0x00b3, B:16:0x00bc, B:21:0x00dc, B:22:0x00e9, B:23:0x010b, B:25:0x0115, B:26:0x014e, B:27:0x0190, B:29:0x0199, B:31:0x01cc, B:32:0x01d9, B:38:0x01fd, B:39:0x0208, B:41:0x0245, B:47:0x0294, B:48:0x02af, B:50:0x02b9, B:53:0x02e0, B:60:0x038b, B:62:0x0396, B:63:0x03b2, B:65:0x03bc, B:67:0x03c6, B:68:0x03cf, B:70:0x0406, B:80:0x0440, B:71:0x0413, B:73:0x041b, B:74:0x0428, B:76:0x0434, B:12:0x008d, B:59:0x0380), top: B:97:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x03b2 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:7:0x006c, B:13:0x0092, B:14:0x00b3, B:16:0x00bc, B:21:0x00dc, B:22:0x00e9, B:23:0x010b, B:25:0x0115, B:26:0x014e, B:27:0x0190, B:29:0x0199, B:31:0x01cc, B:32:0x01d9, B:38:0x01fd, B:39:0x0208, B:41:0x0245, B:47:0x0294, B:48:0x02af, B:50:0x02b9, B:53:0x02e0, B:60:0x038b, B:62:0x0396, B:63:0x03b2, B:65:0x03bc, B:67:0x03c6, B:68:0x03cf, B:70:0x0406, B:80:0x0440, B:71:0x0413, B:73:0x041b, B:74:0x0428, B:76:0x0434, B:12:0x008d, B:59:0x0380), top: B:97:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x03bc A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:7:0x006c, B:13:0x0092, B:14:0x00b3, B:16:0x00bc, B:21:0x00dc, B:22:0x00e9, B:23:0x010b, B:25:0x0115, B:26:0x014e, B:27:0x0190, B:29:0x0199, B:31:0x01cc, B:32:0x01d9, B:38:0x01fd, B:39:0x0208, B:41:0x0245, B:47:0x0294, B:48:0x02af, B:50:0x02b9, B:53:0x02e0, B:60:0x038b, B:62:0x0396, B:63:0x03b2, B:65:0x03bc, B:67:0x03c6, B:68:0x03cf, B:70:0x0406, B:80:0x0440, B:71:0x0413, B:73:0x041b, B:74:0x0428, B:76:0x0434, B:12:0x008d, B:59:0x0380), top: B:97:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x03c3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0396 -> B:48:0x02af). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 1263
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel.C03871.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static CustomDownloadSelection resolveCustomDownloadRange(EpisodesUiState state, String input) {
        boolean z;
        int iIntValue;
        if (StringsKt.isBlank(input)) {
            return new CustomDownloadSelection(null, null, 3);
        }
        LinkedHashSet requestedNumbers = new LinkedHashSet();
        Iterator it = StringsKt.split$default(input, new char[]{','}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            String part = StringsKt.trim((String) it.next()).toString();
            if (part.length() == 0) {
                return new CustomDownloadSelection(null, "Completa cada rango separado por comas", 1);
            }
            Iterable $this$map$iv = StringsKt.split$default(part, new char[]{'-'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim(p0).toString());
            }
            List bounds = (List) destination$iv$iv;
            int size = bounds.size();
            boolean z2 = size > 0 && size < 3;
            if (z2) {
                List $this$any$iv = bounds;
                if ($this$any$iv.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((String) it2.next()).length() == 0) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) bounds.get(0));
                    if (intOrNull == null) {
                        return new CustomDownloadSelection(null, "El capítulo '" + part + "' no es válido", 1);
                    }
                    int start = intOrNull.intValue();
                    if (bounds.size() == 2) {
                        Integer intOrNull2 = StringsKt.toIntOrNull((String) bounds.get(1));
                        if (intOrNull2 == null) {
                            return new CustomDownloadSelection(null, "El rango '" + part + "' no es válido", 1);
                        }
                        iIntValue = intOrNull2.intValue();
                    } else {
                        iIntValue = start;
                    }
                    int end = iIntValue;
                    if (start <= 0 || end <= 0 || start > end) {
                        return new CustomDownloadSelection(null, "El rango '" + part + "' no es válido", 1);
                    }
                    if ((((long) end) - ((long) start)) + 1 > 20) {
                        return new CustomDownloadSelection(null, "Puedes seleccionar máximo 20 capítulos", 1);
                    }
                    int number = start;
                    if (start <= end) {
                        while (true) {
                            requestedNumbers.add(Integer.valueOf(number));
                            if (requestedNumbers.size() > 20) {
                                return new CustomDownloadSelection(null, "Puedes seleccionar máximo 20 capítulos", 1);
                            }
                            if (number == end) {
                                break;
                            }
                            number++;
                        }
                    }
                }
            }
            return new CustomDownloadSelection(null, "Usa un formato como 1-4, 6-9", 1);
        }
        AnimeLanguage language = state.getSelectedDownloadLanguage();
        if (language == null) {
            return new CustomDownloadSelection(null, null, 3);
        }
        Iterable $this$filterTo$iv$iv = state.getAllEpisodes();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Episode episode = (Episode) element$iv$iv;
            List<AnimeLanguage> listEmptyList = state.getEpisodeLanguages().get(Integer.valueOf(episode.getId()));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.contains(language)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$associateBy$iv = (List) destination$iv$iv2;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv2 : $this$associateBy$iv) {
            Episode p1 = (Episode) element$iv$iv2;
            destination$iv$iv3.put(Integer.valueOf(p1.getNumber()), element$iv$iv2);
        }
        LinkedHashSet $this$filterNotTo$iv$iv = requestedNumbers;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filterNotTo$iv$iv) {
            int p2 = ((Number) element$iv$iv3).intValue();
            if (!destination$iv$iv3.containsKey(Integer.valueOf(p2))) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        List missing = (List) destination$iv$iv4;
        if (!missing.isEmpty()) {
            String preview = CollectionsKt.joinToString$default(CollectionsKt.take(missing, 5), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            String suffix = missing.size() > 5 ? "…" : "";
            return new CustomDownloadSelection(null, "No disponibles en " + language.getShortName() + ": " + preview + suffix, 1);
        }
        LinkedHashSet $this$mapNotNullTo$iv$iv = requestedNumbers;
        Collection destination$iv$iv5 = new ArrayList();
        Iterator it3 = $this$mapNotNullTo$iv$iv.iterator();
        while (it3.hasNext()) {
            int p3 = ((Number) it3.next()).intValue();
            Episode episode2 = (Episode) destination$iv$iv3.get(Integer.valueOf(p3));
            if (episode2 != null) {
                destination$iv$iv5.add(episode2);
            }
        }
        return new CustomDownloadSelection((List) destination$iv$iv5, null, 2);
    }

    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$CustomDownloadSelection.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$CustomDownloadSelection;", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "error", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getEpisodes", "()Ljava/util/List;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class CustomDownloadSelection {
        private final List<Episode> episodes;
        private final String error;

        private List<Episode> component1() {
            return this.episodes;
        }

        private String component2() {
            return this.error;
        }

        private static CustomDownloadSelection copy(List<Episode> episodes, String error) {
            Intrinsics.checkNotNullParameter(episodes, "episodes");
            return new CustomDownloadSelection(episodes, error);
        }

        public final String toString() {
            return "CustomDownloadSelection(episodes=" + this.episodes + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            return (this.episodes.hashCode() * 31) + (this.error == null ? 0 : this.error.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomDownloadSelection)) {
                return false;
            }
            CustomDownloadSelection customDownloadSelection = (CustomDownloadSelection) other;
            return Intrinsics.areEqual(this.episodes, customDownloadSelection.episodes) && Intrinsics.areEqual(this.error, customDownloadSelection.error);
        }

        public CustomDownloadSelection() {
            this(null, null, 3);
        }

        private CustomDownloadSelection(List<Episode> list, String error) {
            Intrinsics.checkNotNullParameter(list, "episodes");
            this.episodes = list;
            this.error = error;
        }

        public /* synthetic */ CustomDownloadSelection(List list, String str, int i) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : str);
        }

        public final List<Episode> getEpisodes() {
            return this.episodes;
        }

        public final String getError() {
            return this.error;
        }

        private static /* synthetic */ CustomDownloadSelection copy$default$6862f0cb(CustomDownloadSelection customDownloadSelection, List list, String str, int i) {
            if ((i & 1) != 0) {
                list = customDownloadSelection.episodes;
            }
            if ((i & 2) != 0) {
                str = customDownloadSelection.error;
            }
            List list2 = list;
            Intrinsics.checkNotNullParameter(list2, "episodes");
            return new CustomDownloadSelection(list2, str);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadViewedEpisodes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadViewedEpisodes$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {360}, nl = {363}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadViewedEpisodes$1", v = 2)
    static final class C03841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03841(Continuation<? super C03841> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03841(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadViewedEpisodes$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EpisodesViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadViewedEpisodes$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "viewedIds", "", ""})
        @DebugMetadata(f = "EpisodesViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadViewedEpisodes$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadViewedEpisodes$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadViewedEpisodes$1$1\n*L\n361#1:489,5\n*E\n"})
        static final class C00231 extends SuspendLambda implements Function2<List<? extends Integer>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ EpisodesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00231(EpisodesViewModel $receiver, Continuation<? super C00231> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00231 = new C00231(this.this$0, continuation);
                c00231.L$0 = value;
                return c00231;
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
                    nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, CollectionsKt.toSet(viewedIds), null, false, false, null, null, 0, false, null, null, null, false, null, 33550335);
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
                    if (FlowKt.collectLatest(EpisodesViewModel.this.observeViewedEpisodes.invoke(EpisodesViewModel.this.animeId), new C00231(EpisodesViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03841(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadKeepWatching$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadKeepWatching$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {369}, nl = {372}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadKeepWatching$1", v = 2)
    static final class C03821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03821(Continuation<? super C03821> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03821(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadKeepWatching$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EpisodesViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadKeepWatching$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;"})
        @DebugMetadata(f = "EpisodesViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$loadKeepWatching$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadKeepWatching$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,488:1\n230#2,5:489\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$loadKeepWatching$1$1\n*L\n370#1:489,5\n*E\n"})
        static final class C00221 extends SuspendLambda implements Function2<WatchProgress, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ EpisodesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00221(EpisodesViewModel $receiver, Continuation<? super C00221> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00221 = new C00221(this.this$0, continuation);
                c00221.L$0 = value;
                return c00221;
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
                    nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, progress, false, false, null, null, 0, false, null, null, null, false, null, 33546239);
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
                    if (FlowKt.collectLatest(EpisodesViewModel.this.userListsRepository.observeProgressForAnime(EpisodesViewModel.this.animeId), new C00221(EpisodesViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03821(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$toggleViewed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$toggleViewed$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodesViewModel.kt", l = {380, 382}, nl = {382, 384}, i = {0, 1}, s = {"Z$0", "Z$0"}, n = {"isViewed", "isViewed"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$toggleViewed$1", v = 2)
    static final class C03881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private boolean Z$0;
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03881(int $episodeId, Continuation<? super C03881> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodesViewModel.this.new C03881(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    boolean isViewed = ((EpisodesUiState) EpisodesViewModel.this._uiState.getValue()).getViewedEpisodeIds().contains(Boxing.boxInt(this.$episodeId));
                    if (isViewed) {
                        this.Z$0 = isViewed;
                        this.label = 1;
                        if (EpisodesViewModel.this.unmarkEpisodeViewed.invoke(this.$episodeId, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.Z$0 = isViewed;
                        this.label = 2;
                        if (EpisodesViewModel.this.markEpisodeViewed.invoke(this.$episodeId, EpisodesViewModel.this.animeId, (Continuation) this) == coroutine_suspended) {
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
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03881(episodeId, null), 3, (Object) null);
    }

    public final void retry() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, true, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554428);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        loadEpisodes();
    }

    public final void toggleSort() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            EpisodesUiState it = (EpisodesUiState) prevValue$iv;
            nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, !it.isSortAsc(), 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554111);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        applyFilters();
    }

    public final void updatePageSize(int size) {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, size, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554047);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        applyFilters();
    }

    public final void updateEpisodeSearch(String query) throws IOException {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(query, "query");
        String $this$filterTo$iv$iv = query;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String numericQuery = ((StringBuilder) destination$iv$iv).toString();
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, numericQuery, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33553151);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        applyFilters();
    }

    public final void previousPage() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((EpisodesUiState) this._uiState.getValue()).getCurrentPage() > 0) {
            MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                EpisodesUiState it = (EpisodesUiState) prevValue$iv;
                nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, false, 0, it.getCurrentPage() - 1, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554175);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            applyFilters();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int calculateTotalPages(EpisodesUiState state) {
        int size = EpisodeNavigationPolicyKt.filterEpisodesByNumber(state.getAllEpisodes(), state.getEpisodeSearchQuery()).size();
        int pageSize = state.getPageSize();
        if (size <= 0 || pageSize <= 0) {
            return 1;
        }
        return RangesKt.coerceAtLeast(((size + pageSize) - 1) / pageSize, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyFilters() {
        List listEmptyList;
        Object prevValue$iv;
        Object nextValue$iv;
        EpisodesUiState state = (EpisodesUiState) this._uiState.getValue();
        List sorted = state.isSortAsc() ? CollectionsKt.sortedWith(EpisodeNavigationPolicyKt.filterEpisodesByNumber(state.getAllEpisodes(), state.getEpisodeSearchQuery()), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$applyFilters$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Episode it = (Episode) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(it.getNumber()));
            }
        }) : CollectionsKt.sortedWith(EpisodeNavigationPolicyKt.filterEpisodesByNumber(state.getAllEpisodes(), state.getEpisodeSearchQuery()), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel$applyFilters$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Episode it = (Episode) t;
                return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t2).getNumber()), Integer.valueOf(it.getNumber()));
            }
        });
        int totalPages = calculateTotalPages(state);
        int safePage = RangesKt.coerceIn(state.getCurrentPage(), 0, RangesKt.coerceAtLeast(totalPages - 1, 0));
        int start = safePage * state.getPageSize();
        if (start < sorted.size()) {
            listEmptyList = sorted.subList(start, RangesKt.coerceAtMost(start + state.getPageSize(), sorted.size()));
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List paged = listEmptyList;
        MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState) prevValue$iv, false, null, null, null, null, paged, false, 0, safePage, totalPages, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33553631);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: compiled from: EpisodesViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b%\u0010&J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u000eHÆ\u0003J\t\u0010O\u001a\u00020\u000eHÆ\u0003J\t\u0010P\u001a\u00020\u000eHÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\u001b\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013HÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001d0\tHÆ\u0003J\t\u0010Y\u001a\u00020\u000eHÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÁ\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010#\u001a\u00020\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010a\u001a\u00020\u00032\b\u0010b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010c\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010'R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010'R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0011\u0010\u001e\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010'R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010'R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0013\u0010C\u001a\u0004\u0018\u00010D8F¢\u0006\u0006\u001a\u0004\bE\u0010FÊ\u0001\f\bf\u0012\b\bg\u0012\u0004\b\u0003\u0010\u0000¨\u0006e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "", "isLoading", "", "error", "", "animeName", "animePoster", "allEpisodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "filteredEpisodes", "isSortAsc", "pageSize", "", "currentPage", "totalPages", "episodeSearchQuery", "episodeLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "isPremium", "showBulkDownload", "selectedDownloadLanguage", "downloadRanges", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEpisodeRange;", "selectedDownloadRange", "isCustomDownloadRange", "customDownloadRangeText", "customDownloadEpisodes", "customDownloadRangeError", "isQueueingDownloads", "downloadMessage", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZIIILjava/lang/String;Ljava/util/Map;Ljava/util/Set;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;ZZLcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Ljava/util/List;IZLjava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "getAnimeName", "getAnimePoster", "getAllEpisodes", "()Ljava/util/List;", "getFilteredEpisodes", "getPageSize", "()I", "getCurrentPage", "getTotalPages", "getEpisodeSearchQuery", "getEpisodeLanguages", "()Ljava/util/Map;", "getViewedEpisodeIds", "()Ljava/util/Set;", "getLastProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getShowBulkDownload", "getSelectedDownloadLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getDownloadRanges", "getSelectedDownloadRange", "getCustomDownloadRangeText", "getCustomDownloadEpisodes", "getCustomDownloadRangeError", "getDownloadMessage", "resumeAction", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "getResumeAction", "()Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class EpisodesUiState {
        private final boolean isLoading;
        private final String error;
        private final String animeName;
        private final String animePoster;
        private final List<Episode> allEpisodes;
        private final List<Episode> filteredEpisodes;
        private final boolean isSortAsc;
        private final int pageSize;
        private final int currentPage;
        private final int totalPages;
        private final String episodeSearchQuery;
        private final Map<Integer, List<AnimeLanguage>> episodeLanguages;
        private final Set<Integer> viewedEpisodeIds;
        private final WatchProgress lastProgress;
        private final boolean isPremium;
        private final boolean showBulkDownload;
        private final AnimeLanguage selectedDownloadLanguage;
        private final List<DownloadEpisodeRange> downloadRanges;
        private final int selectedDownloadRange;
        private final boolean isCustomDownloadRange;
        private final String customDownloadRangeText;
        private final List<Episode> customDownloadEpisodes;
        private final String customDownloadRangeError;
        private final boolean isQueueingDownloads;
        private final String downloadMessage;

        @JvmField
        public static final int $stable = WatchProgress.$stable;

        private boolean component1() {
            return this.isLoading;
        }

        private String component2() {
            return this.error;
        }

        private String component3() {
            return this.animeName;
        }

        private String component4() {
            return this.animePoster;
        }

        private List<Episode> component5() {
            return this.allEpisodes;
        }

        private List<Episode> component6() {
            return this.filteredEpisodes;
        }

        private boolean component7() {
            return this.isSortAsc;
        }

        private int component8() {
            return this.pageSize;
        }

        private int component9() {
            return this.currentPage;
        }

        private int component10() {
            return this.totalPages;
        }

        private String component11() {
            return this.episodeSearchQuery;
        }

        private Map<Integer, List<AnimeLanguage>> component12() {
            return this.episodeLanguages;
        }

        private Set<Integer> component13() {
            return this.viewedEpisodeIds;
        }

        private WatchProgress component14() {
            return this.lastProgress;
        }

        private boolean component15() {
            return this.isPremium;
        }

        private boolean component16() {
            return this.showBulkDownload;
        }

        private AnimeLanguage component17() {
            return this.selectedDownloadLanguage;
        }

        private List<DownloadEpisodeRange> component18() {
            return this.downloadRanges;
        }

        private int component19() {
            return this.selectedDownloadRange;
        }

        private boolean component20() {
            return this.isCustomDownloadRange;
        }

        private String component21() {
            return this.customDownloadRangeText;
        }

        private List<Episode> component22() {
            return this.customDownloadEpisodes;
        }

        private String component23() {
            return this.customDownloadRangeError;
        }

        private boolean component24() {
            return this.isQueueingDownloads;
        }

        private String component25() {
            return this.downloadMessage;
        }

        private static EpisodesUiState copy(boolean isLoading, String error, String animeName, String animePoster, List<Episode> allEpisodes, List<Episode> filteredEpisodes, boolean isSortAsc, int pageSize, int currentPage, int totalPages, String episodeSearchQuery, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds, WatchProgress lastProgress, boolean isPremium, boolean showBulkDownload, AnimeLanguage selectedDownloadLanguage, List<DownloadEpisodeRange> downloadRanges, int selectedDownloadRange, boolean isCustomDownloadRange, String customDownloadRangeText, List<Episode> customDownloadEpisodes, String customDownloadRangeError, boolean isQueueingDownloads, String downloadMessage) {
            Intrinsics.checkNotNullParameter(allEpisodes, "allEpisodes");
            Intrinsics.checkNotNullParameter(filteredEpisodes, "filteredEpisodes");
            Intrinsics.checkNotNullParameter(episodeSearchQuery, "episodeSearchQuery");
            Intrinsics.checkNotNullParameter(episodeLanguages, "episodeLanguages");
            Intrinsics.checkNotNullParameter(viewedEpisodeIds, "viewedEpisodeIds");
            Intrinsics.checkNotNullParameter(downloadRanges, "downloadRanges");
            Intrinsics.checkNotNullParameter(customDownloadRangeText, "customDownloadRangeText");
            Intrinsics.checkNotNullParameter(customDownloadEpisodes, "customDownloadEpisodes");
            return new EpisodesUiState(isLoading, error, animeName, animePoster, allEpisodes, filteredEpisodes, isSortAsc, pageSize, currentPage, totalPages, episodeSearchQuery, episodeLanguages, viewedEpisodeIds, lastProgress, isPremium, showBulkDownload, selectedDownloadLanguage, downloadRanges, selectedDownloadRange, isCustomDownloadRange, customDownloadRangeText, customDownloadEpisodes, customDownloadRangeError, isQueueingDownloads, downloadMessage);
        }

        public final String toString() {
            return "EpisodesUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", allEpisodes=" + this.allEpisodes + ", filteredEpisodes=" + this.filteredEpisodes + ", isSortAsc=" + this.isSortAsc + ", pageSize=" + this.pageSize + ", currentPage=" + this.currentPage + ", totalPages=" + this.totalPages + ", episodeSearchQuery=" + this.episodeSearchQuery + ", episodeLanguages=" + this.episodeLanguages + ", viewedEpisodeIds=" + this.viewedEpisodeIds + ", lastProgress=" + this.lastProgress + ", isPremium=" + this.isPremium + ", showBulkDownload=" + this.showBulkDownload + ", selectedDownloadLanguage=" + this.selectedDownloadLanguage + ", downloadRanges=" + this.downloadRanges + ", selectedDownloadRange=" + this.selectedDownloadRange + ", isCustomDownloadRange=" + this.isCustomDownloadRange + ", customDownloadRangeText=" + this.customDownloadRangeText + ", customDownloadEpisodes=" + this.customDownloadEpisodes + ", customDownloadRangeError=" + this.customDownloadRangeError + ", isQueueingDownloads=" + this.isQueueingDownloads + ", downloadMessage=" + this.downloadMessage + ")";
        }

        public final int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.isLoading) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.animeName == null ? 0 : this.animeName.hashCode())) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + this.allEpisodes.hashCode()) * 31) + this.filteredEpisodes.hashCode()) * 31) + Boolean.hashCode(this.isSortAsc)) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.currentPage)) * 31) + Integer.hashCode(this.totalPages)) * 31) + this.episodeSearchQuery.hashCode()) * 31) + this.episodeLanguages.hashCode()) * 31) + this.viewedEpisodeIds.hashCode()) * 31) + (this.lastProgress == null ? 0 : this.lastProgress.hashCode())) * 31) + Boolean.hashCode(this.isPremium)) * 31) + Boolean.hashCode(this.showBulkDownload)) * 31) + (this.selectedDownloadLanguage == null ? 0 : this.selectedDownloadLanguage.hashCode())) * 31) + this.downloadRanges.hashCode()) * 31) + Integer.hashCode(this.selectedDownloadRange)) * 31) + Boolean.hashCode(this.isCustomDownloadRange)) * 31) + this.customDownloadRangeText.hashCode()) * 31) + this.customDownloadEpisodes.hashCode()) * 31) + (this.customDownloadRangeError == null ? 0 : this.customDownloadRangeError.hashCode())) * 31) + Boolean.hashCode(this.isQueueingDownloads)) * 31) + (this.downloadMessage == null ? 0 : this.downloadMessage.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EpisodesUiState)) {
                return false;
            }
            EpisodesUiState episodesUiState = (EpisodesUiState) other;
            return this.isLoading == episodesUiState.isLoading && Intrinsics.areEqual(this.error, episodesUiState.error) && Intrinsics.areEqual(this.animeName, episodesUiState.animeName) && Intrinsics.areEqual(this.animePoster, episodesUiState.animePoster) && Intrinsics.areEqual(this.allEpisodes, episodesUiState.allEpisodes) && Intrinsics.areEqual(this.filteredEpisodes, episodesUiState.filteredEpisodes) && this.isSortAsc == episodesUiState.isSortAsc && this.pageSize == episodesUiState.pageSize && this.currentPage == episodesUiState.currentPage && this.totalPages == episodesUiState.totalPages && Intrinsics.areEqual(this.episodeSearchQuery, episodesUiState.episodeSearchQuery) && Intrinsics.areEqual(this.episodeLanguages, episodesUiState.episodeLanguages) && Intrinsics.areEqual(this.viewedEpisodeIds, episodesUiState.viewedEpisodeIds) && Intrinsics.areEqual(this.lastProgress, episodesUiState.lastProgress) && this.isPremium == episodesUiState.isPremium && this.showBulkDownload == episodesUiState.showBulkDownload && this.selectedDownloadLanguage == episodesUiState.selectedDownloadLanguage && Intrinsics.areEqual(this.downloadRanges, episodesUiState.downloadRanges) && this.selectedDownloadRange == episodesUiState.selectedDownloadRange && this.isCustomDownloadRange == episodesUiState.isCustomDownloadRange && Intrinsics.areEqual(this.customDownloadRangeText, episodesUiState.customDownloadRangeText) && Intrinsics.areEqual(this.customDownloadEpisodes, episodesUiState.customDownloadEpisodes) && Intrinsics.areEqual(this.customDownloadRangeError, episodesUiState.customDownloadRangeError) && this.isQueueingDownloads == episodesUiState.isQueueingDownloads && Intrinsics.areEqual(this.downloadMessage, episodesUiState.downloadMessage);
        }

        public EpisodesUiState() {
            this(false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554431);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EpisodesUiState(boolean isLoading, String error, String animeName, String animePoster, List<Episode> list, List<Episode> list2, boolean isSortAsc, int pageSize, int currentPage, int totalPages, String episodeSearchQuery, Map<Integer, ? extends List<? extends AnimeLanguage>> map, Set<Integer> set, WatchProgress lastProgress, boolean isPremium, boolean showBulkDownload, AnimeLanguage selectedDownloadLanguage, List<DownloadEpisodeRange> list3, int selectedDownloadRange, boolean isCustomDownloadRange, String customDownloadRangeText, List<Episode> list4, String customDownloadRangeError, boolean isQueueingDownloads, String downloadMessage) {
            Intrinsics.checkNotNullParameter(list, "allEpisodes");
            Intrinsics.checkNotNullParameter(list2, "filteredEpisodes");
            Intrinsics.checkNotNullParameter(episodeSearchQuery, "episodeSearchQuery");
            Intrinsics.checkNotNullParameter(map, "episodeLanguages");
            Intrinsics.checkNotNullParameter(set, "viewedEpisodeIds");
            Intrinsics.checkNotNullParameter(list3, "downloadRanges");
            Intrinsics.checkNotNullParameter(customDownloadRangeText, "customDownloadRangeText");
            Intrinsics.checkNotNullParameter(list4, "customDownloadEpisodes");
            this.isLoading = isLoading;
            this.error = error;
            this.animeName = animeName;
            this.animePoster = animePoster;
            this.allEpisodes = list;
            this.filteredEpisodes = list2;
            this.isSortAsc = isSortAsc;
            this.pageSize = pageSize;
            this.currentPage = currentPage;
            this.totalPages = totalPages;
            this.episodeSearchQuery = episodeSearchQuery;
            this.episodeLanguages = map;
            this.viewedEpisodeIds = set;
            this.lastProgress = lastProgress;
            this.isPremium = isPremium;
            this.showBulkDownload = showBulkDownload;
            this.selectedDownloadLanguage = selectedDownloadLanguage;
            this.downloadRanges = list3;
            this.selectedDownloadRange = selectedDownloadRange;
            this.isCustomDownloadRange = isCustomDownloadRange;
            this.customDownloadRangeText = customDownloadRangeText;
            this.customDownloadEpisodes = list4;
            this.customDownloadRangeError = customDownloadRangeError;
            this.isQueueingDownloads = isQueueingDownloads;
            this.downloadMessage = downloadMessage;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final String getError() {
            return this.error;
        }

        public final String getAnimeName() {
            return this.animeName;
        }

        public final String getAnimePoster() {
            return this.animePoster;
        }

        public /* synthetic */ EpisodesUiState(boolean z, String str, String str2, String str3, List list, List list2, boolean z2, int i, int i2, int i3, String str4, Map map, Set set, WatchProgress watchProgress, boolean z3, boolean z4, AnimeLanguage animeLanguage, List list3, int i4, boolean z5, String str5, List list4, String str6, boolean z6, String str7, int i5) {
            this(true, null, null, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, 25, 0, 1, "", MapsKt.emptyMap(), SetsKt.emptySet(), null, false, false, null, CollectionsKt.emptyList(), 0, false, "", CollectionsKt.emptyList(), null, false, null);
        }

        public final List<Episode> getAllEpisodes() {
            return this.allEpisodes;
        }

        public final List<Episode> getFilteredEpisodes() {
            return this.filteredEpisodes;
        }

        public final boolean isSortAsc() {
            return this.isSortAsc;
        }

        public final int getPageSize() {
            return this.pageSize;
        }

        public final int getCurrentPage() {
            return this.currentPage;
        }

        public final int getTotalPages() {
            return this.totalPages;
        }

        public final String getEpisodeSearchQuery() {
            return this.episodeSearchQuery;
        }

        public final Map<Integer, List<AnimeLanguage>> getEpisodeLanguages() {
            return this.episodeLanguages;
        }

        public final Set<Integer> getViewedEpisodeIds() {
            return this.viewedEpisodeIds;
        }

        private WatchProgress getLastProgress() {
            return this.lastProgress;
        }

        public final boolean isPremium() {
            return this.isPremium;
        }

        public final boolean getShowBulkDownload() {
            return this.showBulkDownload;
        }

        public final AnimeLanguage getSelectedDownloadLanguage() {
            return this.selectedDownloadLanguage;
        }

        public final List<DownloadEpisodeRange> getDownloadRanges() {
            return this.downloadRanges;
        }

        public final int getSelectedDownloadRange() {
            return this.selectedDownloadRange;
        }

        public final boolean isCustomDownloadRange() {
            return this.isCustomDownloadRange;
        }

        public final String getCustomDownloadRangeText() {
            return this.customDownloadRangeText;
        }

        public final List<Episode> getCustomDownloadEpisodes() {
            return this.customDownloadEpisodes;
        }

        public final String getCustomDownloadRangeError() {
            return this.customDownloadRangeError;
        }

        public final boolean isQueueingDownloads() {
            return this.isQueueingDownloads;
        }

        public final String getDownloadMessage() {
            return this.downloadMessage;
        }

        public final EpisodeResumeAction getResumeAction() {
            return EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(this.allEpisodes, this.lastProgress);
        }

        public static /* synthetic */ EpisodesUiState copy$default$134b3f76(EpisodesUiState episodesUiState, boolean z, String str, String str2, String str3, List list, List list2, boolean z2, int i, int i2, int i3, String str4, Map map, Set set, WatchProgress watchProgress, boolean z3, boolean z4, AnimeLanguage animeLanguage, List list3, int i4, boolean z5, String str5, List list4, String str6, boolean z6, String str7, int i5) {
            if ((i5 & 1) != 0) {
                z = episodesUiState.isLoading;
            }
            if ((i5 & 2) != 0) {
                str = episodesUiState.error;
            }
            if ((i5 & 4) != 0) {
                str2 = episodesUiState.animeName;
            }
            if ((i5 & 8) != 0) {
                str3 = episodesUiState.animePoster;
            }
            if ((i5 & 16) != 0) {
                list = episodesUiState.allEpisodes;
            }
            if ((i5 & 32) != 0) {
                list2 = episodesUiState.filteredEpisodes;
            }
            if ((i5 & 64) != 0) {
                z2 = episodesUiState.isSortAsc;
            }
            if ((i5 & 128) != 0) {
                i = episodesUiState.pageSize;
            }
            if ((i5 & 256) != 0) {
                i2 = episodesUiState.currentPage;
            }
            if ((i5 & 512) != 0) {
                i3 = episodesUiState.totalPages;
            }
            if ((i5 & 1024) != 0) {
                str4 = episodesUiState.episodeSearchQuery;
            }
            if ((i5 & 2048) != 0) {
                map = episodesUiState.episodeLanguages;
            }
            if ((i5 & 4096) != 0) {
                set = episodesUiState.viewedEpisodeIds;
            }
            if ((i5 & 8192) != 0) {
                watchProgress = episodesUiState.lastProgress;
            }
            if ((i5 & 16384) != 0) {
                z3 = episodesUiState.isPremium;
            }
            if ((i5 & 32768) != 0) {
                z4 = episodesUiState.showBulkDownload;
            }
            if ((i5 & 65536) != 0) {
                animeLanguage = episodesUiState.selectedDownloadLanguage;
            }
            if ((i5 & 131072) != 0) {
                list3 = episodesUiState.downloadRanges;
            }
            if ((i5 & User32.WS_THICKFRAME) != 0) {
                i4 = episodesUiState.selectedDownloadRange;
            }
            if ((i5 & 524288) != 0) {
                z5 = episodesUiState.isCustomDownloadRange;
            }
            if ((i5 & 1048576) != 0) {
                str5 = episodesUiState.customDownloadRangeText;
            }
            if ((i5 & 2097152) != 0) {
                list4 = episodesUiState.customDownloadEpisodes;
            }
            if ((i5 & 4194304) != 0) {
                str6 = episodesUiState.customDownloadRangeError;
            }
            if ((i5 & 8388608) != 0) {
                z6 = episodesUiState.isQueueingDownloads;
            }
            if ((i5 & 16777216) != 0) {
                str7 = episodesUiState.downloadMessage;
            }
            List list5 = list;
            List list6 = list2;
            String str8 = str4;
            Map map2 = map;
            Set set2 = set;
            List list7 = list3;
            String str9 = str5;
            List list8 = list4;
            Intrinsics.checkNotNullParameter(list5, "allEpisodes");
            Intrinsics.checkNotNullParameter(list6, "filteredEpisodes");
            Intrinsics.checkNotNullParameter(str8, "episodeSearchQuery");
            Intrinsics.checkNotNullParameter(map2, "episodeLanguages");
            Intrinsics.checkNotNullParameter(set2, "viewedEpisodeIds");
            Intrinsics.checkNotNullParameter(list7, "downloadRanges");
            Intrinsics.checkNotNullParameter(str9, "customDownloadRangeText");
            Intrinsics.checkNotNullParameter(list8, "customDownloadEpisodes");
            return new EpisodesUiState(z, str, str2, str3, list5, list6, z2, i, i2, i3, str8, map2, set2, watchProgress, z3, z4, animeLanguage, list7, i4, z5, str9, list8, str6, z6, str7);
        }
    }

    public final void nextPage() {
        Object prevValue$iv;
        Object nextValue$iv;
        int totalPages = calculateTotalPages((EpisodesUiState) this._uiState.getValue());
        if (((EpisodesUiState) this._uiState.getValue()).getCurrentPage() < totalPages - 1) {
            MutableStateFlow<EpisodesUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                EpisodesUiState it = (EpisodesUiState) prevValue$iv;
                nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, false, 0, it.getCurrentPage() + 1, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554175);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            applyFilters();
        }
    }
}
