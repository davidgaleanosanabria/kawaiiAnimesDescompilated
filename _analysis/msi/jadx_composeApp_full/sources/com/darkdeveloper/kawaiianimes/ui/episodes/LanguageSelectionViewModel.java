package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftStatus;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimeByIdUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.CanDownloadMoreUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.IsEpisodeDownloadedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.QueueDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetAvailableLanguagesByAnimeNumberUseCase;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001AB\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010,\u001a\u00020-H\u0014J\b\u0010.\u001a\u00020-H\u0002J\u000e\u0010/\u001a\u00020-2\u0006\u00100\u001a\u000201J\u0018\u00102\u001a\u0004\u0018\u0001032\u0006\u00100\u001a\u000201H\u0086@¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020-J\"\u00106\u001a\u00020-2\u0006\u00100\u001a\u0002012\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020-08J\b\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u00020-J\u0006\u0010<\u001a\u00020-J\u000e\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020'0)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010=\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\bC\u0012\b\bD\u0012\u0004\b\u0003\u0010\u0000¨\u0006B"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetAvailableLanguagesByAnimeNumberUseCase;", "canDownloadMore", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/CanDownloadMoreUseCase;", "isEpisodeDownloaded", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/IsEpisodeDownloadedUseCase;", "queueDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetAvailableLanguagesByAnimeNumberUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/CanDownloadMoreUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/IsEpisodeDownloadedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;)V", "log", "Lco/touchlab/kermit/Logger;", "animeId", "", "episodeNumber", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadEpisode", "onDownload", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getOfflinePathForLanguage", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissDownloadMessage", "selectLanguage", "onSelected", "Lkotlin/Function1;", "canSpendPointsNow", "", "spendPointForEpisode", "dismissSpendMessage", "desktopDetailsObserved", "observeDesktopDetails", "userLists", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "LanguageUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n102#2,2:406\n104#2:417\n102#2,2:418\n104#2:429\n31#3,9:408\n31#3,9:420\n230#4,5:430\n230#4,5:435\n230#4,5:440\n230#4,5:445\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel\n*L\n77#1:406,2\n77#1:417\n90#1:418,2\n90#1:429\n77#1:408,9\n90#1:420,9\n247#1:430,5\n251#1:435,5\n278#1:440,5\n324#1:445,5\n*E\n"})
public final class LanguageSelectionViewModel extends ViewModel {
    private final LanguageSelectionKey route;
    private final GetAnimeByIdUseCase getAnimeById;
    private final GetAvailableLanguagesByAnimeNumberUseCase getLanguages;
    private final CanDownloadMoreUseCase canDownloadMore;
    private final IsEpisodeDownloadedUseCase isEpisodeDownloaded;
    private final QueueDownloadUseCase queueDownload;
    private final SessionManager sessionManager;
    private final EpisodeRepository episodeRepository;
    private final DownloadRepository downloadRepository;
    private final AuthRepository authRepository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    private final AppSettingsRepository appSettingsRepository;
    private final ApplicationScope applicationScope;
    private final ChristmasGiftGate christmasGift;
    private final Logger log;
    private final int animeId;
    private final int episodeNumber;
    private final MutableStateFlow<LanguageUiState> _uiState;
    private final StateFlow<LanguageUiState> uiState;
    private boolean desktopDetailsObserved;

    @JvmField
    public static final int $stable = 8;

    private /* synthetic */ LanguageSelectionViewModel(LanguageSelectionKey languageSelectionKey, GetAnimeByIdUseCase getAnimeByIdUseCase, GetAvailableLanguagesByAnimeNumberUseCase getAvailableLanguagesByAnimeNumberUseCase, CanDownloadMoreUseCase canDownloadMoreUseCase, IsEpisodeDownloadedUseCase isEpisodeDownloadedUseCase, QueueDownloadUseCase queueDownloadUseCase, SessionManager sessionManager, EpisodeRepository episodeRepository, DownloadRepository downloadRepository, AuthRepository authRepository, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope, ChristmasGiftGate christmasGiftGate, int i) {
        this(languageSelectionKey, getAnimeByIdUseCase, getAvailableLanguagesByAnimeNumberUseCase, canDownloadMoreUseCase, isEpisodeDownloadedUseCase, queueDownloadUseCase, sessionManager, episodeRepository, downloadRepository, authRepository, premiumEntitlementAuthorizer, (i & 2048) != 0 ? null : appSettingsRepository, (i & 4096) != 0 ? null : applicationScope, (i & 8192) != 0 ? null : christmasGiftGate);
    }

    public final StateFlow<LanguageUiState> getUiState() {
        return this.uiState;
    }

    public LanguageSelectionViewModel(LanguageSelectionKey route, GetAnimeByIdUseCase getAnimeById, GetAvailableLanguagesByAnimeNumberUseCase getLanguages, CanDownloadMoreUseCase canDownloadMore, IsEpisodeDownloadedUseCase isEpisodeDownloaded, QueueDownloadUseCase queueDownload, SessionManager sessionManager, EpisodeRepository episodeRepository, DownloadRepository downloadRepository, AuthRepository authRepository, PremiumEntitlementAuthorizer premiumEntitlement, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope, ChristmasGiftGate christmasGift) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(getAnimeById, "getAnimeById");
        Intrinsics.checkNotNullParameter(getLanguages, "getLanguages");
        Intrinsics.checkNotNullParameter(canDownloadMore, "canDownloadMore");
        Intrinsics.checkNotNullParameter(isEpisodeDownloaded, "isEpisodeDownloaded");
        Intrinsics.checkNotNullParameter(queueDownload, "queueDownload");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(episodeRepository, "episodeRepository");
        Intrinsics.checkNotNullParameter(downloadRepository, "downloadRepository");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.route = route;
        this.getAnimeById = getAnimeById;
        this.getLanguages = getLanguages;
        this.canDownloadMore = canDownloadMore;
        this.isEpisodeDownloaded = isEpisodeDownloaded;
        this.queueDownload = queueDownload;
        this.sessionManager = sessionManager;
        this.episodeRepository = episodeRepository;
        this.downloadRepository = downloadRepository;
        this.authRepository = authRepository;
        this.premiumEntitlement = premiumEntitlement;
        this.appSettingsRepository = appSettingsRepository;
        this.applicationScope = applicationScope;
        this.christmasGift = christmasGift;
        this.log = Logger.Companion.withTag("LanguageSelectionVM");
        this.animeId = this.route.getAnimeId();
        this.episodeNumber = this.route.getEpisodeNumber();
        int i = this.animeId;
        int i2 = this.episodeNumber;
        boolean z = this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading;
        boolean zIsPremium = this.sessionManager.isPremium();
        ChristmasGiftGate christmasGiftGate = this.christmasGift;
        boolean z2 = christmasGiftGate != null && christmasGiftGate.isActive();
        this._uiState = StateFlowKt.MutableStateFlow(new LanguageUiState(i, null, null, 0L, 0L, null, false, null, null, null, i2, null, null, false, zIsPremium, z, z2, null, false, false, 0, false, null, 8272894));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ CREATED — route=" + this.route + " (animeId=" + this.animeId + ", ep=" + this.episodeNumber + ")";
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03892(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
        if (this.christmasGift != null) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {81}, nl = {84}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "status", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;"})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$2$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n230#2,5:406\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$2$1\n*L\n82#1:406,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ChristmasGiftStatus, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ LanguageSelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LanguageSelectionViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = value;
                return anonymousClass1;
            }

            private Object invoke(ChristmasGiftStatus p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                ChristmasGiftStatus status = (ChristmasGiftStatus) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, status.getActive() != null, null, false, false, 0, false, null, 8323071);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((ChristmasGiftStatus) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(LanguageSelectionViewModel.this.christmasGift.observe(), new AnonymousClass1(LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "❌ DESTROYED — route=" + this.route + " (animeId=" + this.animeId + ", ep=" + this.episodeNumber + ")";
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$1, reason: invalid class name */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {96}, nl = {105}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;"})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n230#2,5:406\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$1$1\n*L\n97#1:406,5\n*E\n"})
        static final class C00251 extends SuspendLambda implements Function2<Anime, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ LanguageSelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00251(LanguageSelectionViewModel $receiver, Continuation<? super C00251> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00251 = new C00251(this.this$0, continuation);
                c00251.L$0 = value;
                return c00251;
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
                    nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, anime != null ? anime.getName() : null, anime != null ? anime.getPoster() : null, anime != null ? anime.getBanner() : null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8387711);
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
                    if (FlowKt.collectLatest(LanguageSelectionViewModel.this.getAnimeById.invoke(LanguageSelectionViewModel.this.animeId), new C00251(LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    private final void loadEpisode() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03892(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {111}, nl = {122}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2", v = 2)
    static final class C03892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03892(Continuation<? super C03892> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new C03892(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "", "session", "premium"})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<SessionState, Boolean, Continuation<? super Pair<? extends SessionState, ? extends Boolean>>, Object> {
            private int label;
            private /* synthetic */ SessionState L$0$5f790d9c;
            private /* synthetic */ boolean Z$0;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            private static Object invoke(SessionState p1, boolean p2, Continuation<? super Pair<? extends SessionState, Boolean>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0$5f790d9c = p1;
                anonymousClass1.Z$0 = p2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                SessionState session = this.L$0$5f790d9c;
                boolean premium = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return TuplesKt.to(session, Boxing.boxBoolean(premium));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                boolean zBooleanValue = ((Boolean) p2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) p3);
                anonymousClass1.L$0$5f790d9c = (SessionState) p1;
                anonymousClass1.Z$0 = zBooleanValue;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(FlowKt.combine(LanguageSelectionViewModel.this.sessionManager.getSessionState(), LanguageSelectionViewModel.this.premiumEntitlement.isPremium(), new AnonymousClass1(null)), new C00262(LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", ""})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$2$2", v = 2)
        @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$2$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n230#2,5:406\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$2$2\n*L\n113#1:406,5\n*E\n"})
        static final class C00262 extends SuspendLambda implements Function2<Pair<? extends SessionState, ? extends Boolean>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ LanguageSelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00262(LanguageSelectionViewModel $receiver, Continuation<? super C00262> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00262 = new C00262(this.this$0, continuation);
                c00262.L$0 = value;
                return c00262;
            }

            private Object invoke(Pair<? extends SessionState, Boolean> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                SessionState state = (SessionState) pair.component1();
                boolean premium = ((Boolean) pair.component2()).booleanValue();
                SessionState.LoggedIn loggedIn = state instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) state : null;
                User user = loggedIn != null ? loggedIn.getUser() : null;
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    LanguageUiState it = (LanguageUiState) prevValue$iv;
                    nextValue$iv = LanguageUiState.copy$default$ab4e12(it, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, premium, (user != null ? user.isPremium() : 0) > 0, state instanceof SessionState.Loading, false, null, false, false, user != null ? user.getPointKawaii() : 0, false, null, 7282687);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((Pair) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$3, reason: invalid class name */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {126, 128}, nl = {127, 127}, i = {1, 1}, s = {"L$0", "L$1"}, n = {"episode", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$3", v = 2)
    @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n230#2,5:406\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$3\n*L\n130#1:406,5\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Episode L$0$5f790d9c;
        private Object L$1;
        private int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new AnonymousClass3(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0060  */
        /* JADX WARN: Code duplicated, block: B:13:0x0092  */
        /* JADX WARN: Code duplicated, block: B:17:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:21:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:22:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:26:0x00f3  */
        public final Object invokeSuspend(Object $result) {
            Episode episode;
            Object objIsPointUnlocked$7899b44e;
            Object episode2;
            boolean zBooleanValue;
            boolean pointUnlocked;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Episode episode3;
            boolean adRewarded;
            boolean z;
            Object nextValue$iv;
            Episode episode4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    episode2 = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode4 = (Episode) episode2;
                    episode = episode4;
                    if (episode4 != null) {
                        EpisodeRepository episodeRepository = LanguageSelectionViewModel.this.episodeRepository;
                        int id = episode4.getId();
                        this.L$0$5f790d9c = episode;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(episode4);
                        this.label = 2;
                        objIsPointUnlocked$7899b44e = episodeRepository.isPointUnlocked$7899b44e(id, this);
                        if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    pointUnlocked = zBooleanValue;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState = (LanguageUiState) prevValue$iv;
                        episode3 = episode;
                        if (episode3 != null) {
                            adRewarded = episode3.getAdRewarded();
                        } else {
                            adRewarded = false;
                        }
                        if (pointUnlocked) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, adRewarded, z, 0, false, null, 7602175);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    episode2 = $result;
                    episode4 = (Episode) episode2;
                    episode = episode4;
                    if (episode4 != null) {
                        EpisodeRepository episodeRepository2 = LanguageSelectionViewModel.this.episodeRepository;
                        int id2 = episode4.getId();
                        this.L$0$5f790d9c = episode;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(episode4);
                        this.label = 2;
                        objIsPointUnlocked$7899b44e = episodeRepository2.isPointUnlocked$7899b44e(id2, this);
                        if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    pointUnlocked = zBooleanValue;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState2 = (LanguageUiState) prevValue$iv;
                        episode3 = episode;
                        if (episode3 != null) {
                            adRewarded = episode3.getAdRewarded();
                        } else {
                            adRewarded = false;
                        }
                        if (pointUnlocked) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, adRewarded, z, 0, false, null, 7602175);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 2:
                    episode = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objIsPointUnlocked$7899b44e = $result;
                    zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    pointUnlocked = zBooleanValue;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState3 = (LanguageUiState) prevValue$iv;
                        episode3 = episode;
                        if (episode3 != null) {
                            adRewarded = episode3.getAdRewarded();
                        } else {
                            adRewarded = false;
                        }
                        if (pointUnlocked) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, adRewarded, z, 0, false, null, 7602175);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$4, reason: invalid class name */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {141, 145, 146}, nl = {142, 146, 147}, i = {1, 1, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"codes", "rawLanguages", "codes", "rawLanguages"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$loadEpisode$4", v = 2)
    @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n1801#2,10:406\n2199#2:416\n2200#2:418\n1811#2:419\n1#3:417\n133#4,2:420\n135#4:431\n31#5,9:422\n230#6,5:432\n230#6,5:437\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$loadEpisode$4\n*L\n142#1:406,10\n142#1:416\n142#1:418\n142#1:419\n142#1:417\n152#1:420,2\n152#1:431\n152#1:422,9\n155#1:432,5\n165#1:437,5\n*E\n"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new AnonymousClass4(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01ee A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:101:0x01f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:102:? A[LOOP:1: B:44:0x01a9->B:102:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x0086 A[Catch: CancellationException -> 0x030c, Exception -> 0x030f, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x00c3 A[Catch: CancellationException -> 0x01f9, Exception -> 0x01fc, CancellationException -> 0x030c, Exception -> 0x030f, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:29:0x0109  */
        /* JADX WARN: Code duplicated, block: B:32:0x0118 A[Catch: CancellationException -> 0x01f9, Exception -> 0x01fc, CancellationException -> 0x030c, Exception -> 0x030f, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x0148  */
        /* JADX WARN: Code duplicated, block: B:41:0x0175 A[Catch: CancellationException -> 0x01f9, Exception -> 0x01fc, CancellationException -> 0x030c, Exception -> 0x030f, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x017d A[PHI: r0 r31
  0x017d: PHI (r0v90 java.lang.String) = (r0v118 java.lang.String), (r0v119 java.lang.String) binds: [B:40:0x0172, B:31:0x0115] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r31v5 'rawLanguages' java.util.List) = (r31v7 'rawLanguages' java.util.List), (r31v8 'rawLanguages' java.util.List) binds: [B:40:0x0172, B:31:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:46:0x01b3 A[Catch: CancellationException -> 0x01f9, Exception -> 0x01fc, CancellationException -> 0x030c, Exception -> 0x030f, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x01cc A[Catch: CancellationException -> 0x01f9, Exception -> 0x01fc, CancellationException -> 0x030c, Exception -> 0x030f, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01e6 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:66:0x025c A[Catch: CancellationException -> 0x030c, Exception -> 0x030f, TryCatch #4 {CancellationException -> 0x030c, Exception -> 0x030f, blocks: (B:5:0x002c, B:11:0x005b, B:12:0x007c, B:14:0x0086, B:16:0x00a1, B:18:0x00b2, B:19:0x00b8, B:21:0x00c3, B:28:0x0103, B:30:0x010b, B:32:0x0118, B:39:0x0169, B:41:0x0175, B:43:0x017e, B:44:0x01a9, B:46:0x01b3, B:48:0x01cc, B:63:0x0231, B:64:0x023d, B:66:0x025c, B:69:0x026d, B:70:0x0297, B:72:0x02a1, B:77:0x02be, B:78:0x02cb, B:79:0x02d9, B:60:0x01fb, B:62:0x01fd, B:10:0x0056, B:27:0x00fe, B:38:0x0164), top: B:92:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x0268  */
        /* JADX WARN: Code duplicated, block: B:95:0x00ae A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x00a1 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v101, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) {
            AnimeLanguage animeLanguage;
            Object prevValue$iv;
            Object nextValue$iv;
            AnimeLanguage preferred;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv2;
            List list;
            List listPlus;
            Object nextValue$iv2;
            String str;
            List rawLanguages;
            Object objFirst;
            Iterable codes;
            Object preferredLanguageForAnime;
            Object objInvoke;
            String str2;
            String preferredLanguage;
            List list2;
            Iterator it;
            AnimeLanguage animeLanguage2;
            AnimeLanguage animeLanguage3;
            AnimeLanguage animeLanguage4;
            AppSettings appSettings;
            AppSettingsRepository appSettingsRepository;
            Collection destination$iv$iv;
            AppSettingsRepository appSettingsRepository2;
            AnimeLanguage animeLanguageFromCode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? HasNext = this.label;
            try {
                try {
                    switch (HasNext) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            objInvoke = LanguageSelectionViewModel.this.getLanguages.invoke(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Iterable iterable = (List) objInvoke;
                            codes = iterable;
                            Iterable<String> $this$mapNotNullTo$iv$iv = iterable;
                            destination$iv$iv = new ArrayList();
                            for (String code : $this$mapNotNullTo$iv$iv) {
                                AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(code);
                                if (animeLanguageFromCode != null) {
                                    destination$iv$iv.add(animeLanguageFromCode);
                                }
                            }
                            rawLanguages = (List) destination$iv$iv;
                            appSettingsRepository2 = LanguageSelectionViewModel.this.appSettingsRepository;
                            if (appSettingsRepository2 != null) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(codes);
                                this.L$1 = rawLanguages;
                                this.label = 2;
                                preferredLanguageForAnime = appSettingsRepository2.getPreferredLanguageForAnime(LanguageSelectionViewModel.this.animeId, (Continuation) this);
                                if (preferredLanguageForAnime == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str2 = (String) preferredLanguageForAnime;
                            } else {
                                str2 = null;
                            }
                            appSettingsRepository = LanguageSelectionViewModel.this.appSettingsRepository;
                            if (appSettingsRepository != null) {
                                str = str2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(codes);
                                this.L$1 = rawLanguages;
                                this.L$2 = str;
                                this.label = 3;
                                objFirst = FlowKt.first(appSettingsRepository.observeSettings(), (Continuation) this);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Object obj = objFirst;
                                str2 = str;
                                appSettings = (AppSettings) obj;
                                if (appSettings != null) {
                                    preferredLanguage = appSettings.getPreferredLanguage();
                                } else {
                                    preferredLanguage = null;
                                }
                            } else {
                                preferredLanguage = null;
                            }
                            list2 = rawLanguages;
                            Intrinsics.checkNotNullParameter(list2, "availableLanguages");
                            it = CollectionsKt.listOfNotNull(new String[]{str2, preferredLanguage}).iterator();
                            while (true) {
                                HasNext = it.hasNext();
                                if (HasNext != 0) {
                                    String str3 = (String) it.next();
                                    AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                                    AnimeLanguage animeLanguageFromCode2 = AnimeLanguage.Companion.fromCode(str3);
                                    animeLanguage3 = (animeLanguageFromCode2 == null || !list2.contains(animeLanguageFromCode2)) ? null : animeLanguageFromCode2;
                                    animeLanguage4 = animeLanguage3;
                                    if (animeLanguage3 != null) {
                                        animeLanguage2 = animeLanguage4;
                                    }
                                } else {
                                    animeLanguage2 = null;
                                }
                            }
                            animeLanguage = animeLanguage2;
                            preferred = animeLanguage;
                            $this$update$iv = LanguageSelectionViewModel.this._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv.getValue();
                                LanguageUiState it2 = (LanguageUiState) prevValue$iv2;
                                list = rawLanguages;
                                Intrinsics.checkNotNullParameter(list, "languages");
                                if (preferred == null && list.contains(preferred)) {
                                    List listListOf = CollectionsKt.listOf(preferred);
                                    List list3 = list;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list3) {
                                        if (!(((AnimeLanguage) obj2) == preferred)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    listPlus = CollectionsKt.plus(listListOf, arrayList);
                                } else {
                                    listPlus = list;
                                }
                                nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, listPlus, preferred, false, false, false, false, null, false, false, 0, false, null, 8382399);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                            return Unit.INSTANCE;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            objInvoke = $result;
                            Iterable iterable2 = (List) objInvoke;
                            codes = iterable2;
                            Iterable<String> $this$mapNotNullTo$iv$iv2 = iterable2;
                            destination$iv$iv = new ArrayList();
                            while (r0.hasNext()) {
                                AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(code);
                                if (animeLanguageFromCode != null) {
                                    destination$iv$iv.add(animeLanguageFromCode);
                                }
                            }
                            rawLanguages = (List) destination$iv$iv;
                            appSettingsRepository2 = LanguageSelectionViewModel.this.appSettingsRepository;
                            if (appSettingsRepository2 != null) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(codes);
                                this.L$1 = rawLanguages;
                                this.label = 2;
                                preferredLanguageForAnime = appSettingsRepository2.getPreferredLanguageForAnime(LanguageSelectionViewModel.this.animeId, (Continuation) this);
                                if (preferredLanguageForAnime == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str2 = (String) preferredLanguageForAnime;
                            } else {
                                str2 = null;
                            }
                            appSettingsRepository = LanguageSelectionViewModel.this.appSettingsRepository;
                            if (appSettingsRepository != null) {
                                str = str2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(codes);
                                this.L$1 = rawLanguages;
                                this.L$2 = str;
                                this.label = 3;
                                objFirst = FlowKt.first(appSettingsRepository.observeSettings(), (Continuation) this);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Object obj3 = objFirst;
                                str2 = str;
                                appSettings = (AppSettings) obj3;
                                if (appSettings != null) {
                                    preferredLanguage = appSettings.getPreferredLanguage();
                                } else {
                                    preferredLanguage = null;
                                }
                            } else {
                                preferredLanguage = null;
                            }
                            list2 = rawLanguages;
                            Intrinsics.checkNotNullParameter(list2, "availableLanguages");
                            it = CollectionsKt.listOfNotNull(new String[]{str2, preferredLanguage}).iterator();
                            while (true) {
                                HasNext = it.hasNext();
                                if (HasNext != 0) {
                                    String str4 = (String) it.next();
                                    AnimeLanguage.Companion companion4 = AnimeLanguage.INSTANCE;
                                    AnimeLanguage animeLanguageFromCode3 = AnimeLanguage.Companion.fromCode(str4);
                                    if (animeLanguageFromCode3 == null) {
                                        animeLanguage3 = null;
                                    }
                                    animeLanguage4 = animeLanguage3;
                                    if (animeLanguage3 != null) {
                                        animeLanguage2 = animeLanguage4;
                                    }
                                } else {
                                    animeLanguage2 = null;
                                }
                            }
                            animeLanguage = animeLanguage2;
                            preferred = animeLanguage;
                            $this$update$iv = LanguageSelectionViewModel.this._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv.getValue();
                                LanguageUiState it3 = (LanguageUiState) prevValue$iv2;
                                list = rawLanguages;
                                Intrinsics.checkNotNullParameter(list, "languages");
                                if (preferred == null) {
                                    listPlus = list;
                                } else {
                                    listPlus = list;
                                }
                                nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, listPlus, preferred, false, false, false, false, null, false, false, 0, false, null, 8382399);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                            return Unit.INSTANCE;
                        case 2:
                            rawLanguages = (List) this.L$1;
                            codes = (List) this.L$0;
                            ResultKt.throwOnFailure($result);
                            preferredLanguageForAnime = $result;
                            str2 = (String) preferredLanguageForAnime;
                            appSettingsRepository = LanguageSelectionViewModel.this.appSettingsRepository;
                            if (appSettingsRepository != null) {
                                str = str2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(codes);
                                this.L$1 = rawLanguages;
                                this.L$2 = str;
                                this.label = 3;
                                objFirst = FlowKt.first(appSettingsRepository.observeSettings(), (Continuation) this);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Object obj4 = objFirst;
                                str2 = str;
                                appSettings = (AppSettings) obj4;
                                if (appSettings != null) {
                                    preferredLanguage = appSettings.getPreferredLanguage();
                                } else {
                                    preferredLanguage = null;
                                }
                            } else {
                                preferredLanguage = null;
                            }
                            list2 = rawLanguages;
                            Intrinsics.checkNotNullParameter(list2, "availableLanguages");
                            it = CollectionsKt.listOfNotNull(new String[]{str2, preferredLanguage}).iterator();
                            while (true) {
                                HasNext = it.hasNext();
                                if (HasNext != 0) {
                                    String str5 = (String) it.next();
                                    AnimeLanguage.Companion companion5 = AnimeLanguage.INSTANCE;
                                    AnimeLanguage animeLanguageFromCode4 = AnimeLanguage.Companion.fromCode(str5);
                                    if (animeLanguageFromCode4 == null) {
                                        animeLanguage3 = null;
                                    }
                                    animeLanguage4 = animeLanguage3;
                                    if (animeLanguage3 != null) {
                                        animeLanguage2 = animeLanguage4;
                                    }
                                } else {
                                    animeLanguage2 = null;
                                }
                            }
                            animeLanguage = animeLanguage2;
                            preferred = animeLanguage;
                            $this$update$iv = LanguageSelectionViewModel.this._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv.getValue();
                                LanguageUiState it4 = (LanguageUiState) prevValue$iv2;
                                list = rawLanguages;
                                Intrinsics.checkNotNullParameter(list, "languages");
                                if (preferred == null) {
                                    listPlus = list;
                                } else {
                                    listPlus = list;
                                }
                                nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it4, 0, null, null, 0L, 0L, null, false, null, null, null, 0, listPlus, preferred, false, false, false, false, null, false, false, 0, false, null, 8382399);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                            return Unit.INSTANCE;
                        case 3:
                            str = (String) this.L$2;
                            rawLanguages = (List) this.L$1;
                            ResultKt.throwOnFailure($result);
                            objFirst = $result;
                            Object obj5 = objFirst;
                            str2 = str;
                            appSettings = (AppSettings) obj5;
                            if (appSettings != null) {
                                preferredLanguage = appSettings.getPreferredLanguage();
                            } else {
                                preferredLanguage = null;
                            }
                            list2 = rawLanguages;
                            Intrinsics.checkNotNullParameter(list2, "availableLanguages");
                            it = CollectionsKt.listOfNotNull(new String[]{str2, preferredLanguage}).iterator();
                            while (true) {
                                HasNext = it.hasNext();
                                if (HasNext != 0) {
                                    String str6 = (String) it.next();
                                    AnimeLanguage.Companion companion6 = AnimeLanguage.INSTANCE;
                                    AnimeLanguage animeLanguageFromCode5 = AnimeLanguage.Companion.fromCode(str6);
                                    if (animeLanguageFromCode5 == null) {
                                        animeLanguage3 = null;
                                    }
                                    animeLanguage4 = animeLanguage3;
                                    if (animeLanguage3 != null) {
                                        animeLanguage2 = animeLanguage4;
                                    }
                                } else {
                                    animeLanguage2 = null;
                                }
                            }
                            animeLanguage = animeLanguage2;
                            preferred = animeLanguage;
                            $this$update$iv = LanguageSelectionViewModel.this._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv.getValue();
                                LanguageUiState it5 = (LanguageUiState) prevValue$iv2;
                                list = rawLanguages;
                                Intrinsics.checkNotNullParameter(list, "languages");
                                if (preferred == null) {
                                    listPlus = list;
                                } else {
                                    listPlus = list;
                                }
                                nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it5, 0, null, null, 0L, 0L, null, false, null, null, null, 0, listPlus, preferred, false, false, false, false, null, false, false, 0, false, null, 8382399);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    throw HasNext;
                } catch (Exception unused) {
                    MutableStateFlow $this$update$iv2 = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv2.getValue();
                        nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, CollectionsKt.emptyList(), null, false, false, false, false, null, false, false, 0, false, null, 8386495);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
                }
            } catch (CancellationException e2) {
                throw HasNext;
            } catch (Exception e3) {
                BaseLogger baseLogger = LanguageSelectionViewModel.this.log;
                Exception exc = e3;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                animeLanguage = null;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$onDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$onDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {195, 200, 206, 210}, nl = {196, 201, 207, 219}, i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 3}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "I$1"}, n = {"state", "langInt", "state", "langInt", "state", "langInt", "state", "episode", "langInt", "episodeId"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$onDownload$1", v = 2)
    @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$onDownload$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n230#2,5:406\n230#2,5:411\n230#2,5:416\n230#2,5:421\n230#2,5:426\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$onDownload$1\n*L\n189#1:406,5\n196#1:411,5\n201#1:416,5\n221#1:421,5\n226#1:426,5\n*E\n"})
    static final class C03921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int I$0;
        private int I$1;
        private int label;
        private /* synthetic */ AnimeLanguage $language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03921(AnimeLanguage $language, Continuation<? super C03921> continuation) {
            super(2, continuation);
            this.$language = $language;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new C03921(this.$language, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0112  */
        /* JADX WARN: Code duplicated, block: B:32:0x0157  */
        /* JADX WARN: Code duplicated, block: B:34:0x017a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0198  */
        /* JADX WARN: Code duplicated, block: B:44:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:46:0x0210  */
        /* JADX WARN: Code duplicated, block: B:51:0x022e  */
        /* JADX WARN: Code duplicated, block: B:52:0x0234  */
        /* JADX WARN: Code duplicated, block: B:55:0x024f  */
        /* JADX WARN: Code duplicated, block: B:58:0x028c  */
        /* JADX WARN: Code duplicated, block: B:63:0x02d1  */
        /* JADX WARN: Code duplicated, block: B:67:0x0325  */
        public final Object invokeSuspend(Object $result) {
            Object objM674invokebMdYcbs;
            int langInt;
            LanguageUiState state;
            Object episode;
            Object objInvoke;
            Object objInvoke2;
            Object obj;
            LanguageSelectionViewModel languageSelectionViewModel;
            AnimeLanguage animeLanguage;
            LanguageSelectionViewModel languageSelectionViewModel2;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Episode episode2;
            int id;
            String animeName;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            MutableStateFlow $this$update$iv4;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object prevValue$iv5;
            Object nextValue$iv5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    state = (LanguageUiState) LanguageSelectionViewModel.this._uiState.getValue();
                    if (!LanguageSelectionViewModel.this.premiumEntitlement.hasValidEntitlement()) {
                        String message = LanguageSelectionViewModel.this.sessionManager.isPremium() ? "No se pudo verificar Premium en este dispositivo. Actualiza Inicio e inténtalo de nuevo." : "Solo usuarios Premium pueden descargar";
                        MutableStateFlow $this$update$iv5 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv5 = $this$update$iv5.getValue();
                            nextValue$iv5 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv5, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, message, false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv5.compareAndSet(prevValue$iv5, nextValue$iv5));
                        return Unit.INSTANCE;
                    }
                    Integer intOrNull = StringsKt.toIntOrNull(this.$language.getCode());
                    if (intOrNull == null) {
                        return Unit.INSTANCE;
                    }
                    langInt = intOrNull.intValue();
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 1;
                    objInvoke2 = LanguageSelectionViewModel.this.isEpisodeDownloaded.invoke(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, langInt, (Continuation) this);
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objInvoke2).booleanValue()) {
                        $this$update$iv4 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv4 = $this$update$iv4.getValue();
                            nextValue$iv4 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv4, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Este episodio ya está descargado", false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 2;
                    objInvoke = LanguageSelectionViewModel.this.canDownloadMore.invoke((Continuation) this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objInvoke).booleanValue()) {
                        $this$update$iv3 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Límite de descargas alcanzado", false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 3;
                    episode = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode2 = (Episode) episode;
                    if (episode2 != null) {
                        id = episode2.getId();
                    } else {
                        id = 0;
                    }
                    int episodeId = id;
                    QueueDownloadUseCase queueDownloadUseCase = LanguageSelectionViewModel.this.queueDownload;
                    int i = LanguageSelectionViewModel.this.animeId;
                    animeName = state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(episode2);
                    this.I$0 = langInt;
                    this.I$1 = episodeId;
                    this.label = 4;
                    objM674invokebMdYcbs = queueDownloadUseCase.m674invokebMdYcbs(i, animeName, state.getAnimePoster(), LanguageSelectionViewModel.this.episodeNumber, episodeId, langInt, (Continuation) this);
                    if (objM674invokebMdYcbs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM674invokebMdYcbs;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    animeLanguage = this.$language;
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error == null) {
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + languageSelectionViewModel.episodeNumber + " " + animeLanguage.getShortName(), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    } else {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 1:
                    langInt = this.I$0;
                    state = (LanguageUiState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke2 = $result;
                    if (((Boolean) objInvoke2).booleanValue()) {
                        $this$update$iv4 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv4 = $this$update$iv4.getValue();
                            nextValue$iv4 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv4, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Este episodio ya está descargado", false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 2;
                    objInvoke = LanguageSelectionViewModel.this.canDownloadMore.invoke((Continuation) this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objInvoke).booleanValue()) {
                        $this$update$iv3 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Límite de descargas alcanzado", false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 3;
                    episode = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode2 = (Episode) episode;
                    if (episode2 != null) {
                        id = episode2.getId();
                    } else {
                        id = 0;
                    }
                    int episodeId2 = id;
                    QueueDownloadUseCase queueDownloadUseCase2 = LanguageSelectionViewModel.this.queueDownload;
                    int i2 = LanguageSelectionViewModel.this.animeId;
                    animeName = state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(episode2);
                    this.I$0 = langInt;
                    this.I$1 = episodeId2;
                    this.label = 4;
                    objM674invokebMdYcbs = queueDownloadUseCase2.m674invokebMdYcbs(i2, animeName, state.getAnimePoster(), LanguageSelectionViewModel.this.episodeNumber, episodeId2, langInt, (Continuation) this);
                    if (objM674invokebMdYcbs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM674invokebMdYcbs;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    animeLanguage = this.$language;
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error == null) {
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + languageSelectionViewModel.episodeNumber + " " + animeLanguage.getShortName(), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    } else {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 2:
                    langInt = this.I$0;
                    state = (LanguageUiState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    if (!((Boolean) objInvoke).booleanValue()) {
                        $this$update$iv3 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Límite de descargas alcanzado", false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = state;
                    this.I$0 = langInt;
                    this.label = 3;
                    episode = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode2 = (Episode) episode;
                    if (episode2 != null) {
                        id = episode2.getId();
                    } else {
                        id = 0;
                    }
                    int episodeId3 = id;
                    QueueDownloadUseCase queueDownloadUseCase3 = LanguageSelectionViewModel.this.queueDownload;
                    int i3 = LanguageSelectionViewModel.this.animeId;
                    animeName = state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(episode2);
                    this.I$0 = langInt;
                    this.I$1 = episodeId3;
                    this.label = 4;
                    objM674invokebMdYcbs = queueDownloadUseCase3.m674invokebMdYcbs(i3, animeName, state.getAnimePoster(), LanguageSelectionViewModel.this.episodeNumber, episodeId3, langInt, (Continuation) this);
                    if (objM674invokebMdYcbs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM674invokebMdYcbs;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    animeLanguage = this.$language;
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error == null) {
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + languageSelectionViewModel.episodeNumber + " " + animeLanguage.getShortName(), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    } else {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 3:
                    langInt = this.I$0;
                    state = (LanguageUiState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    episode = $result;
                    episode2 = (Episode) episode;
                    if (episode2 != null) {
                        id = episode2.getId();
                    } else {
                        id = 0;
                    }
                    int episodeId4 = id;
                    QueueDownloadUseCase queueDownloadUseCase4 = LanguageSelectionViewModel.this.queueDownload;
                    int i4 = LanguageSelectionViewModel.this.animeId;
                    animeName = state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(episode2);
                    this.I$0 = langInt;
                    this.I$1 = episodeId4;
                    this.label = 4;
                    objM674invokebMdYcbs = queueDownloadUseCase4.m674invokebMdYcbs(i4, animeName, state.getAnimePoster(), LanguageSelectionViewModel.this.episodeNumber, episodeId4, langInt, (Continuation) this);
                    if (objM674invokebMdYcbs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM674invokebMdYcbs;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    animeLanguage = this.$language;
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error == null) {
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + languageSelectionViewModel.episodeNumber + " " + animeLanguage.getShortName(), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    } else {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 4:
                    int i5 = this.I$1;
                    int i6 = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objM674invokebMdYcbs = ((Result) $result).unbox-impl();
                    obj = objM674invokebMdYcbs;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    animeLanguage = this.$language;
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error == null) {
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + languageSelectionViewModel.episodeNumber + " " + animeLanguage.getShortName(), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    } else {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 8257535);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onDownload(AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03921(language, null), 3, (Object) null);
    }

    public final Object getOfflinePathForLanguage(AnimeLanguage language, Continuation<? super String> continuation) {
        Integer intOrNull = StringsKt.toIntOrNull(language.getCode());
        if (intOrNull == null) {
            return null;
        }
        int langInt = intOrNull.intValue();
        return this.downloadRepository.getCompletedDownloadPath(this.animeId, this.episodeNumber, langInt, continuation);
    }

    public final void dismissDownloadMessage() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<LanguageUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8257535);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void selectLanguage(AnimeLanguage language, Function1<? super AnimeLanguage, Unit> onSelected) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        MutableStateFlow<LanguageUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, language, false, false, false, false, null, false, false, 0, false, null, 8384511);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        AppSettingsRepository repo = this.appSettingsRepository;
        if (repo != null) {
            ApplicationScope applicationScope = this.applicationScope;
            BuildersKt.launch$default(applicationScope != null ? applicationScope : ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new LanguageSelectionViewModel$selectLanguage$2$1(repo, this, language, null), 3, (Object) null);
        }
        onSelected.invoke(language);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canSpendPointsNow() {
        if ((this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading) || this.sessionManager.isPremium() || this.premiumEntitlement.hasValidEntitlement()) {
            return false;
        }
        ChristmasGiftGate christmasGiftGate = this.christmasGift;
        boolean z = christmasGiftGate != null && christmasGiftGate.isActive();
        return !z;
    }

    public final void spendPointForEpisode() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((LanguageUiState) this._uiState.getValue()).isSpendingPoint() || !canSpendPointsNow()) {
            return;
        }
        MutableStateFlow<LanguageUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, true, null, 6291455);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03932(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$spendPointForEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$spendPointForEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {282, 297, 300}, nl = {283, 298, 301}, i = {0, 1, 1, 2, 2, 2}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$4"}, n = {"session", "session", "episode", "session", "episode", "user"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$spendPointForEpisode$2", v = 2)
    @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$spendPointForEpisode$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,405:1\n230#2,5:406\n230#2,5:411\n230#2,5:416\n230#2,5:433\n102#3,2:421\n104#3:432\n164#3,2:438\n166#3:449\n31#4,9:423\n31#4,9:440\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$spendPointForEpisode$2\n*L\n284#1:406,5\n288#1:411,5\n301#1:416,5\n312#1:433,5\n309#1:421,2\n309#1:432\n318#1:438,2\n318#1:449\n309#1:423,9\n318#1:440,9\n*E\n"})
    static final class C03932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private LanguageSelectionViewModel L$3$5f790d9c;
        private User L$4$5f790d9c;
        private int label;

        C03932(Continuation<? super C03932> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new C03932(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0188  */
        /* JADX WARN: Code duplicated, block: B:34:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:42:0x0272  */
        /* JADX WARN: Code duplicated, block: B:45:0x028c  */
        public final Object invokeSuspend(Object $result) {
            User user;
            LanguageSelectionViewModel languageSelectionViewModel;
            Object obj;
            Episode episode;
            SessionState session;
            Object objMo244spendPointIoAF18A;
            Object episode2;
            LanguageSelectionViewModel languageSelectionViewModel2;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            BaseLogger this_$iv$iv;
            EpisodeRepository episodeRepository;
            int id;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    session = (SessionState) LanguageSelectionViewModel.this.sessionManager.getSessionState().getValue();
                    this.L$0 = session;
                    this.label = 1;
                    episode2 = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode = (Episode) episode2;
                    if (Intrinsics.areEqual(LanguageSelectionViewModel.this.sessionManager.getSessionState().getValue(), session) || !LanguageSelectionViewModel.this.canSpendPointsNow()) {
                        $this$update$iv3 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 6291455);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                        return Unit.INSTANCE;
                    }
                    if (episode == null) {
                        MutableStateFlow $this$update$iv4 = LanguageSelectionViewModel.this._uiState;
                        do {
                            prevValue$iv4 = $this$update$iv4.getValue();
                            nextValue$iv4 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv4, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, "No se encontró el episodio", 2097151);
                        } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    this.L$1 = episode;
                    this.label = 2;
                    objMo244spendPointIoAF18A = LanguageSelectionViewModel.this.authRepository.mo244spendPointIoAF18A((Continuation) this);
                    if (objMo244spendPointIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objMo244spendPointIoAF18A;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        languageSelectionViewModel.sessionManager.updateCurrentUser(user);
                        episodeRepository = languageSelectionViewModel.episodeRepository;
                        id = episode.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$2 = obj;
                        this.L$3$5f790d9c = languageSelectionViewModel;
                        this.L$4$5f790d9c = user;
                        this.label = 3;
                        if (episodeRepository.markPointUnlocked(id, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            LanguageUiState it = (LanguageUiState) prevValue$iv2;
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, true, user.getPointKawaii(), false, "¡Capítulo desbloqueado!", 524287);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                        BaseLogger baseLogger = languageSelectionViewModel.log;
                        baseLogger.getTag();
                        this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str = "✅ Punto gastado — episodio desbloqueado localmente, restante: " + user.getPointKawaii();
                        }
                    }
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"), 2097151);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        BaseLogger baseLogger2 = languageSelectionViewModel2.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                    }
                    return Unit.INSTANCE;
                case 1:
                    session = (SessionState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    episode2 = $result;
                    episode = (Episode) episode2;
                    if (Intrinsics.areEqual(LanguageSelectionViewModel.this.sessionManager.getSessionState().getValue(), session)) {
                        break;
                    }
                    $this$update$iv3 = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 6291455);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    return Unit.INSTANCE;
                case 2:
                    episode = (Episode) this.L$1;
                    session = (SessionState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objMo244spendPointIoAF18A = ((Result) $result).unbox-impl();
                    obj = objMo244spendPointIoAF18A;
                    languageSelectionViewModel = LanguageSelectionViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        languageSelectionViewModel.sessionManager.updateCurrentUser(user);
                        episodeRepository = languageSelectionViewModel.episodeRepository;
                        id = episode.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$2 = obj;
                        this.L$3$5f790d9c = languageSelectionViewModel;
                        this.L$4$5f790d9c = user;
                        this.label = 3;
                        if (episodeRepository.markPointUnlocked(id, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv2 = languageSelectionViewModel._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            LanguageUiState it2 = (LanguageUiState) prevValue$iv2;
                            nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it2, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, true, user.getPointKawaii(), false, "¡Capítulo desbloqueado!", 524287);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                        BaseLogger baseLogger3 = languageSelectionViewModel.log;
                        baseLogger3.getTag();
                        this_$iv$iv = baseLogger3;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str2 = "✅ Punto gastado — episodio desbloqueado localmente, restante: " + user.getPointKawaii();
                        }
                    }
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"), 2097151);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        BaseLogger baseLogger4 = languageSelectionViewModel2.log;
                        baseLogger4.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger4;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                    }
                    return Unit.INSTANCE;
                case 3:
                    user = this.L$4$5f790d9c;
                    languageSelectionViewModel = this.L$3$5f790d9c;
                    obj = this.L$2;
                    ResultKt.throwOnFailure($result);
                    $this$update$iv2 = languageSelectionViewModel._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        LanguageUiState it3 = (LanguageUiState) prevValue$iv2;
                        nextValue$iv2 = LanguageUiState.copy$default$ab4e12(it3, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, true, user.getPointKawaii(), false, "¡Capítulo desbloqueado!", 524287);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    BaseLogger baseLogger5 = languageSelectionViewModel.log;
                    baseLogger5.getTag();
                    this_$iv$iv = baseLogger5;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str3 = "✅ Punto gastado — episodio desbloqueado localmente, restante: " + user.getPointKawaii();
                    }
                    languageSelectionViewModel2 = LanguageSelectionViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        $this$update$iv = languageSelectionViewModel2._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"), 2097151);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        BaseLogger baseLogger6 = languageSelectionViewModel2.log;
                        baseLogger6.getTag();
                        BaseLogger this_$iv$iv4 = baseLogger6;
                        this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void dismissSpendMessage() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<LanguageUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 4194303);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void observeDesktopDetails(UserListsRepository userLists) {
        Intrinsics.checkNotNullParameter(userLists, "userLists");
        if (this.desktopDetailsObserved) {
            return;
        }
        this.desktopDetailsObserved = true;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03901(userLists, null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03912(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {334, 335, 337, 338, 340}, nl = {335, 336, 338, 411, 345}, i = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, n = {"previous", "previous", "next", "previous", "next", "episode", "previous", "next", "episode", "saved"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$1", v = 2)
    @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n230#2,5:406\n230#2,5:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1\n*L\n336#1:406,5\n339#1:412,5\n*E\n"})
    static final class C03901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private int label;
        private /* synthetic */ UserListsRepository $userLists;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03901(UserListsRepository $userLists, Continuation<? super C03901> continuation) {
            super(2, continuation);
            this.$userLists = $userLists;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new C03901(this.$userLists, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x006c  */
        /* JADX WARN: Code duplicated, block: B:12:0x0075  */
        /* JADX WARN: Code duplicated, block: B:15:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:20:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:21:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:27:0x0146  */
        /* JADX WARN: Code duplicated, block: B:32:0x0166  */
        /* JADX WARN: Code duplicated, block: B:34:0x016a  */
        /* JADX WARN: Code duplicated, block: B:36:0x019f  */
        /* JADX WARN: Code duplicated, block: B:41:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:45:0x01da A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:49:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:50:0x0204  */
        /* JADX WARN: Code duplicated, block: B:53:0x020b  */
        /* JADX WARN: Code duplicated, block: B:54:0x0211  */
        /* JADX WARN: Code duplicated, block: B:59:0x028d  */
        public final Object invokeSuspend(Object $result) {
            Episode episode;
            Integer next;
            Integer previous;
            Object progressForEpisode;
            Object episode2;
            Object nextEpisode;
            Object previousEpisode;
            WatchProgress watchProgress;
            WatchProgress saved;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            long positionMs;
            long durationMs;
            Object nextValue$iv;
            Episode episode3;
            Episode episode4;
            Integer numBoxInt;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Episode episode5;
            Integer numBoxInt2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    previousEpisode = LanguageSelectionViewModel.this.episodeRepository.getPreviousEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (previousEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode5 = (Episode) previousEpisode;
                    if (episode5 != null) {
                        numBoxInt2 = Boxing.boxInt(episode5.getNumber());
                    } else {
                        numBoxInt2 = null;
                    }
                    previous = numBoxInt2;
                    this.L$0 = previous;
                    this.label = 2;
                    nextEpisode = LanguageSelectionViewModel.this.episodeRepository.getNextEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (nextEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode4 = (Episode) nextEpisode;
                    if (episode4 != null) {
                        numBoxInt = Boxing.boxInt(episode4.getNumber());
                    } else {
                        numBoxInt = null;
                    }
                    next = numBoxInt;
                    $this$update$iv2 = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, previous, next, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388601);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.label = 3;
                    episode2 = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode3 = (Episode) episode2;
                    if (episode3 == null) {
                        return Unit.INSTANCE;
                    }
                    episode = episode3;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = episode;
                    this.label = 4;
                    progressForEpisode = this.$userLists.getProgressForEpisode(episode.getId(), (Continuation) this);
                    if (progressForEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WatchProgress watchProgress2 = (WatchProgress) progressForEpisode;
                    watchProgress = (watchProgress2 != null || watchProgress2.getCompleted()) ? null : watchProgress2;
                    saved = watchProgress;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState = (LanguageUiState) prevValue$iv;
                        if (saved != null) {
                            positionMs = saved.getPositionMs();
                        } else {
                            positionMs = 0;
                        }
                        if (saved != null) {
                            durationMs = saved.getDurationMs();
                        } else {
                            durationMs = 0;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, positionMs, durationMs, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(saved);
                    this.label = 5;
                    if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass3(episode, LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    previousEpisode = $result;
                    episode5 = (Episode) previousEpisode;
                    if (episode5 != null) {
                        numBoxInt2 = Boxing.boxInt(episode5.getNumber());
                    } else {
                        numBoxInt2 = null;
                    }
                    previous = numBoxInt2;
                    this.L$0 = previous;
                    this.label = 2;
                    nextEpisode = LanguageSelectionViewModel.this.episodeRepository.getNextEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (nextEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode4 = (Episode) nextEpisode;
                    if (episode4 != null) {
                        numBoxInt = Boxing.boxInt(episode4.getNumber());
                    } else {
                        numBoxInt = null;
                    }
                    next = numBoxInt;
                    $this$update$iv2 = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, previous, next, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388601);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.label = 3;
                    episode2 = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode3 = (Episode) episode2;
                    if (episode3 == null) {
                        return Unit.INSTANCE;
                    }
                    episode = episode3;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = episode;
                    this.label = 4;
                    progressForEpisode = this.$userLists.getProgressForEpisode(episode.getId(), (Continuation) this);
                    if (progressForEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WatchProgress watchProgress3 = (WatchProgress) progressForEpisode;
                    if (watchProgress3 != null) {
                        watchProgress = null;
                    }
                    saved = watchProgress;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState2 = (LanguageUiState) prevValue$iv;
                        if (saved != null) {
                            positionMs = saved.getPositionMs();
                        } else {
                            positionMs = 0;
                        }
                        if (saved != null) {
                            durationMs = saved.getDurationMs();
                        } else {
                            durationMs = 0;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState2, 0, null, null, positionMs, durationMs, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(saved);
                    this.label = 5;
                    if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass3(episode, LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    previous = (Integer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    nextEpisode = $result;
                    episode4 = (Episode) nextEpisode;
                    if (episode4 != null) {
                        numBoxInt = Boxing.boxInt(episode4.getNumber());
                    } else {
                        numBoxInt = null;
                    }
                    next = numBoxInt;
                    $this$update$iv2 = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        nextValue$iv2 = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv2, 0, previous, next, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388601);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.label = 3;
                    episode2 = LanguageSelectionViewModel.this.episodeRepository.getEpisode(LanguageSelectionViewModel.this.animeId, LanguageSelectionViewModel.this.episodeNumber, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode3 = (Episode) episode2;
                    if (episode3 == null) {
                        return Unit.INSTANCE;
                    }
                    episode = episode3;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = episode;
                    this.label = 4;
                    progressForEpisode = this.$userLists.getProgressForEpisode(episode.getId(), (Continuation) this);
                    if (progressForEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WatchProgress watchProgress4 = (WatchProgress) progressForEpisode;
                    if (watchProgress4 != null) {
                        watchProgress = null;
                    }
                    saved = watchProgress;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState3 = (LanguageUiState) prevValue$iv;
                        if (saved != null) {
                            positionMs = saved.getPositionMs();
                        } else {
                            positionMs = 0;
                        }
                        if (saved != null) {
                            durationMs = saved.getDurationMs();
                        } else {
                            durationMs = 0;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState3, 0, null, null, positionMs, durationMs, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(saved);
                    this.label = 5;
                    if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass3(episode, LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    next = (Integer) this.L$1;
                    previous = (Integer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    episode2 = $result;
                    episode3 = (Episode) episode2;
                    if (episode3 == null) {
                        return Unit.INSTANCE;
                    }
                    episode = episode3;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = episode;
                    this.label = 4;
                    progressForEpisode = this.$userLists.getProgressForEpisode(episode.getId(), (Continuation) this);
                    if (progressForEpisode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WatchProgress watchProgress5 = (WatchProgress) progressForEpisode;
                    if (watchProgress5 != null) {
                        watchProgress = null;
                    }
                    saved = watchProgress;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState4 = (LanguageUiState) prevValue$iv;
                        if (saved != null) {
                            positionMs = saved.getPositionMs();
                        } else {
                            positionMs = 0;
                        }
                        if (saved != null) {
                            durationMs = saved.getDurationMs();
                        } else {
                            durationMs = 0;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState4, 0, null, null, positionMs, durationMs, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(saved);
                    this.label = 5;
                    if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass3(episode, LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    episode = (Episode) this.L$2;
                    next = (Integer) this.L$1;
                    previous = (Integer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    progressForEpisode = $result;
                    WatchProgress watchProgress6 = (WatchProgress) progressForEpisode;
                    if (watchProgress6 != null) {
                        watchProgress = null;
                    }
                    saved = watchProgress;
                    $this$update$iv = LanguageSelectionViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        LanguageUiState languageUiState5 = (LanguageUiState) prevValue$iv;
                        if (saved != null) {
                            positionMs = saved.getPositionMs();
                        } else {
                            positionMs = 0;
                        }
                        if (saved != null) {
                            durationMs = saved.getDurationMs();
                        } else {
                            durationMs = 0;
                        }
                        nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState5, 0, null, null, positionMs, durationMs, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(saved);
                    this.label = 5;
                    if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass3(episode, LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;"})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$1$3", v = 2)
        @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n1#2:406\n230#3,5:407\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$1$3\n*L\n343#1:407,5\n*E\n"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<WatchProgress, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Episode $episode;
            private /* synthetic */ LanguageSelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Episode $episode, LanguageSelectionViewModel $receiver, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$episode = $episode;
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$episode, this.this$0, continuation);
                anonymousClass3.L$0 = value;
                return anonymousClass3;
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
                boolean z = progress != null && progress.getEpisodeId() == this.$episode.getId();
                if (!z) {
                    return Unit.INSTANCE;
                }
                WatchProgress watchProgress = (progress == null || progress.getCompleted()) ? null : progress;
                WatchProgress usable = watchProgress;
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, usable != null ? usable.getPositionMs() : 0L, usable != null ? usable.getDurationMs() : 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388583);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((WatchProgress) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {347}, nl = {352}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$2", v = 2)
    static final class C03912 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03912(Continuation<? super C03912> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return LanguageSelectionViewModel.this.new C03912(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;"})
        @DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$observeDesktopDetails$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n777#2:406\n873#2,2:407\n1801#2,10:409\n2199#2:419\n2200#2:421\n1811#2:422\n1#3:420\n230#4,5:423\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$observeDesktopDetails$2$1\n*L\n348#1:406\n348#1:407,2\n349#1:409,10\n349#1:419\n349#1:421\n349#1:422\n349#1:420\n350#1:423,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends DownloadedEpisode>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ LanguageSelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LanguageSelectionViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = value;
                return anonymousClass1;
            }

            private Object invoke(List<DownloadedEpisode> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                Iterable downloads = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                Iterable $this$filter$iv = downloads;
                LanguageSelectionViewModel languageSelectionViewModel = this.this$0;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    DownloadedEpisode it = (DownloadedEpisode) element$iv$iv;
                    if (it.getEpisodeNumber() == languageSelectionViewModel.episodeNumber && it.getDownloadStatus() == DownloadStatus.COMPLETED) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable<DownloadedEpisode> $this$mapNotNullTo$iv$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList();
                for (DownloadedEpisode it2 : $this$mapNotNullTo$iv$iv) {
                    AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                    AnimeLanguage animeLanguageFromCode = AnimeLanguage.Companion.fromCode(String.valueOf(it2.getLanguage()));
                    if (animeLanguageFromCode != null) {
                        destination$iv$iv2.add(animeLanguageFromCode);
                    }
                }
                Set languages = CollectionsKt.toSet((List) destination$iv$iv2);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState) prevValue$iv, 0, null, null, 0L, 0L, languages, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388575);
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
                    if (FlowKt.collectLatest(LanguageSelectionViewModel.this.downloadRepository.getDownloadsByAnime(LanguageSelectionViewModel.this.animeId), new AnonymousClass1(LanguageSelectionViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\bI\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b \u0010!J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\t\u0010D\u001a\u00020\u0007HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010M\u001a\u00020\rHÆ\u0003J\t\u0010N\u001a\u00020\rHÆ\u0003J\t\u0010O\u001a\u00020\rHÆ\u0003J\t\u0010P\u001a\u00020\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\t\u0010S\u001a\u00020\rHÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\rHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0090\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010XJ\u0014\u0010Y\u001a\u00020\r2\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010[\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\\\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010-R\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010-R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010-R\u0011\u0010\u0019\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010-R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u001b\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0011\u0010\u001c\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010#R\u0011\u0010\u001e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010-R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010<\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b=\u0010-R\u0011\u0010>\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b?\u0010-Ê\u0001\f\b^\u0012\b\b_\u0012\u0004\b\u0003\u0010\u0002¨\u0006]"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "", "animeId", "", "previousEpisode", "nextEpisode", "resumePositionMs", "", "resumeDurationMs", "downloadedLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "isLoading", "", "animeName", "", "animePoster", "animeBanner", "episodeNumber", "availableLanguages", "", "preferredLanguage", "isPremium", "isPremiumAccount", "isSessionLoading", "isChristmasGiftActive", "downloadMessage", "adRewarded", "pointUnlocked", "pointKawaii", "isSpendingPoint", "spendMessage", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;JJLjava/util/Set;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZZLjava/lang/String;ZZIZLjava/lang/String;)V", "getAnimeId", "()I", "getPreviousEpisode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextEpisode", "getResumePositionMs", "()J", "getResumeDurationMs", "getDownloadedLanguages", "()Ljava/util/Set;", "()Z", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "getEpisodeNumber", "getAvailableLanguages", "()Ljava/util/List;", "getPreferredLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getDownloadMessage", "getAdRewarded", "getPointUnlocked", "getPointKawaii", "getSpendMessage", "canPlayWithoutPoints", "getCanPlayWithoutPoints", "canSpendPoints", "getCanSpendPoints", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;JJLjava/util/Set;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZZLjava/lang/String;ZZIZLjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class LanguageUiState {
        private final int animeId;
        private final Integer previousEpisode;
        private final Integer nextEpisode;
        private final long resumePositionMs;
        private final long resumeDurationMs;
        private final Set<AnimeLanguage> downloadedLanguages;
        private final boolean isLoading;
        private final String animeName;
        private final String animePoster;
        private final String animeBanner;
        private final int episodeNumber;
        private final List<AnimeLanguage> availableLanguages;
        private final AnimeLanguage preferredLanguage;
        private final boolean isPremium;
        private final boolean isPremiumAccount;
        private final boolean isSessionLoading;
        private final boolean isChristmasGiftActive;
        private final String downloadMessage;
        private final boolean adRewarded;
        private final boolean pointUnlocked;
        private final int pointKawaii;
        private final boolean isSpendingPoint;
        private final String spendMessage;

        @JvmField
        public static final int $stable = 0;

        private int component1() {
            return this.animeId;
        }

        private Integer component2() {
            return this.previousEpisode;
        }

        private Integer component3() {
            return this.nextEpisode;
        }

        private long component4() {
            return this.resumePositionMs;
        }

        private long component5() {
            return this.resumeDurationMs;
        }

        private Set<AnimeLanguage> component6() {
            return this.downloadedLanguages;
        }

        private boolean component7() {
            return this.isLoading;
        }

        private String component8() {
            return this.animeName;
        }

        private String component9() {
            return this.animePoster;
        }

        private String component10() {
            return this.animeBanner;
        }

        private int component11() {
            return this.episodeNumber;
        }

        private List<AnimeLanguage> component12() {
            return this.availableLanguages;
        }

        private AnimeLanguage component13() {
            return this.preferredLanguage;
        }

        private boolean component14() {
            return this.isPremium;
        }

        private boolean component15() {
            return this.isPremiumAccount;
        }

        private boolean component16() {
            return this.isSessionLoading;
        }

        private boolean component17() {
            return this.isChristmasGiftActive;
        }

        private String component18() {
            return this.downloadMessage;
        }

        private boolean component19() {
            return this.adRewarded;
        }

        private boolean component20() {
            return this.pointUnlocked;
        }

        private int component21() {
            return this.pointKawaii;
        }

        private boolean component22() {
            return this.isSpendingPoint;
        }

        private String component23() {
            return this.spendMessage;
        }

        private static LanguageUiState copy(int animeId, Integer previousEpisode, Integer nextEpisode, long resumePositionMs, long resumeDurationMs, Set<? extends AnimeLanguage> downloadedLanguages, boolean isLoading, String animeName, String animePoster, String animeBanner, int episodeNumber, List<? extends AnimeLanguage> availableLanguages, AnimeLanguage preferredLanguage, boolean isPremium, boolean isPremiumAccount, boolean isSessionLoading, boolean isChristmasGiftActive, String downloadMessage, boolean adRewarded, boolean pointUnlocked, int pointKawaii, boolean isSpendingPoint, String spendMessage) {
            Intrinsics.checkNotNullParameter(downloadedLanguages, "downloadedLanguages");
            Intrinsics.checkNotNullParameter(availableLanguages, "availableLanguages");
            return new LanguageUiState(animeId, previousEpisode, nextEpisode, resumePositionMs, resumeDurationMs, downloadedLanguages, isLoading, animeName, animePoster, animeBanner, episodeNumber, availableLanguages, preferredLanguage, isPremium, isPremiumAccount, isSessionLoading, isChristmasGiftActive, downloadMessage, adRewarded, pointUnlocked, pointKawaii, isSpendingPoint, spendMessage);
        }

        public final String toString() {
            int i = this.animeId;
            Integer num = this.previousEpisode;
            Integer num2 = this.nextEpisode;
            long j = this.resumePositionMs;
            long j2 = this.resumeDurationMs;
            Set<AnimeLanguage> set = this.downloadedLanguages;
            boolean z = this.isLoading;
            String str = this.animeName;
            String str2 = this.animePoster;
            String str3 = this.animeBanner;
            int i2 = this.episodeNumber;
            List<AnimeLanguage> list = this.availableLanguages;
            AnimeLanguage animeLanguage = this.preferredLanguage;
            boolean z2 = this.isPremium;
            boolean z3 = this.isPremiumAccount;
            boolean z4 = this.isSessionLoading;
            boolean z5 = this.isChristmasGiftActive;
            String str4 = this.downloadMessage;
            boolean z6 = this.adRewarded;
            boolean z7 = this.pointUnlocked;
            int i3 = this.pointKawaii;
            boolean z8 = this.isSpendingPoint;
            String str5 = this.spendMessage;
            return "LanguageUiState(animeId=" + i + ", previousEpisode=" + num + ", nextEpisode=" + num2 + ", resumePositionMs=" + j + ", resumeDurationMs=" + i + ", downloadedLanguages=" + j2 + ", isLoading=" + i + ", animeName=" + set + ", animePoster=" + z + ", animeBanner=" + str + ", episodeNumber=" + str2 + ", availableLanguages=" + str3 + ", preferredLanguage=" + i2 + ", isPremium=" + list + ", isPremiumAccount=" + animeLanguage + ", isSessionLoading=" + z2 + ", isChristmasGiftActive=" + z3 + ", downloadMessage=" + z4 + ", adRewarded=" + z5 + ", pointUnlocked=" + str4 + ", pointKawaii=" + z6 + ", isSpendingPoint=" + z7 + ", spendMessage=" + i3 + ")";
        }

        public final int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.animeId) * 31) + (this.previousEpisode == null ? 0 : this.previousEpisode.hashCode())) * 31) + (this.nextEpisode == null ? 0 : this.nextEpisode.hashCode())) * 31) + Long.hashCode(this.resumePositionMs)) * 31) + Long.hashCode(this.resumeDurationMs)) * 31) + this.downloadedLanguages.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.animeName == null ? 0 : this.animeName.hashCode())) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + (this.animeBanner == null ? 0 : this.animeBanner.hashCode())) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + this.availableLanguages.hashCode()) * 31) + (this.preferredLanguage == null ? 0 : this.preferredLanguage.hashCode())) * 31) + Boolean.hashCode(this.isPremium)) * 31) + Boolean.hashCode(this.isPremiumAccount)) * 31) + Boolean.hashCode(this.isSessionLoading)) * 31) + Boolean.hashCode(this.isChristmasGiftActive)) * 31) + (this.downloadMessage == null ? 0 : this.downloadMessage.hashCode())) * 31) + Boolean.hashCode(this.adRewarded)) * 31) + Boolean.hashCode(this.pointUnlocked)) * 31) + Integer.hashCode(this.pointKawaii)) * 31) + Boolean.hashCode(this.isSpendingPoint)) * 31) + (this.spendMessage == null ? 0 : this.spendMessage.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LanguageUiState)) {
                return false;
            }
            LanguageUiState languageUiState = (LanguageUiState) other;
            return this.animeId == languageUiState.animeId && Intrinsics.areEqual(this.previousEpisode, languageUiState.previousEpisode) && Intrinsics.areEqual(this.nextEpisode, languageUiState.nextEpisode) && this.resumePositionMs == languageUiState.resumePositionMs && this.resumeDurationMs == languageUiState.resumeDurationMs && Intrinsics.areEqual(this.downloadedLanguages, languageUiState.downloadedLanguages) && this.isLoading == languageUiState.isLoading && Intrinsics.areEqual(this.animeName, languageUiState.animeName) && Intrinsics.areEqual(this.animePoster, languageUiState.animePoster) && Intrinsics.areEqual(this.animeBanner, languageUiState.animeBanner) && this.episodeNumber == languageUiState.episodeNumber && Intrinsics.areEqual(this.availableLanguages, languageUiState.availableLanguages) && this.preferredLanguage == languageUiState.preferredLanguage && this.isPremium == languageUiState.isPremium && this.isPremiumAccount == languageUiState.isPremiumAccount && this.isSessionLoading == languageUiState.isSessionLoading && this.isChristmasGiftActive == languageUiState.isChristmasGiftActive && Intrinsics.areEqual(this.downloadMessage, languageUiState.downloadMessage) && this.adRewarded == languageUiState.adRewarded && this.pointUnlocked == languageUiState.pointUnlocked && this.pointKawaii == languageUiState.pointKawaii && this.isSpendingPoint == languageUiState.isSpendingPoint && Intrinsics.areEqual(this.spendMessage, languageUiState.spendMessage);
        }

        public LanguageUiState() {
            this(0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 8388607);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LanguageUiState(int animeId, Integer previousEpisode, Integer nextEpisode, long resumePositionMs, long resumeDurationMs, Set<? extends AnimeLanguage> set, boolean isLoading, String animeName, String animePoster, String animeBanner, int episodeNumber, List<? extends AnimeLanguage> list, AnimeLanguage preferredLanguage, boolean isPremium, boolean isPremiumAccount, boolean isSessionLoading, boolean isChristmasGiftActive, String downloadMessage, boolean adRewarded, boolean pointUnlocked, int pointKawaii, boolean isSpendingPoint, String spendMessage) {
            Intrinsics.checkNotNullParameter(set, "downloadedLanguages");
            Intrinsics.checkNotNullParameter(list, "availableLanguages");
            this.animeId = animeId;
            this.previousEpisode = previousEpisode;
            this.nextEpisode = nextEpisode;
            this.resumePositionMs = resumePositionMs;
            this.resumeDurationMs = resumeDurationMs;
            this.downloadedLanguages = set;
            this.isLoading = isLoading;
            this.animeName = animeName;
            this.animePoster = animePoster;
            this.animeBanner = animeBanner;
            this.episodeNumber = episodeNumber;
            this.availableLanguages = list;
            this.preferredLanguage = preferredLanguage;
            this.isPremium = isPremium;
            this.isPremiumAccount = isPremiumAccount;
            this.isSessionLoading = isSessionLoading;
            this.isChristmasGiftActive = isChristmasGiftActive;
            this.downloadMessage = downloadMessage;
            this.adRewarded = adRewarded;
            this.pointUnlocked = pointUnlocked;
            this.pointKawaii = pointKawaii;
            this.isSpendingPoint = isSpendingPoint;
            this.spendMessage = spendMessage;
        }

        public /* synthetic */ LanguageUiState(int i, Integer num, Integer num2, long j, long j2, Set set, boolean z, String str, String str2, String str3, int i2, List list, AnimeLanguage animeLanguage, boolean z2, boolean z3, boolean z4, boolean z5, String str4, boolean z6, boolean z7, int i3, boolean z8, String str5, int i4) {
            this((i4 & 1) != 0 ? 0 : i, null, null, 0L, 0L, (i4 & 32) != 0 ? SetsKt.emptySet() : set, (i4 & 64) != 0 ? true : z, null, null, null, (i4 & 1024) != 0 ? 0 : i2, (i4 & 2048) != 0 ? CollectionsKt.emptyList() : list, null, false, (i4 & 16384) != 0 ? false : z3, (i4 & 32768) != 0 ? false : z4, (i4 & 65536) != 0 ? false : z5, null, false, false, 0, false, null);
        }

        public final int getAnimeId() {
            return this.animeId;
        }

        public final Integer getPreviousEpisode() {
            return this.previousEpisode;
        }

        public final Integer getNextEpisode() {
            return this.nextEpisode;
        }

        public final long getResumePositionMs() {
            return this.resumePositionMs;
        }

        public final long getResumeDurationMs() {
            return this.resumeDurationMs;
        }

        public final Set<AnimeLanguage> getDownloadedLanguages() {
            return this.downloadedLanguages;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final String getAnimeName() {
            return this.animeName;
        }

        public final String getAnimePoster() {
            return this.animePoster;
        }

        public final String getAnimeBanner() {
            return this.animeBanner;
        }

        public final int getEpisodeNumber() {
            return this.episodeNumber;
        }

        public final List<AnimeLanguage> getAvailableLanguages() {
            return this.availableLanguages;
        }

        public final AnimeLanguage getPreferredLanguage() {
            return this.preferredLanguage;
        }

        public final boolean isPremium() {
            return this.isPremium;
        }

        private boolean isPremiumAccount() {
            return this.isPremiumAccount;
        }

        private boolean isSessionLoading() {
            return this.isSessionLoading;
        }

        private boolean isChristmasGiftActive() {
            return this.isChristmasGiftActive;
        }

        public final String getDownloadMessage() {
            return this.downloadMessage;
        }

        public final boolean getAdRewarded() {
            return this.adRewarded;
        }

        public final boolean getPointUnlocked() {
            return this.pointUnlocked;
        }

        public final int getPointKawaii() {
            return this.pointKawaii;
        }

        public final boolean isSpendingPoint() {
            return this.isSpendingPoint;
        }

        public final String getSpendMessage() {
            return this.spendMessage;
        }

        public final boolean getCanPlayWithoutPoints() {
            return this.isPremium || this.pointUnlocked || this.isChristmasGiftActive;
        }

        public final boolean getCanSpendPoints() {
            return (this.isSessionLoading || this.isPremiumAccount || this.isPremium || this.isChristmasGiftActive) ? false : true;
        }

        public static /* synthetic */ LanguageUiState copy$default$ab4e12(LanguageUiState languageUiState, int i, Integer num, Integer num2, long j, long j2, Set set, boolean z, String str, String str2, String str3, int i2, List list, AnimeLanguage animeLanguage, boolean z2, boolean z3, boolean z4, boolean z5, String str4, boolean z6, boolean z7, int i3, boolean z8, String str5, int i4) {
            if ((i4 & 1) != 0) {
                i = languageUiState.animeId;
            }
            if ((i4 & 2) != 0) {
                num = languageUiState.previousEpisode;
            }
            if ((i4 & 4) != 0) {
                num2 = languageUiState.nextEpisode;
            }
            if ((i4 & 8) != 0) {
                j = languageUiState.resumePositionMs;
            }
            if ((i4 & 16) != 0) {
                j2 = languageUiState.resumeDurationMs;
            }
            if ((i4 & 32) != 0) {
                set = languageUiState.downloadedLanguages;
            }
            if ((i4 & 64) != 0) {
                z = languageUiState.isLoading;
            }
            if ((i4 & 128) != 0) {
                str = languageUiState.animeName;
            }
            if ((i4 & 256) != 0) {
                str2 = languageUiState.animePoster;
            }
            if ((i4 & 512) != 0) {
                str3 = languageUiState.animeBanner;
            }
            if ((i4 & 1024) != 0) {
                i2 = languageUiState.episodeNumber;
            }
            if ((i4 & 2048) != 0) {
                list = languageUiState.availableLanguages;
            }
            if ((i4 & 4096) != 0) {
                animeLanguage = languageUiState.preferredLanguage;
            }
            if ((i4 & 8192) != 0) {
                z2 = languageUiState.isPremium;
            }
            if ((i4 & 16384) != 0) {
                z3 = languageUiState.isPremiumAccount;
            }
            if ((i4 & 32768) != 0) {
                z4 = languageUiState.isSessionLoading;
            }
            if ((i4 & 65536) != 0) {
                z5 = languageUiState.isChristmasGiftActive;
            }
            if ((i4 & 131072) != 0) {
                str4 = languageUiState.downloadMessage;
            }
            if ((i4 & User32.WS_THICKFRAME) != 0) {
                z6 = languageUiState.adRewarded;
            }
            if ((i4 & 524288) != 0) {
                z7 = languageUiState.pointUnlocked;
            }
            if ((i4 & 1048576) != 0) {
                i3 = languageUiState.pointKawaii;
            }
            if ((i4 & 2097152) != 0) {
                z8 = languageUiState.isSpendingPoint;
            }
            if ((i4 & 4194304) != 0) {
                str5 = languageUiState.spendMessage;
            }
            Set set2 = set;
            List list2 = list;
            Intrinsics.checkNotNullParameter(set2, "downloadedLanguages");
            Intrinsics.checkNotNullParameter(list2, "availableLanguages");
            return new LanguageUiState(i, num, num2, j, j2, set2, z, str, str2, str3, i2, list2, animeLanguage, z2, z3, z4, z5, str4, z6, z7, i3, z8, str5);
        }
    }
}
