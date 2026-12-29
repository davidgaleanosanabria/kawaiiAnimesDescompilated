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
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.CharsKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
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
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNavigationPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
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
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002OPB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0018\u0010\u0019J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0002J\u001c\u0010(\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0082@\u00a2\u0006\u0002\u0010,J\b\u0010-\u001a\u00020&H\u0002J\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u00020&J\u000e\u00100\u001a\u00020&2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u001dJ\u0006\u00105\u001a\u00020&J\u000e\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u00020&J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u0002020*H\u0002J\b\u0010;\u001a\u00020&H\u0002J\u0006\u0010<\u001a\u00020&J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u000208H\u0002J\b\u0010A\u001a\u00020&H\u0002J\b\u0010B\u001a\u00020&H\u0002J\u000e\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020\u001dJ\u0006\u0010E\u001a\u00020&J\u0006\u0010F\u001a\u00020&J\u000e\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020\u001dJ\u000e\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u000208J\u0006\u0010K\u001a\u00020&J\u0006\u0010L\u001a\u00020&J\u0012\u0010M\u001a\u00020\u001d2\b\b\u0002\u0010?\u001a\u00020 H\u0002J\b\u0010N\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00ca\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006Q"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;", "getEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getEpisodeLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;", "observeViewedEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;", "markEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;", "unmarkEpisodeViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "queueDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/episode/GetEpisodesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetEpisodeLanguagesForAnimeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveViewedEpisodesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/MarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/UnmarkEpisodeViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "log", "Lco/touchlab/kermit/Logger;", "animeId", "", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadEpisodes", "loadLanguages", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observePremiumStatus", "openBulkDownload", "closeBulkDownload", "selectDownloadLanguage", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "selectDownloadRange", "index", "selectCustomDownloadRange", "updateCustomDownloadRange", "value", "", "dismissDownloadMessage", "availableDownloadLanguages", "refreshDownloadRanges", "queueSelectedRange", "resolveCustomDownloadRange", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$CustomDownloadSelection;", "state", "input", "loadViewedEpisodes", "loadKeepWatching", "toggleViewed", "episodeId", "retry", "toggleSort", "updatePageSize", "size", "updateEpisodeSearch", "query", "nextPage", "previousPage", "calculateTotalPages", "applyFilters", "CustomDownloadSelection", "EpisodesUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nEpisodesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 8 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,488:1\n102#2,2:489\n104#2:500\n102#2,2:501\n104#2:512\n133#2,2:533\n135#2:544\n31#3,9:491\n31#3,9:503\n31#3,9:535\n610#4:513\n559#4:514\n1425#5,2:515\n1801#5,10:517\n2199#5:527\n2200#5:529\n1811#5:530\n1227#5:531\n1428#5:532\n1364#5,2:545\n1441#5,4:547\n777#5:592\n873#5:593\n2091#5,3:594\n874#5:597\n2199#5:603\n1745#5:604\n1820#5,3:605\n2091#5,3:608\n2200#5:611\n777#5:612\n873#5,2:613\n1379#5,2:615\n1408#5,4:617\n832#5:621\n862#5,2:622\n1801#5,10:624\n2199#5:634\n2200#5:636\n1811#5:637\n1227#5:674\n1239#5:675\n1#6:528\n1#6:635\n230#7,5:551\n230#7,5:556\n230#7,5:561\n230#7,5:566\n230#7,5:571\n230#7,5:582\n230#7,5:587\n230#7,5:598\n230#7,5:638\n230#7,5:643\n230#7,5:648\n230#7,5:659\n230#7,5:664\n230#7,5:669\n230#7,5:676\n441#8:576\n517#8,5:577\n441#8:653\n517#8,5:654\n*S KotlinDebug\n*F\n+ 1 EpisodesViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel\n*L\n66#1:489,2\n66#1:500\n75#1:501,2\n75#1:512\n107#1:533,2\n107#1:544\n66#1:491,9\n75#1:503,9\n107#1:535,9\n101#1:513\n101#1:514\n101#1:515,2\n102#1:517,10\n102#1:527\n102#1:529\n102#1:530\n102#1:531\n101#1:532\n110#1:545,2\n110#1:547,4\n195#1:592\n195#1:593\n196#1:594,3\n195#1:597\n298#1:603\n303#1:604\n303#1:605,3\n304#1:608,3\n298#1:611\n336#1:612\n336#1:613,2\n337#1:615,2\n337#1:617,4\n338#1:621\n338#1:622,2\n348#1:624,10\n348#1:634\n348#1:636\n348#1:637\n435#1:674\n438#1:675\n102#1:528\n348#1:635\n111#1:551,5\n140#1:556,5\n145#1:561,5\n159#1:566,5\n168#1:571,5\n180#1:582,5\n192#1:587,5\n205#1:598,5\n389#1:638,5\n394#1:643,5\n399#1:648,5\n405#1:659,5\n412#1:664,5\n419#1:669,5\n448#1:676,5\n179#1:576\n179#1:577,5\n404#1:653\n404#1:654,5\n*E\n"})
public final class EpisodesViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public EpisodesViewModel(EpisodesKey route, GetEpisodesForAnimeUseCase getEpisodes, GetAnimeByIdUseCase getAnimeById, GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguages, ObserveViewedEpisodesUseCase observeViewedEpisodes, MarkEpisodeViewedUseCase markEpisodeViewed2, UnmarkEpisodeViewedUseCase unmarkEpisodeViewed2, UserListsRepository userListsRepository, QueueDownloadUseCase queueDownload2, DownloadRepository downloadRepository, PremiumEntitlementAuthorizer premiumEntitlement) {
        void var2_2;
        EpisodesViewModel episodesViewModel;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)getEpisodes, (String)"getEpisodes");
        Intrinsics.checkNotNullParameter((Object)getAnimeById, (String)"getAnimeById");
        Intrinsics.checkNotNullParameter((Object)getEpisodeLanguages, (String)"getEpisodeLanguages");
        Intrinsics.checkNotNullParameter((Object)observeViewedEpisodes, (String)"observeViewedEpisodes");
        Intrinsics.checkNotNullParameter((Object)markEpisodeViewed2, (String)"markEpisodeViewed");
        Intrinsics.checkNotNullParameter((Object)unmarkEpisodeViewed2, (String)"unmarkEpisodeViewed");
        Intrinsics.checkNotNullParameter((Object)userListsRepository, (String)"userListsRepository");
        Intrinsics.checkNotNullParameter((Object)queueDownload2, (String)"queueDownload");
        Intrinsics.checkNotNullParameter((Object)downloadRepository, (String)"downloadRepository");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        this.route = route;
        this.getEpisodes = getEpisodes;
        this.getAnimeById = var3_3;
        this.getEpisodeLanguages = getEpisodeLanguages;
        this.observeViewedEpisodes = observeViewedEpisodes;
        this.markEpisodeViewed = markEpisodeViewed2;
        this.unmarkEpisodeViewed = unmarkEpisodeViewed2;
        this.userListsRepository = userListsRepository;
        this.queueDownload = queueDownload2;
        this.downloadRepository = downloadRepository;
        this.premiumEntitlement = premiumEntitlement;
        this.log = Logger.Companion.withTag("EpisodesVM");
        this.animeId = this.route.getAnimeId();
        this._uiState = StateFlowKt.MutableStateFlow((Object)new EpisodesUiState(false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFFFF));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (episodesViewModel.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 route=" + this.route + " (animeId=" + this.animeId + ")";
        }
        this.loadEpisodes();
        episodesViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)episodesViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(episodesViewModel, null){
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                        if (FlowKt.collectLatest(EpisodesViewModel.access$getObserveViewedEpisodes$p(this.this$0).invoke(EpisodesViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<List<? extends Integer>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ EpisodesViewModel this$0;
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
                                EpisodesUiState episodesUiState;
                                EpisodesUiState nextValue$iv;
                                void var3_3;
                                List list = (List)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, CollectionsKt.toSet((Iterable)((Iterable)viewedIds)), null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFEFFF)))) {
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
        episodesViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)episodesViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(episodesViewModel, null){
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                        if (FlowKt.collectLatest(EpisodesViewModel.access$getUserListsRepository$p(this.this$0).observeProgressForAnime(EpisodesViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<WatchProgress, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ EpisodesViewModel this$0;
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
                                EpisodesUiState episodesUiState;
                                EpisodesUiState nextValue$iv;
                                void var3_3;
                                WatchProgress watchProgress = (WatchProgress)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, (WatchProgress)progress, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFDFFF)))) {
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
        episodesViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)episodesViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(episodesViewModel, null){
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                        void var2_3;
                        void var1_1;
                        void $this$collectLatest$iv;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = (SharedFlow)EpisodesViewModel.access$getPremiumEntitlement$p(this.this$0).isPremium();
                        Function2 action$iv = (Function2)new Function2<Boolean, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ boolean Z$0;
                            private /* synthetic */ EpisodesViewModel this$0;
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
                                void premium;
                                Object prevValue$iv;
                                EpisodesUiState episodesUiState;
                                EpisodesUiState nextValue$iv;
                                void var3_3;
                                boolean bl = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, (boolean)premium, false, null, null, 0, false, null, null, null, false, null, 0x1FFBFFF)))) {
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observePremiumStatus.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.Z$0 = (Boolean)var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(boolean p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create((boolean)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        };
                        Intrinsics.checkNotNull((Object)$this$collectLatest$iv, (String)"null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.label = 1;
                        if (FlowKt.collectLatest((Flow)((Flow)$this$collectLatest$iv), (Function2)action$iv, (Continuation)((Continuation)this)) != object) throw new IllegalStateException("SharedFlow never completes, this call should never return.");
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        Function2 cfr_ignored_0 = (Function2)this.L$1;
                        SharedFlow cfr_ignored_1 = (SharedFlow)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new IllegalStateException("SharedFlow never completes, this call should never return.");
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

    public final StateFlow<EpisodesUiState> getUiState() {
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

    private final void loadEpisodes() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                        if (FlowKt.collectLatest(EpisodesViewModel.access$getGetAnimeById$p(this.this$0).invoke(EpisodesViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<Anime, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ EpisodesViewModel this$0;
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
                                void v1;
                                void v0;
                                EpisodesUiState episodesUiState;
                                EpisodesUiState nextValue$iv;
                                void var3_3;
                                Anime anime = (Anime)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                                do {
                                    void anime2;
                                    Object prevValue$iv = $this$update$iv.getValue();
                                    episodesUiState = (EpisodesUiState)prevValue$iv;
                                    v0 = anime2;
                                    v1 = anime2;
                                } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState, false, null, v0 != null ? v0.getName() : null, v1 != null ? v1.getPoster() : null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFFF3))));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadEpisodes.1 var2_2;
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                        if (FlowKt.collectLatest(EpisodesViewModel.access$getGetEpisodes$p(this.this$0).invoke(EpisodesViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<List<? extends Episode>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ EpisodesViewModel this$0;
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
                                        EpisodesUiState episodesUiState;
                                        EpisodesUiState nextValue$iv;
                                        void var3_4;
                                        ResultKt.throwOnFailure((Object)$result);
                                        MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                                        while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, (List)episodes, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFFEE)))) {
                                        }
                                        EpisodesViewModel.access$applyFilters(this.this$0);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)list);
                                        this.label = 1;
                                        if (EpisodesViewModel.access$loadLanguages(this.this$0, (List)episodes, (Continuation)this) != object) return Unit.INSTANCE;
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
                                loadEpisodes.1 var2_2;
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
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object loadLanguages(List<Episode> episodes, Continuation<? super Unit> $completion) {
        if (!($completion instanceof loadLanguages.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ EpisodesViewModel this$0;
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
                    return EpisodesViewModel.access$loadLanguages(this.this$0, null, (Continuation)this);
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
                    $this$associateTo$iv$iv = (EpisodesUiState)prevValue$iv;
                    nextValue$iv = EpisodesUiState.copy$default$134b3f76($this$associateTo$iv$iv, false, null, null, null, null, null, false, 0, 0, 0, null, languagesMap, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFF7FF);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
                this.refreshDownloadRanges();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void observePremiumStatus() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public final void openBulkDownload() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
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
                Object prevValue$iv;
                EpisodesUiState episodesUiState;
                EpisodesUiState nextValue$iv;
                void var3_5;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (!EpisodesViewModel.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                    EpisodesUiState episodesUiState2;
                    EpisodesUiState nextValue$iv2;
                    Object prevValue$iv2;
                    MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                    while (!$this$update$iv.compareAndSet(prevValue$iv2 = $this$update$iv.getValue(), (Object)(nextValue$iv2 = EpisodesUiState.copy$default$134b3f76(episodesUiState2 = (EpisodesUiState)prevValue$iv2, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, "Solo usuarios Premium pueden descargar", 0xFFFFFF)))) {
                    }
                    return Unit.INSTANCE;
                }
                AnimeLanguage animeLanguage = ((EpisodesUiState)EpisodesViewModel.access$get_uiState$p(this.this$0).getValue()).getSelectedDownloadLanguage();
                if (animeLanguage == null) {
                    animeLanguage = (AnimeLanguage)((Object)CollectionsKt.firstOrNull((List)EpisodesViewModel.access$availableDownloadLanguages(this.this$0)));
                }
                AnimeLanguage language = animeLanguage;
                MutableStateFlow $this$update$iv = EpisodesViewModel.access$get_uiState$p(this.this$0);
                while (!$this$update$iv.compareAndSet((Object)var3_5, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, true, language, null, 0, false, null, null, null, false, null, 33456127)))) {
                }
                EpisodesViewModel.access$refreshDownloadRanges(this.this$0);
                return Unit.INSTANCE;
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
    public final void closeBulkDownload() {
        if (!((EpisodesUiState)this._uiState.getValue()).isQueueingDownloads()) {
            EpisodesUiState episodesUiState;
            void var2_2;
            MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                episodesUiState = (EpisodesUiState)prevValue$iv;
                EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FF7FFF);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)episodesUiState));
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void selectDownloadLanguage(AnimeLanguage language) {
        Object prevValue$iv;
        EpisodesUiState episodesUiState;
        EpisodesUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, language, null, 0, false, "", CollectionsKt.emptyList(), null, false, null, 25362431)))) {
        }
        this.refreshDownloadRanges();
    }

    /*
     * WARNING - void declaration
     */
    public final void selectDownloadRange(int index) {
        Object prevValue$iv;
        EpisodesUiState it;
        EpisodesUiState nextValue$iv;
        void var3_3;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(it = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, RangesKt.coerceIn((int)index, (int)0, (int)RangesKt.coerceAtLeast((int)(it.getDownloadRanges().size() - 1), (int)0)), false, null, null, null, false, null, 0x1F3FFFF)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void selectCustomDownloadRange() {
        void var3_3;
        void var2_2;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            EpisodesUiState state2 = (EpisodesUiState)prevValue$iv;
            CustomDownloadSelection selection = EpisodesViewModel.resolveCustomDownloadRange(state2, state2.getCustomDownloadRangeText());
            EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(state2, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, true, null, selection.getEpisodes(), selection.getError(), false, null, 26738687);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void updateCustomDownloadRange(String value) {
        CustomDownloadSelection selection;
        Object prevValue$iv;
        EpisodesUiState state2;
        EpisodesUiState nextValue$iv;
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        String string2 = value;
        CharSequence charSequence = string2;
        Appendable destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char it = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!(Character.isDigit(element$iv$iv) || it == '-' || it == ',' || CharsKt.isWhitespace((char)it))) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String normalized = ((StringBuilder)destination$iv$iv).toString();
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)charSequence, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(state2 = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, true, normalized, (selection = EpisodesViewModel.resolveCustomDownloadRange(state2, normalized)).getEpisodes(), selection.getError(), false, null, 25690111)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissDownloadMessage() {
        EpisodesUiState episodesUiState;
        void var2_2;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            episodesUiState = (EpisodesUiState)prevValue$iv;
            EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0xFFFFFF);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)episodesUiState));
    }

    /*
     * WARNING - void declaration
     */
    private final List<AnimeLanguage> availableDownloadLanguages() {
        void var2_2;
        Object object = (Iterable)AnimeLanguage.getEntries();
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            boolean bl;
            Object element$iv$iv = object.next();
            AnimeLanguage language = (AnimeLanguage)((Object)element$iv$iv);
            Iterable $this$any$iv = ((EpisodesUiState)this._uiState.getValue()).getEpisodeLanguages().values();
            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                for (Object object2 : $this$any$iv) {
                    if (!(object2 = (List)object2).contains((Object)language)) continue;
                    bl = true;
                    break;
                }
            } else {
                bl = false;
            }
            if (!bl) continue;
            destination$iv$iv.add(var3_3);
        }
        return (List)var2_2;
    }

    private final void refreshDownloadRanges() {
        CustomDownloadSelection customSelection;
        EpisodesUiState current;
        EpisodesUiState updated;
        EpisodesUiState nextValue$iv;
        Object prevValue$iv;
        List<DownloadEpisodeRange> list;
        List<DownloadEpisodeRange> list2;
        AnimeLanguage language;
        EpisodesUiState state2 = (EpisodesUiState)this._uiState.getValue();
        AnimeLanguage animeLanguage = state2.getSelectedDownloadLanguage();
        if (animeLanguage == null) {
            animeLanguage = language = (AnimeLanguage)((Object)CollectionsKt.firstOrNull(this.availableDownloadLanguages()));
        }
        if (animeLanguage != null) {
            AnimeLanguage it = animeLanguage;
            list2 = DownloadBatchKt.planDownloadRanges(state2.getAllEpisodes(), state2.getEpisodeLanguages(), it);
        } else {
            list2 = list = null;
        }
        if (list2 == null) {
            list = CollectionsKt.emptyList();
        }
        List<DownloadEpisodeRange> ranges = list;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(updated = EpisodesUiState.copy$default$134b3f76(current = (EpisodesUiState)prevValue$iv, false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, language, ranges, RangesKt.coerceIn((int)current.getSelectedDownloadRange(), (int)0, (int)RangesKt.coerceAtLeast((int)(ranges.size() - 1), (int)0)), false, null, null, null, false, null, 0x1F8FFFF), false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, (customSelection = EpisodesViewModel.resolveCustomDownloadRange(updated, updated.getCustomDownloadRangeText())).getEpisodes(), customSelection.getError(), false, null, 0x19FFFFF)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void queueSelectedRange() {
        void var2_3;
        void var1_1;
        void var3_4;
        List<Episode> list;
        EpisodesUiState state2 = (EpisodesUiState)this._uiState.getValue();
        AnimeLanguage animeLanguage = state2.getSelectedDownloadLanguage();
        if (animeLanguage == null) {
            return;
        }
        AnimeLanguage language = animeLanguage;
        if (state2.isCustomDownloadRange()) {
            list = state2.getCustomDownloadEpisodes();
        } else {
            DownloadEpisodeRange downloadEpisodeRange = (DownloadEpisodeRange)CollectionsKt.getOrNull(state2.getDownloadRanges(), (int)state2.getSelectedDownloadRange());
            list = downloadEpisodeRange != null ? downloadEpisodeRange.getEpisodes() : null;
            if (list == null) {
                List<Episode> selectedEpisodes;
                list = selectedEpisodes = CollectionsKt.emptyList();
            }
        }
        if (list.isEmpty()) {
            return;
        }
        Integer n = StringsKt.toIntOrNull((String)language.getCode());
        if (n == null) {
            return;
        }
        int languageCode = n;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (List<Episode>)var3_4, (EpisodesUiState)var1_1, (int)var2_3, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Ref.IntRef L$3$5f790d9c;
            private Ref.ObjectRef L$4$5f790d9c;
            private Object L$5;
            private Object L$6;
            private int I$0;
            private int label;
            private /* synthetic */ EpisodesViewModel this$0;
            private /* synthetic */ List<Episode> $selectedEpisodes;
            private /* synthetic */ EpisodesUiState $state;
            private /* synthetic */ int $languageCode;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$selectedEpisodes = var2_2;
                this.$state = var3_3;
                this.$languageCode = $languageCode;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 16[WHILELOOP]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static CustomDownloadSelection resolveCustomDownloadRange(EpisodesUiState state2, String input) {
        void var2_3;
        Object preview;
        void $this$filterNotTo$iv$iv;
        Iterable $this$associateByTo$iv$iv;
        if (StringsKt.isBlank((CharSequence)((CharSequence)input))) {
            return new CustomDownloadSelection(null, null, 3);
        }
        LinkedHashSet requestedNumbers = new LinkedHashSet();
        CharSequence charSequence = (CharSequence)input;
        char[] cArray = new char[1];
        input = cArray;
        cArray[0] = 44;
        input = StringsKt.split$default((CharSequence)charSequence, (char[])input, (boolean)false, (int)0, (int)6, null);
        Object object = input.iterator();
        block0: while (object.hasNext()) {
            int n;
            boolean bl;
            Object $this$mapTo$iv$iv;
            Iterable iterable;
            Object t = object.next();
            String string2 = (String)t;
            String part = ((Object)StringsKt.trim((CharSequence)string2)).toString();
            if (((CharSequence)part).length() == 0) {
                return new CustomDownloadSelection(null, "Completa cada rango separado por comas", 1);
            }
            char[] cArray2 = new char[1];
            char[] cArray3 = cArray2;
            cArray2[0] = 45;
            Iterable iterable2 = iterable = (Iterable)StringsKt.split$default((CharSequence)part, (char[])cArray3, (boolean)false, (int)0, (int)6, null);
            Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
            input = $this$mapTo$iv$iv.iterator();
            while (input.hasNext()) {
                Object t2 = input.next();
                String string3 = (String)t2;
                $this$mapTo$iv$iv = collection;
                $this$mapTo$iv$iv.add(((Object)StringsKt.trim((CharSequence)string3)).toString());
            }
            List list = (List)collection;
            int n2 = list.size();
            boolean bl2 = n2 > 0 ? n2 < 3 : false;
            if (!bl2) return new CustomDownloadSelection(null, "Usa un formato como 1-4, 6-9", 1);
            Iterable iterable3 = list;
            if (!((Collection)iterable3).isEmpty()) {
                $this$mapTo$iv$iv = iterable3.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    Object e = $this$mapTo$iv$iv.next();
                    input = (String)e;
                    if (!(((CharSequence)input).length() == 0)) continue;
                    bl = true;
                    break;
                }
            } else {
                bl = false;
            }
            if (bl) {
                return new CustomDownloadSelection(null, "Usa un formato como 1-4, 6-9", 1);
            }
            Integer n3 = StringsKt.toIntOrNull((String)((String)list.get(0)));
            if (n3 == null) {
                return new CustomDownloadSelection(null, "El cap\u00edtulo '" + part + "' no es v\u00e1lido", 1);
            }
            int n4 = n3;
            if (list.size() == 2) {
                Integer n5 = StringsKt.toIntOrNull((String)((String)list.get(1)));
                if (n5 == null) return new CustomDownloadSelection(null, "El rango '" + part + "' no es v\u00e1lido", 1);
                v7 = n5;
            } else {
                v7 = n = n4;
            }
            if (n4 <= 0 || n <= 0 || n4 > n) {
                return new CustomDownloadSelection(null, "El rango '" + part + "' no es v\u00e1lido", 1);
            }
            long l = (long)n - (long)n4 + 1L;
            if (l > 20L) {
                return new CustomDownloadSelection(null, "Puedes seleccionar m\u00e1ximo 20 cap\u00edtulos", 1);
            }
            int number = n4;
            if (number > n) continue;
            while (true) {
                ((Collection)requestedNumbers).add(number);
                if (requestedNumbers.size() > 20) {
                    return new CustomDownloadSelection(null, "Puedes seleccionar m\u00e1ximo 20 cap\u00edtulos", 1);
                }
                if (number == n) continue block0;
                ++number;
            }
        }
        AnimeLanguage animeLanguage = ((EpisodesUiState)state2).getSelectedDownloadLanguage();
        if (animeLanguage == null) {
            return new CustomDownloadSelection(null, null, 3);
        }
        AnimeLanguage language = animeLanguage;
        object = ((EpisodesUiState)state2).getAllEpisodes();
        Iterable iterable = object;
        Collection destination$iv$iv = new ArrayList();
        for (Object t : iterable) {
            Episode episode = (Episode)t;
            List list = ((EpisodesUiState)state2).getEpisodeLanguages().get(episode.getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (!list.contains((Object)language)) continue;
            destination$iv$iv.add(t);
        }
        Iterable $this$associateBy$iv = (List)destination$iv$iv;
        int n = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        Object destination$iv$iv2 = new LinkedHashMap(n);
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            Episode episode = (Episode)element$iv$iv;
            state2 = destination$iv$iv2;
            state2.put(episode.getNumber(), element$iv$iv);
        }
        List availableByNumber = destination$iv$iv2;
        destination$iv$iv2 = requestedNumbers;
        $this$associateByTo$iv$iv = destination$iv$iv2;
        destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            int n6 = ((Number)element$iv$iv).intValue();
            if (availableByNumber.containsKey(n6)) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        Iterable missing = (List)destination$iv$iv2;
        if (!((Collection)missing).isEmpty()) {
            preview = CollectionsKt.joinToString$default((Iterable)CollectionsKt.take((Iterable)missing, (int)5), null, null, null, (int)0, null, null, (int)63, null);
            String string4 = missing.size() > 5 ? "\u2026" : "";
            return new CustomDownloadSelection(null, "No disponibles en " + language.getShortName() + ": " + (String)preview + string4, 1);
        }
        preview = (Iterable)var2_3;
        missing = preview;
        destination$iv$iv2 = new ArrayList();
        Object object2 = object;
        Iterator iterator = object2.iterator();
        while (iterator.hasNext()) {
            void var1_1;
            Object t = iterator.next();
            language = t;
            language = t;
            int n7 = ((Number)t).intValue();
            if ((Episode)availableByNumber.get((Object)n7) == null) continue;
            destination$iv$iv2.add(var1_1);
        }
        List list = (List)destination$iv$iv2;
        return new CustomDownloadSelection(list, null, 2);
    }

    private final void loadViewedEpisodes() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    private final void loadKeepWatching() {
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
            private /* synthetic */ EpisodesViewModel this$0;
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
                        boolean isViewed = ((EpisodesUiState)EpisodesViewModel.access$get_uiState$p(this.this$0).getValue()).getViewedEpisodeIds().contains(Boxing.boxInt((int)this.$episodeId));
                        if (!isViewed) break;
                        this.Z$0 = isViewed;
                        this.label = 1;
                        if (EpisodesViewModel.access$getUnmarkEpisodeViewed$p(this.this$0).invoke(this.$episodeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                if (EpisodesViewModel.access$getMarkEpisodeViewed$p(this.this$0).invoke(this.$episodeId, EpisodesViewModel.access$getAnimeId$p(this.this$0), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
     * WARNING - void declaration
     */
    public final void retry() {
        EpisodesUiState episodesUiState;
        void var2_2;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            episodesUiState = (EpisodesUiState)prevValue$iv;
            EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState, true, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFFFC);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)episodesUiState));
        this.loadEpisodes();
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleSort() {
        void var3_3;
        void var2_2;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            EpisodesUiState it;
            EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, !(it = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue())).isSortAsc(), 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554111);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
        this.applyFilters();
    }

    /*
     * WARNING - void declaration
     */
    public final void updatePageSize(int size) {
        Object prevValue$iv;
        EpisodesUiState episodesUiState;
        EpisodesUiState nextValue$iv;
        void var3_3;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, false, size, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33554047)))) {
        }
        this.applyFilters();
    }

    /*
     * WARNING - void declaration
     */
    public final void updateEpisodeSearch(String query) {
        Object prevValue$iv;
        EpisodesUiState nextValue$iv;
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        String string2 = query;
        CharSequence charSequence = string2;
        Object destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String numericQuery = ((StringBuilder)destination$iv$iv).toString();
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)charSequence, (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76((EpisodesUiState)(destination$iv$iv = (EpisodesUiState)(prevValue$iv = $this$update$iv.getValue())), false, null, null, null, null, null, false, 0, 0, 0, numericQuery, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFAFF)))) {
        }
        this.applyFilters();
    }

    /*
     * WARNING - void declaration
     */
    public final void nextPage() {
        boolean bl = true;
        Object object = null;
        object = this;
        object = (EpisodesUiState)object._uiState.getValue();
        int totalPages = EpisodesViewModel.calculateTotalPages((EpisodesUiState)object);
        if (((EpisodesUiState)this._uiState.getValue()).getCurrentPage() < totalPages - 1) {
            void var3_6;
            void var2_5;
            MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                EpisodesUiState it = (EpisodesUiState)prevValue$iv;
                EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, false, 0, it.getCurrentPage() + 1, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFEFF);
            } while (!$this$update$iv.compareAndSet((Object)var2_5, (Object)var3_6));
            this.applyFilters();
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void previousPage() {
        if (((EpisodesUiState)this._uiState.getValue()).getCurrentPage() > 0) {
            void var3_3;
            void var2_2;
            MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                EpisodesUiState it = (EpisodesUiState)prevValue$iv;
                EpisodesUiState nextValue$iv = EpisodesUiState.copy$default$134b3f76(it, false, null, null, null, null, null, false, 0, it.getCurrentPage() - 1, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFEFF);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
            this.applyFilters();
        }
    }

    /*
     * WARNING - void declaration
     */
    private static int calculateTotalPages(EpisodesUiState state2) {
        void var0_1;
        void var1_2;
        int size = EpisodeNavigationPolicyKt.filterEpisodesByNumber(state2.getAllEpisodes(), state2.getEpisodeSearchQuery()).size();
        int pageSize = state2.getPageSize();
        if (size <= 0 || pageSize <= 0) {
            return 1;
        }
        return RangesKt.coerceAtLeast((int)((var1_2 + pageSize - true) / var0_1), (int)1);
    }

    private static /* synthetic */ int calculateTotalPages$default$1fe54a6e(EpisodesViewModel episodesViewModel, EpisodesUiState episodesUiState, int n) {
        episodesUiState = (EpisodesUiState)episodesViewModel._uiState.getValue();
        return EpisodesViewModel.calculateTotalPages(episodesUiState);
    }

    private final void applyFilters() {
        EpisodesUiState episodesUiState;
        EpisodesUiState nextValue$iv;
        Object prevValue$iv;
        List list;
        List list2;
        EpisodesUiState state2 = (EpisodesUiState)this._uiState.getValue();
        if (state2.isSortAsc()) {
            var3_2 = EpisodeNavigationPolicyKt.filterEpisodesByNumber(state2.getAllEpisodes(), state2.getEpisodeSearchQuery());
            list2 = CollectionsKt.sortedWith((Iterable)var3_2, (Comparator)new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var1_1;
                    Comparable comparable;
                    a = (Episode)a;
                    Episode it = (Episode)((Object)comparable);
                    comparable = Integer.valueOf(((Episode)a).getNumber());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getNumber()));
                }
            });
        } else {
            var3_2 = EpisodeNavigationPolicyKt.filterEpisodesByNumber(state2.getAllEpisodes(), state2.getEpisodeSearchQuery());
            list2 = CollectionsKt.sortedWith((Iterable)var3_2, (Comparator)new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    b = (Episode)b;
                    Episode it = (Episode)((Object)comparable);
                    comparable = Integer.valueOf(((Episode)b).getNumber());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getNumber()));
                }
            });
        }
        List sorted = list2;
        int totalPages = EpisodesViewModel.calculateTotalPages(state2);
        int safePage = RangesKt.coerceIn((int)state2.getCurrentPage(), (int)0, (int)RangesKt.coerceAtLeast((int)(totalPages - 1), (int)0));
        int start2 = safePage * state2.getPageSize();
        if (start2 < sorted.size()) {
            int n = start2;
            list = sorted.subList(n, RangesKt.coerceAtMost((int)(n + state2.getPageSize()), (int)sorted.size()));
        } else {
            list = CollectionsKt.emptyList();
        }
        List paged = list;
        MutableStateFlow<EpisodesUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = EpisodesUiState.copy$default$134b3f76(episodesUiState = (EpisodesUiState)prevValue$iv, false, null, null, null, null, paged, false, 0, safePage, totalPages, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 33553631)))) {
        }
    }

    public static final /* synthetic */ GetAnimeByIdUseCase access$getGetAnimeById$p(EpisodesViewModel $this) {
        return $this.getAnimeById;
    }

    public static final /* synthetic */ int access$getAnimeId$p(EpisodesViewModel $this) {
        return $this.animeId;
    }

    public static final /* synthetic */ MutableStateFlow access$get_uiState$p(EpisodesViewModel $this) {
        return $this._uiState;
    }

    public static final /* synthetic */ GetEpisodesForAnimeUseCase access$getGetEpisodes$p(EpisodesViewModel $this) {
        return $this.getEpisodes;
    }

    public static final /* synthetic */ void access$applyFilters(EpisodesViewModel $this) {
        $this.applyFilters();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$loadLanguages(EpisodesViewModel $this, List episodes, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.loadLanguages((List<Episode>)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ PremiumEntitlementAuthorizer access$getPremiumEntitlement$p(EpisodesViewModel $this) {
        return $this.premiumEntitlement;
    }

    public static final /* synthetic */ List access$availableDownloadLanguages(EpisodesViewModel $this) {
        return $this.availableDownloadLanguages();
    }

    public static final /* synthetic */ void access$refreshDownloadRanges(EpisodesViewModel $this) {
        $this.refreshDownloadRanges();
    }

    public static final /* synthetic */ DownloadRepository access$getDownloadRepository$p(EpisodesViewModel $this) {
        return $this.downloadRepository;
    }

    public static final /* synthetic */ QueueDownloadUseCase access$getQueueDownload$p(EpisodesViewModel $this) {
        return $this.queueDownload;
    }

    public static final /* synthetic */ ObserveViewedEpisodesUseCase access$getObserveViewedEpisodes$p(EpisodesViewModel $this) {
        return $this.observeViewedEpisodes;
    }

    public static final /* synthetic */ UserListsRepository access$getUserListsRepository$p(EpisodesViewModel $this) {
        return $this.userListsRepository;
    }

    public static final /* synthetic */ UnmarkEpisodeViewedUseCase access$getUnmarkEpisodeViewed$p(EpisodesViewModel $this) {
        return $this.unmarkEpisodeViewed;
    }

    public static final /* synthetic */ MarkEpisodeViewedUseCase access$getMarkEpisodeViewed$p(EpisodesViewModel $this) {
        return $this.markEpisodeViewed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$CustomDownloadSelection;", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "error", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getEpisodes", "()Ljava/util/List;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class CustomDownloadSelection {
        private final List<Episode> episodes;
        private final String error;

        /*
         * WARNING - void declaration
         */
        private CustomDownloadSelection(List<Episode> episodes, String error) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            this.episodes = var1_1;
            this.error = var2_2;
        }

        public /* synthetic */ CustomDownloadSelection(List list, String string2, int n) {
            if ((n & 1) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            this(list, string2);
        }

        public final List<Episode> getEpisodes() {
            return this.episodes;
        }

        public final String getError() {
            return this.error;
        }

        private List<Episode> component1() {
            return this.episodes;
        }

        private String component2() {
            return this.error;
        }

        /*
         * WARNING - void declaration
         */
        private static CustomDownloadSelection copy(List<Episode> episodes, String error) {
            void var1_1;
            List<Episode> list;
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            return new CustomDownloadSelection(list, (String)var1_1);
        }

        private static /* synthetic */ CustomDownloadSelection copy$default$6862f0cb(CustomDownloadSelection object, List object2, String string2, int n) {
            if ((n & 1) != 0) {
                object2 = ((CustomDownloadSelection)object).episodes;
            }
            if ((n & 2) != 0) {
                string2 = ((CustomDownloadSelection)object).error;
            }
            List<Episode> list = object2;
            object2 = string2;
            object = list;
            Intrinsics.checkNotNullParameter(list, (String)"episodes");
            return new CustomDownloadSelection((List<Episode>)object, (String)object2);
        }

        public final String toString() {
            return "CustomDownloadSelection(episodes=" + this.episodes + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            int n = ((Object)this.episodes).hashCode();
            n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            CustomDownloadSelection customDownloadSelection;
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomDownloadSelection)) {
                return false;
            }
            customDownloadSelection = customDownloadSelection;
            if (!Intrinsics.areEqual(this.episodes, customDownloadSelection.episodes)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.error, (Object)customDownloadSelection.error);
        }

        public CustomDownloadSelection() {
            this(null, null, 3);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00bf\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b%\u0010&J\t\u0010G\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\t\u0010M\u001a\u00020\u0003H\u00c6\u0003J\t\u0010N\u001a\u00020\u000eH\u00c6\u0003J\t\u0010O\u001a\u00020\u000eH\u00c6\u0003J\t\u0010P\u001a\u00020\u000eH\u00c6\u0003J\t\u0010Q\u001a\u00020\u0005H\u00c6\u0003J\u001b\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013H\u00c6\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\t\u0010U\u001a\u00020\u0003H\u00c6\u0003J\t\u0010V\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001d0\tH\u00c6\u0003J\t\u0010Y\u001a\u00020\u000eH\u00c6\u0003J\t\u0010Z\u001a\u00020\u0003H\u00c6\u0003J\t\u0010[\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010^\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u00c1\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010#\u001a\u00020\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010a\u001a\u00020\u00032\b\u0010b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010c\u001a\u00020\u000eH\u00d6\u0081\u0004J\n\u0010d\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010'R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0011\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0011\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010)R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0019\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010'R\u0011\u0010\u001a\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0011\u0010\u001e\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0011\u0010\u001f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010'R\u0011\u0010 \u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0011\u0010#\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010'R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0013\u0010C\u001a\u0004\u0018\u00010D8F\u00a2\u0006\u0006\u001a\u0004\bE\u0010F\u00ca\u0001\f\bf\u0012\b\bg\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "", "isLoading", "", "error", "", "animeName", "animePoster", "allEpisodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "filteredEpisodes", "isSortAsc", "pageSize", "", "currentPage", "totalPages", "episodeSearchQuery", "episodeLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "isPremium", "showBulkDownload", "selectedDownloadLanguage", "downloadRanges", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEpisodeRange;", "selectedDownloadRange", "isCustomDownloadRange", "customDownloadRangeText", "customDownloadEpisodes", "customDownloadRangeError", "isQueueingDownloads", "downloadMessage", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZIIILjava/lang/String;Ljava/util/Map;Ljava/util/Set;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;ZZLcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Ljava/util/List;IZLjava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "getAnimeName", "getAnimePoster", "getAllEpisodes", "()Ljava/util/List;", "getFilteredEpisodes", "getPageSize", "()I", "getCurrentPage", "getTotalPages", "getEpisodeSearchQuery", "getEpisodeLanguages", "()Ljava/util/Map;", "getViewedEpisodeIds", "()Ljava/util/Set;", "getLastProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getShowBulkDownload", "getSelectedDownloadLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getDownloadRanges", "getSelectedDownloadRange", "getCustomDownloadRangeText", "getCustomDownloadEpisodes", "getCustomDownloadRangeError", "getDownloadMessage", "resumeAction", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "getResumeAction", "()Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class EpisodesUiState {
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

        /*
         * WARNING - void declaration
         */
        private EpisodesUiState(boolean isLoading, String error, String animeName, String animePoster, List<Episode> allEpisodes, List<Episode> filteredEpisodes, boolean isSortAsc, int pageSize, int currentPage, int totalPages, String episodeSearchQuery, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds, WatchProgress lastProgress, boolean isPremium2, boolean showBulkDownload, AnimeLanguage selectedDownloadLanguage, List<DownloadEpisodeRange> downloadRanges, int selectedDownloadRange, boolean isCustomDownloadRange, String customDownloadRangeText, List<Episode> customDownloadEpisodes, String customDownloadRangeError, boolean isQueueingDownloads, String downloadMessage) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(allEpisodes, (String)"allEpisodes");
            Intrinsics.checkNotNullParameter(filteredEpisodes, (String)"filteredEpisodes");
            Intrinsics.checkNotNullParameter((Object)episodeSearchQuery, (String)"episodeSearchQuery");
            Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
            Intrinsics.checkNotNullParameter(viewedEpisodeIds, (String)"viewedEpisodeIds");
            Intrinsics.checkNotNullParameter(downloadRanges, (String)"downloadRanges");
            Intrinsics.checkNotNullParameter((Object)customDownloadRangeText, (String)"customDownloadRangeText");
            Intrinsics.checkNotNullParameter(customDownloadEpisodes, (String)"customDownloadEpisodes");
            this.isLoading = var1_1;
            this.error = var2_2;
            this.animeName = var3_3;
            this.animePoster = animePoster;
            this.allEpisodes = allEpisodes;
            this.filteredEpisodes = filteredEpisodes;
            this.isSortAsc = isSortAsc;
            this.pageSize = pageSize;
            this.currentPage = currentPage;
            this.totalPages = totalPages;
            this.episodeSearchQuery = episodeSearchQuery;
            this.episodeLanguages = episodeLanguages;
            this.viewedEpisodeIds = viewedEpisodeIds;
            this.lastProgress = lastProgress;
            this.isPremium = isPremium2;
            this.showBulkDownload = showBulkDownload;
            this.selectedDownloadLanguage = selectedDownloadLanguage;
            this.downloadRanges = downloadRanges;
            this.selectedDownloadRange = selectedDownloadRange;
            this.isCustomDownloadRange = isCustomDownloadRange;
            this.customDownloadRangeText = customDownloadRangeText;
            this.customDownloadEpisodes = customDownloadEpisodes;
            this.customDownloadRangeError = customDownloadRangeError;
            this.isQueueingDownloads = isQueueingDownloads;
            this.downloadMessage = downloadMessage;
        }

        public /* synthetic */ EpisodesUiState(boolean bl, String string2, String string3, String string4, List list, List list2, boolean bl2, int n, int n2, int n3, String string5, Map map2, Set set, WatchProgress watchProgress, boolean bl3, boolean bl4, AnimeLanguage animeLanguage, List list3, int n4, boolean bl5, String string6, List list4, String string7, boolean bl6, String string8, int n5) {
            list = CollectionsKt.emptyList();
            list2 = CollectionsKt.emptyList();
            string5 = "";
            map2 = MapsKt.emptyMap();
            set = SetsKt.emptySet();
            list3 = CollectionsKt.emptyList();
            string6 = "";
            list4 = CollectionsKt.emptyList();
            this(true, null, null, null, list, list2, false, 25, 0, 1, string5, map2, set, null, false, false, null, list3, 0, false, string6, list4, null, false, null);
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

        /*
         * WARNING - void declaration
         */
        private static EpisodesUiState copy(boolean isLoading, String error, String animeName, String animePoster, List<Episode> allEpisodes, List<Episode> filteredEpisodes, boolean isSortAsc, int pageSize, int currentPage, int totalPages, String episodeSearchQuery, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds, WatchProgress lastProgress, boolean isPremium2, boolean showBulkDownload, AnimeLanguage selectedDownloadLanguage, List<DownloadEpisodeRange> downloadRanges, int selectedDownloadRange, boolean isCustomDownloadRange, String customDownloadRangeText, List<Episode> customDownloadEpisodes, String customDownloadRangeError, boolean isQueueingDownloads, String downloadMessage) {
            void var3_3;
            void var2_2;
            void var1_1;
            boolean bl;
            Intrinsics.checkNotNullParameter(allEpisodes, (String)"allEpisodes");
            Intrinsics.checkNotNullParameter(filteredEpisodes, (String)"filteredEpisodes");
            Intrinsics.checkNotNullParameter((Object)episodeSearchQuery, (String)"episodeSearchQuery");
            Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
            Intrinsics.checkNotNullParameter(viewedEpisodeIds, (String)"viewedEpisodeIds");
            Intrinsics.checkNotNullParameter(downloadRanges, (String)"downloadRanges");
            Intrinsics.checkNotNullParameter((Object)customDownloadRangeText, (String)"customDownloadRangeText");
            Intrinsics.checkNotNullParameter(customDownloadEpisodes, (String)"customDownloadEpisodes");
            return new EpisodesUiState(bl, (String)var1_1, (String)var2_2, (String)var3_3, allEpisodes, filteredEpisodes, isSortAsc, pageSize, currentPage, totalPages, episodeSearchQuery, episodeLanguages, viewedEpisodeIds, lastProgress, isPremium2, showBulkDownload, selectedDownloadLanguage, downloadRanges, selectedDownloadRange, isCustomDownloadRange, customDownloadRangeText, customDownloadEpisodes, customDownloadRangeError, isQueueingDownloads, downloadMessage);
        }

        /*
         * WARNING - void declaration
         */
        public static /* synthetic */ EpisodesUiState copy$default$134b3f76(EpisodesUiState episodesUiState, boolean bl, String string2, String string3, String object, List list, List list2, boolean bl2, int n, int n2, int n3, String object2, Map object3, Set object4, WatchProgress watchProgress, boolean bl3, boolean bl4, AnimeLanguage object5, List list3, int n4, boolean bl5, String object6, List object7, String string4, boolean bl6, String string5, int n5) {
            String string6;
            boolean bl7;
            String string7;
            Object object8;
            Object object9;
            boolean bl8;
            boolean bl9;
            List<DownloadEpisodeRange> list4;
            Object object10;
            boolean bl10;
            boolean bl11;
            WatchProgress watchProgress2;
            Object object11;
            Object object12;
            Object object13;
            int n6;
            int n7;
            int n8;
            boolean bl12;
            void var26_38;
            if ((var26_38 & 1) != 0) {
                bl = episodesUiState.isLoading;
            }
            if ((var26_38 & 2) != 0) {
                string2 = episodesUiState.error;
            }
            if ((var26_38 & 4) != 0) {
                string3 = episodesUiState.animeName;
            }
            if ((var26_38 & 8) != 0) {
                object = episodesUiState.animePoster;
            }
            if ((var26_38 & 0x10) != 0) {
                list = episodesUiState.allEpisodes;
            }
            if ((var26_38 & 0x20) != 0) {
                list2 = episodesUiState.filteredEpisodes;
            }
            if ((var26_38 & 0x40) != 0) {
                bl12 = episodesUiState.isSortAsc;
            }
            if ((var26_38 & 0x80) != 0) {
                n8 = episodesUiState.pageSize;
            }
            if ((var26_38 & 0x100) != 0) {
                n7 = episodesUiState.currentPage;
            }
            if ((var26_38 & 0x200) != 0) {
                n6 = episodesUiState.totalPages;
            }
            if ((var26_38 & 0x400) != 0) {
                object13 = episodesUiState.episodeSearchQuery;
            }
            if ((var26_38 & 0x800) != 0) {
                object12 = episodesUiState.episodeLanguages;
            }
            if ((var26_38 & 0x1000) != 0) {
                object11 = episodesUiState.viewedEpisodeIds;
            }
            if ((var26_38 & 0x2000) != 0) {
                watchProgress2 = episodesUiState.lastProgress;
            }
            if ((var26_38 & 0x4000) != 0) {
                bl11 = episodesUiState.isPremium;
            }
            if ((var26_38 & 0x8000) != 0) {
                bl10 = episodesUiState.showBulkDownload;
            }
            if ((var26_38 & 0x10000) != 0) {
                object10 = episodesUiState.selectedDownloadLanguage;
            }
            if ((var26_38 & 0x20000) != 0) {
                list4 = episodesUiState.downloadRanges;
            }
            if ((var26_38 & 0x40000) != 0) {
                bl9 = episodesUiState.selectedDownloadRange;
            }
            if ((var26_38 & 0x80000) != 0) {
                bl8 = episodesUiState.isCustomDownloadRange;
            }
            if ((var26_38 & 0x100000) != 0) {
                object9 = episodesUiState.customDownloadRangeText;
            }
            if ((var26_38 & 0x200000) != 0) {
                object8 = episodesUiState.customDownloadEpisodes;
            }
            if ((var26_38 & 0x400000) != 0) {
                string7 = episodesUiState.customDownloadRangeError;
            }
            if ((var26_38 & 0x800000) != 0) {
                bl7 = episodesUiState.isQueueingDownloads;
            }
            if ((var26_38 & 0x1000000) != 0) {
                string6 = episodesUiState.downloadMessage;
            }
            String string8 = string2;
            String string9 = string3;
            List<Episode> list5 = object;
            List<Episode> list6 = list;
            int n9 = n8;
            int n10 = n7;
            String string10 = object13;
            Map<Integer, List<AnimeLanguage>> map2 = object12;
            Set<Integer> set = object11;
            boolean bl13 = bl11;
            AnimeLanguage animeLanguage = object10;
            boolean bl14 = bl9;
            String string11 = object9;
            List<Episode> list7 = object8;
            String string12 = string6;
            boolean bl15 = bl7;
            object8 = string7;
            object9 = list7;
            String string13 = string11;
            bl9 = bl8;
            boolean bl16 = bl14;
            object10 = list4;
            AnimeLanguage animeLanguage2 = animeLanguage;
            bl11 = bl10;
            boolean bl17 = bl13;
            object11 = watchProgress2;
            object12 = set;
            object13 = map2;
            String string14 = string10;
            n7 = n6;
            n8 = n10;
            int n11 = n9;
            boolean bl112 = bl12;
            list = list2;
            object = list6;
            string3 = list5;
            string2 = string9;
            String string142 = string8;
            boolean bl122 = bl;
            Intrinsics.checkNotNullParameter(object, (String)"allEpisodes");
            Intrinsics.checkNotNullParameter(list, (String)"filteredEpisodes");
            Intrinsics.checkNotNullParameter((Object)string14, (String)"episodeSearchQuery");
            Intrinsics.checkNotNullParameter((Object)object13, (String)"episodeLanguages");
            Intrinsics.checkNotNullParameter((Object)object12, (String)"viewedEpisodeIds");
            Intrinsics.checkNotNullParameter((Object)object10, (String)"downloadRanges");
            Intrinsics.checkNotNullParameter((Object)string13, (String)"customDownloadRangeText");
            Intrinsics.checkNotNullParameter((Object)object9, (String)"customDownloadEpisodes");
            return new EpisodesUiState(bl122, string142, string2, (String)string3, object, list, bl112, n11, n8, n7, string14, (Map<Integer, ? extends List<? extends AnimeLanguage>>)object13, (Set<Integer>)object12, (WatchProgress)object11, bl17, bl11, animeLanguage2, (List<DownloadEpisodeRange>)object10, bl16 ? 1 : 0, bl9, string13, (List<Episode>)object9, (String)object8, bl15, string12);
        }

        public final String toString() {
            return "EpisodesUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", allEpisodes=" + this.allEpisodes + ", filteredEpisodes=" + this.filteredEpisodes + ", isSortAsc=" + this.isSortAsc + ", pageSize=" + this.pageSize + ", currentPage=" + this.currentPage + ", totalPages=" + this.totalPages + ", episodeSearchQuery=" + this.episodeSearchQuery + ", episodeLanguages=" + this.episodeLanguages + ", viewedEpisodeIds=" + this.viewedEpisodeIds + ", lastProgress=" + this.lastProgress + ", isPremium=" + this.isPremium + ", showBulkDownload=" + this.showBulkDownload + ", selectedDownloadLanguage=" + this.selectedDownloadLanguage + ", downloadRanges=" + this.downloadRanges + ", selectedDownloadRange=" + this.selectedDownloadRange + ", isCustomDownloadRange=" + this.isCustomDownloadRange + ", customDownloadRangeText=" + this.customDownloadRangeText + ", customDownloadEpisodes=" + this.customDownloadEpisodes + ", customDownloadRangeError=" + this.customDownloadRangeError + ", isQueueingDownloads=" + this.isQueueingDownloads + ", downloadMessage=" + this.downloadMessage + ")";
        }

        public final int hashCode() {
            int n = Boolean.hashCode(this.isLoading);
            n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
            n = n * 31 + (this.animeName == null ? 0 : this.animeName.hashCode());
            n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
            n = n * 31 + ((Object)this.allEpisodes).hashCode();
            n = n * 31 + ((Object)this.filteredEpisodes).hashCode();
            n = n * 31 + Boolean.hashCode(this.isSortAsc);
            n = n * 31 + Integer.hashCode(this.pageSize);
            n = n * 31 + Integer.hashCode(this.currentPage);
            n = n * 31 + Integer.hashCode(this.totalPages);
            n = n * 31 + this.episodeSearchQuery.hashCode();
            n = n * 31 + ((Object)this.episodeLanguages).hashCode();
            n = n * 31 + ((Object)this.viewedEpisodeIds).hashCode();
            n = n * 31 + (this.lastProgress == null ? 0 : this.lastProgress.hashCode());
            n = n * 31 + Boolean.hashCode(this.isPremium);
            n = n * 31 + Boolean.hashCode(this.showBulkDownload);
            n = n * 31 + (this.selectedDownloadLanguage == null ? 0 : this.selectedDownloadLanguage.hashCode());
            n = n * 31 + ((Object)this.downloadRanges).hashCode();
            n = n * 31 + Integer.hashCode(this.selectedDownloadRange);
            n = n * 31 + Boolean.hashCode(this.isCustomDownloadRange);
            n = n * 31 + this.customDownloadRangeText.hashCode();
            n = n * 31 + ((Object)this.customDownloadEpisodes).hashCode();
            n = n * 31 + (this.customDownloadRangeError == null ? 0 : this.customDownloadRangeError.hashCode());
            n = n * 31 + Boolean.hashCode(this.isQueueingDownloads);
            n = n * 31 + (this.downloadMessage == null ? 0 : this.downloadMessage.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            EpisodesUiState episodesUiState;
            if (this == other) {
                return true;
            }
            if (!(other instanceof EpisodesUiState)) {
                return false;
            }
            episodesUiState = episodesUiState;
            if (this.isLoading != episodesUiState.isLoading) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.error, (Object)episodesUiState.error)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animeName, (Object)episodesUiState.animeName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animePoster, (Object)episodesUiState.animePoster)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.allEpisodes, episodesUiState.allEpisodes)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.filteredEpisodes, episodesUiState.filteredEpisodes)) {
                return false;
            }
            if (this.isSortAsc != episodesUiState.isSortAsc) {
                return false;
            }
            if (this.pageSize != episodesUiState.pageSize) {
                return false;
            }
            if (this.currentPage != episodesUiState.currentPage) {
                return false;
            }
            if (this.totalPages != episodesUiState.totalPages) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.episodeSearchQuery, (Object)episodesUiState.episodeSearchQuery)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.episodeLanguages, episodesUiState.episodeLanguages)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.viewedEpisodeIds, episodesUiState.viewedEpisodeIds)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.lastProgress, (Object)episodesUiState.lastProgress)) {
                return false;
            }
            if (this.isPremium != episodesUiState.isPremium) {
                return false;
            }
            if (this.showBulkDownload != episodesUiState.showBulkDownload) {
                return false;
            }
            if (this.selectedDownloadLanguage != episodesUiState.selectedDownloadLanguage) {
                return false;
            }
            if (!Intrinsics.areEqual(this.downloadRanges, episodesUiState.downloadRanges)) {
                return false;
            }
            if (this.selectedDownloadRange != episodesUiState.selectedDownloadRange) {
                return false;
            }
            if (this.isCustomDownloadRange != episodesUiState.isCustomDownloadRange) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.customDownloadRangeText, (Object)episodesUiState.customDownloadRangeText)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.customDownloadEpisodes, episodesUiState.customDownloadEpisodes)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.customDownloadRangeError, (Object)episodesUiState.customDownloadRangeError)) {
                return false;
            }
            if (this.isQueueingDownloads != episodesUiState.isQueueingDownloads) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.downloadMessage, (Object)episodesUiState.downloadMessage);
        }

        public EpisodesUiState() {
            this(false, null, null, null, null, null, false, 0, 0, 0, null, null, null, null, false, false, null, null, 0, false, null, null, null, false, null, 0x1FFFFFF);
        }
    }
}

