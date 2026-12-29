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
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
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
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftStatus;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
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
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001AB\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010,\u001a\u00020-H\u0014J\b\u0010.\u001a\u00020-H\u0002J\u000e\u0010/\u001a\u00020-2\u0006\u00100\u001a\u000201J\u0018\u00102\u001a\u0004\u0018\u0001032\u0006\u00100\u001a\u000201H\u0086@\u00a2\u0006\u0002\u00104J\u0006\u00105\u001a\u00020-J\"\u00106\u001a\u00020-2\u0006\u00100\u001a\u0002012\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020-08J\b\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u00020-J\u0006\u0010<\u001a\u00020-J\u000e\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020'0)\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010=\u001a\u00020:X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bC\u0012\b\bD\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006B"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "getAnimeById", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;", "getLanguages", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetAvailableLanguagesByAnimeNumberUseCase;", "canDownloadMore", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/CanDownloadMoreUseCase;", "isEpisodeDownloaded", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/IsEpisodeDownloadedUseCase;", "queueDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimeByIdUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/GetAvailableLanguagesByAnimeNumberUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/CanDownloadMoreUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/IsEpisodeDownloadedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;)V", "log", "Lco/touchlab/kermit/Logger;", "animeId", "", "episodeNumber", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadEpisode", "onDownload", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getOfflinePathForLanguage", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissDownloadMessage", "selectLanguage", "onSelected", "Lkotlin/Function1;", "canSpendPointsNow", "", "spendPointForEpisode", "dismissSpendMessage", "desktopDetailsObserved", "observeDesktopDetails", "userLists", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "LanguageUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,405:1\n102#2,2:406\n104#2:417\n102#2,2:418\n104#2:429\n31#3,9:408\n31#3,9:420\n230#4,5:430\n230#4,5:435\n230#4,5:440\n230#4,5:445\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel\n*L\n77#1:406,2\n77#1:417\n90#1:418,2\n90#1:429\n77#1:408,9\n90#1:420,9\n247#1:430,5\n251#1:435,5\n278#1:440,5\n324#1:445,5\n*E\n"})
public final class LanguageSelectionViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public LanguageSelectionViewModel(LanguageSelectionKey route2, GetAnimeByIdUseCase getAnimeById, GetAvailableLanguagesByAnimeNumberUseCase getLanguages, CanDownloadMoreUseCase canDownloadMore2, IsEpisodeDownloadedUseCase isEpisodeDownloaded222, QueueDownloadUseCase queueDownload2, SessionManager sessionManager, EpisodeRepository episodeRepository, DownloadRepository downloadRepository, AuthRepository authRepository, PremiumEntitlementAuthorizer premiumEntitlement, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope, ChristmasGiftGate christmasGift2) {
        LanguageSelectionViewModel languageSelectionViewModel;
        void this_$iv$iv;
        void var3_6;
        void var2_4;
        Intrinsics.checkNotNullParameter((Object)route2, (String)"route");
        Intrinsics.checkNotNullParameter((Object)getAnimeById, (String)"getAnimeById");
        Intrinsics.checkNotNullParameter((Object)getLanguages, (String)"getLanguages");
        Intrinsics.checkNotNullParameter((Object)canDownloadMore2, (String)"canDownloadMore");
        Intrinsics.checkNotNullParameter((Object)isEpisodeDownloaded222, (String)"isEpisodeDownloaded");
        Intrinsics.checkNotNullParameter((Object)queueDownload2, (String)"queueDownload");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)episodeRepository, (String)"episodeRepository");
        Intrinsics.checkNotNullParameter((Object)downloadRepository, (String)"downloadRepository");
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        this.route = route2;
        this.getAnimeById = var2_4;
        this.getLanguages = var3_6;
        this.canDownloadMore = canDownloadMore2;
        this.isEpisodeDownloaded = isEpisodeDownloaded222;
        this.queueDownload = queueDownload2;
        this.sessionManager = sessionManager;
        this.episodeRepository = episodeRepository;
        this.downloadRepository = downloadRepository;
        this.authRepository = authRepository;
        this.premiumEntitlement = premiumEntitlement;
        this.appSettingsRepository = appSettingsRepository;
        this.applicationScope = applicationScope;
        this.christmasGift = christmasGift2;
        this.log = Logger.Companion.withTag("LanguageSelectionVM");
        this.animeId = this.route.getAnimeId();
        this.episodeNumber = this.route.getEpisodeNumber();
        int route2 = this.animeId;
        int n = this.episodeNumber;
        boolean bl = this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading;
        boolean bl2 = this.sessionManager.isPremium();
        ChristmasGiftGate christmasGiftGate = this.christmasGift;
        boolean isEpisodeDownloaded222 = christmasGiftGate != null ? christmasGiftGate.isActive() : false;
        this._uiState = StateFlowKt.MutableStateFlow((Object)new LanguageUiState(route2, null, null, 0L, 0L, null, false, null, null, null, n, null, null, false, bl2, bl, isEpisodeDownloaded222, null, false, false, 0, false, null, 8272894));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        BaseLogger isEpisodeDownloaded222 = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)((Object)languageSelectionViewModel)) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 route=" + this.route + " (animeId=" + this.animeId + ", ep=" + this.episodeNumber + ")";
        }
        languageSelectionViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)languageSelectionViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(languageSelectionViewModel, null){
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                        if (FlowKt.collectLatest(LanguageSelectionViewModel.access$getGetAnimeById$p(this.this$0).invoke(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<Anime, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                                void v2;
                                void v1;
                                void v0;
                                LanguageUiState languageUiState;
                                LanguageUiState nextValue$iv;
                                void var3_3;
                                Anime anime = (Anime)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                do {
                                    void anime2;
                                    Object prevValue$iv = $this$update$iv.getValue();
                                    languageUiState = (LanguageUiState)prevValue$iv;
                                    v0 = anime2;
                                    v1 = anime2;
                                    v2 = anime2;
                                } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, 0L, 0L, null, false, v0 != null ? v0.getName() : null, v1 != null ? v1.getPoster() : null, v2 != null ? v2.getBanner() : null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFC7F))));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadEpisode.1 var2_2;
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)languageSelectionViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(languageSelectionViewModel, null){
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                        if (FlowKt.collectLatest((Flow)FlowKt.combine((Flow)((Flow)LanguageSelectionViewModel.access$getSessionManager$p(this.this$0).getSessionState()), (Flow)((Flow)LanguageSelectionViewModel.access$getPremiumEntitlement$p(this.this$0).isPremium()), (Function3)((Function3)new Function3<SessionState, Boolean, Continuation<? super Pair<? extends SessionState, ? extends Boolean>>, Object>(null){
                            private int label;
                            private /* synthetic */ SessionState L$0$5f790d9c;
                            private /* synthetic */ boolean Z$0;
                            {
                                super(3, (Continuation)var1_1);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                SessionState sessionState = this.L$0$5f790d9c;
                                boolean bl = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return TuplesKt.to((Object)sessionState, (Object)Boxing.boxBoolean((boolean)bl));
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(SessionState p1, boolean p2, Continuation<? super Pair<? extends SessionState, Boolean>> p3) {
                                void var1_1;
                                SessionState sessionState;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0$5f790d9c = sessionState;
                                var2_2.Z$0 = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Function2)((Function2)new Function2<Pair<? extends SessionState, ? extends Boolean>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                                int n;
                                boolean bl;
                                User user;
                                boolean bl2;
                                LanguageUiState it;
                                LanguageUiState nextValue$iv;
                                Object prevValue$iv;
                                void <destruct>;
                                Pair pair = (Pair)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                SessionState state2 = (SessionState)<destruct>.component1();
                                boolean premium = (Boolean)<destruct>.component2();
                                SessionState.LoggedIn loggedIn = state2 instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)state2 : null;
                                User user2 = loggedIn != null ? loggedIn.getUser() : null;
                                MutableStateFlow $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                do {
                                    prevValue$iv = $this$update$iv.getValue();
                                    it = (LanguageUiState)prevValue$iv;
                                    User user3 = user2;
                                    n = user3 != null ? user3.getPointKawaii() : 0;
                                    bl = state2 instanceof SessionState.Loading;
                                    user = user2;
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(it, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, premium, bl2 = (user != null ? user.isPremium() : 0) > 0, bl, false, null, false, false, n, false, null, 0x6F1FFF))));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadEpisode.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Pair<? extends SessionState, Boolean> p1, Continuation<? super Unit> p2) {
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)languageSelectionViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(languageSelectionViewModel, null){
            private Episode L$0$5f790d9c;
            private Object L$1;
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                block8: {
                    var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            v0 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                            if (v0 == var3_3) {
                                return var3_3;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            if ((episode = (Episode)v0) == null) break;
                            $result = episode;
                            var4_5 = this.this$0;
                            it = $result;
                            this.L$0$5f790d9c = episode;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)it);
                            this.label = 2;
                            v1 = LanguageSelectionViewModel.access$getEpisodeRepository$p(var4_5).isPointUnlocked$7899b44e(it.getId(), (ContinuationImpl)this);
                            if (v1 == var3_3) {
                                return var3_3;
                            }
                            ** GOTO lbl30
                        }
                        case 2: {
                            (Episode)this.L$1;
                            episode = this.L$0$5f790d9c;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl30:
                            // 2 sources

                            v2 = (Boolean)v1;
                            break block8;
                        }
                    }
                    v2 = false;
                }
                pointUnlocked = v2;
                $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    it = (LanguageUiState)prevValue$iv;
                    v3 = episode;
                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState)it, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, v3 != null ? v3.getAdRewarded() : false, pointUnlocked != false, 0, false, null, 0x73FFFF))));
                return Unit.INSTANCE;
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)languageSelectionViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(languageSelectionViewModel, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
        if (this.christmasGift != null) {
            BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                private int label;
                private /* synthetic */ LanguageSelectionViewModel this$0;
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
                            if (FlowKt.collectLatest(this.this$0.christmasGift.observe(), (Function2)((Function2)new Function2<ChristmasGiftStatus, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ LanguageSelectionViewModel this$0;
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
                                    void status;
                                    Object prevValue$iv;
                                    LanguageUiState languageUiState;
                                    LanguageUiState nextValue$iv;
                                    void var3_3;
                                    ChristmasGiftStatus christmasGiftStatus = (ChristmasGiftStatus)this.L$0;
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)$result);
                                    MutableStateFlow $this$update$iv = this.this$0._uiState;
                                    while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState = (LanguageUiState)(prevValue$iv = $this$update$iv.getValue()), 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, status.getActive() != null, null, false, false, 0, false, null, 0x7EFFFF)))) {
                                    }
                                    return Unit.INSTANCE;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var1_1;
                                    1 var2_2;
                                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                                    v0.L$0 = var1_1;
                                    return (Continuation)var2_2;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(ChristmasGiftStatus p1, Continuation<? super Unit> p2) {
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
    }

    private /* synthetic */ LanguageSelectionViewModel(LanguageSelectionKey languageSelectionKey, GetAnimeByIdUseCase getAnimeByIdUseCase, GetAvailableLanguagesByAnimeNumberUseCase getAvailableLanguagesByAnimeNumberUseCase, CanDownloadMoreUseCase canDownloadMoreUseCase, IsEpisodeDownloadedUseCase isEpisodeDownloadedUseCase, QueueDownloadUseCase queueDownloadUseCase, SessionManager sessionManager, EpisodeRepository episodeRepository, DownloadRepository downloadRepository, AuthRepository authRepository, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope, ChristmasGiftGate christmasGiftGate, int n) {
        if ((n & 0x800) != 0) {
            appSettingsRepository = null;
        }
        if ((n & 0x1000) != 0) {
            applicationScope = null;
        }
        if ((n & 0x2000) != 0) {
            christmasGiftGate = null;
        }
        this(languageSelectionKey, getAnimeByIdUseCase, getAvailableLanguagesByAnimeNumberUseCase, canDownloadMoreUseCase, isEpisodeDownloadedUseCase, queueDownloadUseCase, sessionManager, episodeRepository, downloadRepository, authRepository, premiumEntitlementAuthorizer, appSettingsRepository, applicationScope, christmasGiftGate);
    }

    public final StateFlow<LanguageUiState> getUiState() {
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
            String cfr_ignored_0 = "\u274c DESTROYED \u2014 route=" + this.route + " (animeId=" + this.animeId + ", ep=" + this.episodeNumber + ")";
        }
    }

    private final void loadEpisode() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void onDownload(AnimeLanguage language) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (AnimeLanguage)var1_1, null){
            private Object L$0;
            private Object L$1;
            private int I$0;
            private int I$1;
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
            private /* synthetic */ AnimeLanguage $language;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$language = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        state = (LanguageUiState)LanguageSelectionViewModel.access$get_uiState$p(this.this$0).getValue();
                        if (!LanguageSelectionViewModel.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                            message = LanguageSelectionViewModel.access$getSessionManager$p(this.this$0).isPremium() != false ? "No se pudo verificar Premium en este dispositivo. Actualiza Inicio e int\u00e9ntalo de nuevo." : "Solo usuarios Premium pueden descargar";
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(var4_7 = (LanguageUiState)prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, message, false, false, 0, false, null, 0x7DFFFF)))) {
                            }
                            return Unit.INSTANCE;
                        }
                        v0 = StringsKt.toIntOrNull((String)this.$language.getCode());
                        if (v0 == null) {
                            return Unit.INSTANCE;
                        }
                        langInt = v0;
                        this.L$0 = prevValue$iv;
                        this.I$0 = langInt;
                        this.label = 1;
                        v1 = LanguageSelectionViewModel.access$isEpisodeDownloaded$p(this.this$0).invoke(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), langInt, (Continuation<? super Boolean>)((Continuation)this));
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        langInt = this.I$0;
                        state = (LanguageUiState)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
                        v1 = $this$update$iv;
lbl28:
                        // 2 sources

                        if (((Boolean)v1).booleanValue()) {
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (LanguageUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Este episodio ya est\u00e1 descargado", false, false, 0, false, null, 0x7DFFFF))));
                            return Unit.INSTANCE;
                        }
                        this.L$0 = prevValue$iv;
                        this.I$0 = langInt;
                        this.label = 2;
                        v2 = LanguageSelectionViewModel.access$getCanDownloadMore$p(this.this$0).invoke((Continuation<? super Boolean>)((Continuation)this));
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl47
                    }
                    case 2: {
                        langInt = this.I$0;
                        state = (LanguageUiState)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
                        v2 = $this$update$iv;
lbl47:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) {
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (LanguageUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "L\u00edmite de descargas alcanzado", false, false, 0, false, null, 0x7DFFFF))));
                            return Unit.INSTANCE;
                        }
                        this.L$0 = prevValue$iv;
                        this.I$0 = langInt;
                        this.label = 3;
                        v3 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                        if (v3 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl66
                    }
                    case 3: {
                        langInt = this.I$0;
                        state = (LanguageUiState)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
                        v3 = $this$update$iv;
lbl66:
                        // 2 sources

                        episodeId = (episode /* !! */  = (Episode)v3) != null ? episode /* !! */ .getId() : 0;
                        v4 = LanguageSelectionViewModel.access$getQueueDownload$p(this.this$0);
                        v5 = LanguageSelectionViewModel.access$getAnimeId$p(this.this$0);
                        v6 = state.getAnimeName();
                        if (v6 == null) {
                            v6 = "";
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)episode /* !! */ );
                        this.I$0 = langInt;
                        this.I$1 = episodeId;
                        this.label = 4;
                        v7 = v4.invoke-bMdYcbs(v5, v6, state.getAnimePoster(), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), episodeId, langInt, (Continuation<? super Result<String>>)((Continuation)this));
                        if (v7 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl90
                    }
                    case 4: {
                        (Episode)this.L$1;
                        (LanguageUiState)this.L$0;
                        ResultKt.throwOnFailure((Object)episode /* !! */ );
                        v7 = ((Result)episode /* !! */ ).unbox-impl();
lbl90:
                        // 2 sources

                        var2_3 = v7;
                        episodeId = v7;
                        episode /* !! */  = this.this$0;
                        var2_3 = this.$language;
                        langInt = this.this$0;
                        v8 = Result.exceptionOrNull-impl((Object)episodeId);
                        if (v8 == null) {
                            (String)episodeId;
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p((LanguageSelectionViewModel)episode /* !! */ );
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState)(var5_2 = (LanguageUiState)prevValue$iv), 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + LanguageSelectionViewModel.access$getEpisodeNumber$p((LanguageSelectionViewModel)episode /* !! */ ) + " " + var2_3.getShortName(), false, false, 0, false, null, 0x7DFFFF)))) {
                            }
                        } else {
                            error = v8;
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p((LanguageSelectionViewModel)$this$update$iv);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (LanguageUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 0x7DFFFF))));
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
    public final Object getOfflinePathForLanguage(AnimeLanguage language, Continuation<? super String> $completion) {
        void var2_3;
        void var1_2;
        Integer n = StringsKt.toIntOrNull((String)language.getCode());
        if (n == null) {
            return null;
        }
        int langInt = n;
        return this.downloadRepository.getCompletedDownloadPath(this.animeId, this.episodeNumber, (int)var1_2, (Continuation<? super String>)var2_3);
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissDownloadMessage() {
        LanguageUiState languageUiState;
        void var2_2;
        MutableStateFlow<LanguageUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            languageUiState = (LanguageUiState)prevValue$iv;
            LanguageUiState nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7DFFFF);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)languageUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void selectLanguage(AnimeLanguage language, Function1<? super AnimeLanguage, Unit> onSelected) {
        void var1_1;
        void var2_2;
        LanguageUiState languageUiState;
        LanguageUiState nextValue$iv;
        Object prevValue$iv;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        Intrinsics.checkNotNullParameter(onSelected, (String)"onSelected");
        MutableStateFlow<LanguageUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState = (LanguageUiState)prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, language, false, false, false, false, null, false, false, 0, false, null, 0x7FEFFF)))) {
        }
        AppSettingsRepository appSettingsRepository = this.appSettingsRepository;
        if (appSettingsRepository != null) {
            AppSettingsRepository repo = appSettingsRepository;
            ApplicationScope applicationScope = this.applicationScope;
            BuildersKt.launch$default((CoroutineScope)(applicationScope != null ? (CoroutineScope)applicationScope : ViewModelKt.getViewModelScope((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(repo, this, language, null){
                private int label;
                private /* synthetic */ AppSettingsRepository $repo;
                private /* synthetic */ LanguageSelectionViewModel this$0;
                private /* synthetic */ AnimeLanguage $language;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$repo = var1_1;
                    this.this$0 = var2_2;
                    this.$language = var3_3;
                    super(2, $completion);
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
                            if (this.$repo.setPreferredLanguageForAnime(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), this.$language.getCode(), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
        var2_2.invoke((Object)var1_1);
    }

    private final boolean canSpendPointsNow() {
        if (!(this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading || this.sessionManager.isPremium() || this.premiumEntitlement.hasValidEntitlement())) {
            ChristmasGiftGate christmasGiftGate = this.christmasGift;
            if (!(christmasGiftGate != null ? christmasGiftGate.isActive() : false)) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public final void spendPointForEpisode() {
        LanguageUiState languageUiState;
        void var2_2;
        if (((LanguageUiState)this._uiState.getValue()).isSpendingPoint() || !this.canSpendPointsNow()) {
            return;
        }
        MutableStateFlow<LanguageUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            languageUiState = (LanguageUiState)prevValue$iv;
            LanguageUiState nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, true, null, 0x5FFFFF);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)languageUiState));
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private LanguageSelectionViewModel L$3$5f790d9c;
            private User L$4$5f790d9c;
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        session = (SessionState)LanguageSelectionViewModel.access$getSessionManager$p(this.this$0).getSessionState().getValue();
                        this.L$0 = session;
                        this.label = 1;
                        v0 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        session = (SessionState)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        episode = (Episode)v0;
                        if (!Intrinsics.areEqual((Object)LanguageSelectionViewModel.access$getSessionManager$p(this.this$0).getSessionState().getValue(), (Object)session) || !LanguageSelectionViewModel.access$canSpendPointsNow(this.this$0)) {
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState)($result = (LanguageUiState)prevValue$iv), 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x5FFFFF)))) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (episode == null) {
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (LanguageUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, "No se encontr\u00f3 el episodio", 0x1FFFFF))));
                            return Unit.INSTANCE;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                        this.L$1 = episode;
                        this.label = 2;
                        v1 = LanguageSelectionViewModel.access$getAuthRepository$p(this.this$0).spendPoint-IoAF18A((Continuation<? super Result<User>>)((Continuation)this));
                        if (v1 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        episode = (Episode)this.L$1;
                        session = (SessionState)this.L$0;
                        ResultKt.throwOnFailure((Object)nextValue$iv);
                        v1 = ((Result)nextValue$iv).unbox-impl();
lbl41:
                        // 2 sources

                        var4_7 = v1;
                        var5_11 = this.this$0;
                        if (!Result.isSuccess-impl((Object)var4_7)) ** GOTO lbl75
                        user = (User)var4_7;
                        LanguageSelectionViewModel.access$getSessionManager$p(var5_11).updateCurrentUser(user);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)episode);
                        this.L$2 = var4_7;
                        this.L$3$5f790d9c = var5_11;
                        this.L$4$5f790d9c = user;
                        this.label = 3;
                        if (LanguageSelectionViewModel.access$getEpisodeRepository$p(var5_11).markPointUnlocked(episode.getId(), (Continuation<? super Unit>)this) == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl64
                    }
                    case 3: {
                        user = this.L$4$5f790d9c;
                        var5_11 = this.L$3$5f790d9c;
                        var4_7 = this.L$2;
                        (Episode)this.L$1;
                        (SessionState)this.L$0;
                        ResultKt.throwOnFailure((Object)nextValue$iv);
lbl64:
                        // 2 sources

                        $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(var5_11);
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(it = (LanguageUiState)prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, true, var8_12 = user.getPointKawaii(), false, "\u00a1Cap\u00edtulo desbloqueado!", 524287)))) {
                        }
                        $this$iv = LanguageSelectionViewModel.access$getLog$p(var5_11);
                        $this$iv.getTag();
                        var7_2 = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Info;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\u2705 Punto gastado \u2014 episodio desbloqueado localmente, restante: " + user.getPointKawaii();
                        }
lbl75:
                        // 4 sources

                        var5_11 = this.this$0;
                        v2 = Result.exceptionOrNull-impl((Object)var4_7);
                        if (v2 != null) {
                            var6_10 = v2;
                            error = v2;
                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(var5_11);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(this_$iv$iv = (LanguageUiState)(prevValue$iv = $this$update$iv.getValue()), 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el cap\u00edtulo"), 0x1FFFFF)))) {
                            }
                            $this$iv = LanguageSelectionViewModel.access$getLog$p(var5_11);
                            $this$iv.getTag();
                            severity$iv$iv = (BaseLogger)var2_3;
                            severity$iv$iv = Severity.Error;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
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
    public final void dismissSpendMessage() {
        LanguageUiState languageUiState;
        void var2_2;
        MutableStateFlow<LanguageUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            languageUiState = (LanguageUiState)prevValue$iv;
            LanguageUiState nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x3FFFFF);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)languageUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void observeDesktopDetails(UserListsRepository userLists) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)userLists, (String)"userLists");
        if (this.desktopDetailsObserved) {
            return;
        }
        this.desktopDetailsObserved = true;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (UserListsRepository)var1_1, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private int label;
            private /* synthetic */ LanguageSelectionViewModel this$0;
            private /* synthetic */ UserListsRepository $userLists;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$userLists = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getPreviousEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        v1 = (Episode)v0;
                        previous = v1 != null ? Boxing.boxInt((int)v1.getNumber()) : null;
                        this.L$0 = previous;
                        this.label = 2;
                        v2 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getNextEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                        if (v2 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl25
                    }
                    case 2: {
                        previous = (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl25:
                        // 2 sources

                        v3 = (Episode)v2;
                        next = v3 != null ? Boxing.boxInt((int)v3.getNumber()) : null;
                        $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState)($result = (LanguageUiState)prevValue$iv), 0, previous, next, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFFF9)))) {
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)previous);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)next);
                        this.label = 3;
                        v4 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                        if (v4 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl42
                    }
                    case 3: {
                        next = (Integer)this.L$1;
                        previous = (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl42:
                        // 2 sources

                        v5 = (Episode)v4;
                        if (v5 == null) {
                            return Unit.INSTANCE;
                        }
                        episode = v5;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)previous);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)next);
                        this.L$2 = episode;
                        this.label = 4;
                        v6 = this.$userLists.getProgressForEpisode(episode.getId(), (Continuation<? super WatchProgress>)((Continuation)this));
                        if (v6 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl60
                    }
                    case 4: {
                        episode = (Episode)this.L$2;
                        next = (Integer)this.L$1;
                        previous = (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl60:
                        // 2 sources

                        v7 = (WatchProgress)v6;
                        if (v7 != null) {
                            $result = v7;
                            var6_8 = v7;
                            v8 = !v7.getCompleted() ? $result : null;
                        } else {
                            v8 = null;
                        }
                        saved = v8;
                        $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (LanguageUiState)prevValue$iv;
                            v9 = saved;
                            v10 = saved;
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, v9 != null ? v9.getPositionMs() : 0L, v10 != null ? v10.getDurationMs() : 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFFE7))));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)episode);
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.label = 5;
                        if (FlowKt.collectLatest(this.$userLists.observeProgressForAnime(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<WatchProgress, Continuation<? super Unit>, Object>(episode, this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ Episode $episode;
                            private /* synthetic */ LanguageSelectionViewModel this$0;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$episode = var1_1;
                                this.this$0 = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                Object object;
                                Object object2;
                                LanguageUiState languageUiState;
                                LanguageUiState nextValue$iv;
                                Object object3;
                                void var3_3;
                                void progress;
                                WatchProgress watchProgress = (WatchProgress)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                void v0 = progress;
                                if (!(v0 != null ? v0.getEpisodeId() == this.$episode.getId() : false)) {
                                    return Unit.INSTANCE;
                                }
                                void v1 = progress;
                                if (v1 != null) {
                                    $result = v1;
                                    var3_3 = v1;
                                    object3 = !v1.getCompleted() ? $result : null;
                                } else {
                                    object3 = null;
                                }
                                Object usable = object3;
                                MutableStateFlow $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                do {
                                    Object prevValue$iv = $this$update$iv.getValue();
                                    languageUiState = (LanguageUiState)prevValue$iv;
                                    object2 = usable;
                                    object = usable;
                                } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12(languageUiState, 0, null, null, object2 != null ? ((WatchProgress)object2).getPositionMs() : 0L, object != null ? ((WatchProgress)object).getDurationMs() : 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFFE7))));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeDesktopDetails.3 var2_2;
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
                        }), (Continuation)((Continuation)this)) == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl93
                    }
                    case 5: {
                        (WatchProgress)this.L$3;
                        (Episode)this.L$2;
                        (Integer)this.L$1;
                        (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl93:
                        // 2 sources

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
            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                        if (FlowKt.collectLatest(LanguageSelectionViewModel.access$getDownloadRepository$p(this.this$0).getDownloadsByAnime(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0)), (Function2)((Function2)new Function2<List<? extends DownloadedEpisode>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ LanguageSelectionViewModel this$0;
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
                                LanguageUiState nextValue$iv;
                                void $this$mapNotNullTo$iv$iv;
                                void $this$filterTo$iv$iv;
                                void $this$filter$iv;
                                Iterable downloads;
                                List list = (List)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                downloads = downloads;
                                $result = this.this$0;
                                void var4_3 = $this$filter$iv;
                                Iterable<T> destination$iv$iv = new ArrayList<E>();
                                for (T element$iv$iv : $this$filterTo$iv$iv) {
                                    DownloadedEpisode it = (DownloadedEpisode)element$iv$iv;
                                    if (!(it.getEpisodeNumber() == LanguageSelectionViewModel.access$getEpisodeNumber$p((LanguageSelectionViewModel)((Object)$result)) && it.getDownloadStatus() == DownloadStatus.COMPLETED)) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                destination$iv$iv = (List)destination$iv$iv;
                                Iterable<T> iterable = destination$iv$iv;
                                Object destination$iv$iv2 = new ArrayList<E>();
                                $result = $this$mapNotNullTo$iv$iv;
                                Iterator<T> iterator = $result.iterator();
                                while (iterator.hasNext()) {
                                    AnimeLanguage it$iv$iv;
                                    T t = iterator.next();
                                    $result = t;
                                    DownloadedEpisode it = (DownloadedEpisode)t;
                                    if (AnimeLanguage.Companion.fromCode(String.valueOf(it.getLanguage())) == null) continue;
                                    destination$iv$iv2.add(it$iv$iv);
                                }
                                Set languages = CollectionsKt.toSet((Iterable)((List)destination$iv$iv2));
                                MutableStateFlow $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet((Object)iterable, (Object)(nextValue$iv = LanguageUiState.copy$default$ab4e12((LanguageUiState)(destination$iv$iv2 = (LanguageUiState)(prevValue$iv = $this$update$iv.getValue())), 0, null, null, 0L, 0L, languages, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFFDF)))) {
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeDesktopDetails.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<DownloadedEpisode> p1, Continuation<? super Unit> p2) {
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

    public static final /* synthetic */ GetAnimeByIdUseCase access$getGetAnimeById$p(LanguageSelectionViewModel $this) {
        return $this.getAnimeById;
    }

    public static final /* synthetic */ int access$getAnimeId$p(LanguageSelectionViewModel $this) {
        return $this.animeId;
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(LanguageSelectionViewModel $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ PremiumEntitlementAuthorizer access$getPremiumEntitlement$p(LanguageSelectionViewModel $this) {
        return $this.premiumEntitlement;
    }

    public static final /* synthetic */ EpisodeRepository access$getEpisodeRepository$p(LanguageSelectionViewModel $this) {
        return $this.episodeRepository;
    }

    public static final /* synthetic */ int access$getEpisodeNumber$p(LanguageSelectionViewModel $this) {
        return $this.episodeNumber;
    }

    public static final /* synthetic */ GetAvailableLanguagesByAnimeNumberUseCase access$getGetLanguages$p(LanguageSelectionViewModel $this) {
        return $this.getLanguages;
    }

    public static final /* synthetic */ AppSettingsRepository access$getAppSettingsRepository$p(LanguageSelectionViewModel $this) {
        return $this.appSettingsRepository;
    }

    public static final /* synthetic */ Logger access$getLog$p(LanguageSelectionViewModel $this) {
        return $this.log;
    }

    public static final /* synthetic */ IsEpisodeDownloadedUseCase access$isEpisodeDownloaded$p(LanguageSelectionViewModel $this) {
        return $this.isEpisodeDownloaded;
    }

    public static final /* synthetic */ CanDownloadMoreUseCase access$getCanDownloadMore$p(LanguageSelectionViewModel $this) {
        return $this.canDownloadMore;
    }

    public static final /* synthetic */ QueueDownloadUseCase access$getQueueDownload$p(LanguageSelectionViewModel $this) {
        return $this.queueDownload;
    }

    public static final /* synthetic */ boolean access$canSpendPointsNow(LanguageSelectionViewModel $this) {
        return $this.canSpendPointsNow();
    }

    public static final /* synthetic */ AuthRepository access$getAuthRepository$p(LanguageSelectionViewModel $this) {
        return $this.authRepository;
    }

    public static final /* synthetic */ DownloadRepository access$getDownloadRepository$p(LanguageSelectionViewModel $this) {
        return $this.downloadRepository;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\bI\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b \u0010!J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010%J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010%J\t\u0010C\u001a\u00020\u0007H\u00c6\u0003J\t\u0010D\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\t\u0010F\u001a\u00020\rH\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010J\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010M\u001a\u00020\rH\u00c6\u0003J\t\u0010N\u001a\u00020\rH\u00c6\u0003J\t\u0010O\u001a\u00020\rH\u00c6\u0003J\t\u0010P\u001a\u00020\rH\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010R\u001a\u00020\rH\u00c6\u0003J\t\u0010S\u001a\u00020\rH\u00c6\u0003J\t\u0010T\u001a\u00020\u0003H\u00c6\u0003J\t\u0010U\u001a\u00020\rH\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u0090\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001\u00a2\u0006\u0002\u0010XJ\u0014\u0010Y\u001a\u00020\r2\b\u0010Z\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010[\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\\\u001a\u00020\u000fH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0016\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010-R\u0011\u0010\u0017\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010-R\u0011\u0010\u0018\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010-R\u0011\u0010\u0019\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010-R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u001b\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0011\u0010\u001c\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u001d\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010#R\u0011\u0010\u001e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010-R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010<\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b=\u0010-R\u0011\u0010>\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b?\u0010-\u00ca\u0001\f\b^\u0012\b\b_\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006]"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "", "animeId", "", "previousEpisode", "nextEpisode", "resumePositionMs", "", "resumeDurationMs", "downloadedLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "isLoading", "", "animeName", "", "animePoster", "animeBanner", "episodeNumber", "availableLanguages", "", "preferredLanguage", "isPremium", "isPremiumAccount", "isSessionLoading", "isChristmasGiftActive", "downloadMessage", "adRewarded", "pointUnlocked", "pointKawaii", "isSpendingPoint", "spendMessage", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;JJLjava/util/Set;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZZLjava/lang/String;ZZIZLjava/lang/String;)V", "getAnimeId", "()I", "getPreviousEpisode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextEpisode", "getResumePositionMs", "()J", "getResumeDurationMs", "getDownloadedLanguages", "()Ljava/util/Set;", "()Z", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "getEpisodeNumber", "getAvailableLanguages", "()Ljava/util/List;", "getPreferredLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getDownloadMessage", "getAdRewarded", "getPointUnlocked", "getPointKawaii", "getSpendMessage", "canPlayWithoutPoints", "getCanPlayWithoutPoints", "canSpendPoints", "getCanSpendPoints", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;JJLjava/util/Set;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZZLjava/lang/String;ZZIZLjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class LanguageUiState {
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
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        private LanguageUiState(int animeId, Integer previousEpisode, Integer nextEpisode, long resumePositionMs, long resumeDurationMs, Set<? extends AnimeLanguage> downloadedLanguages, boolean isLoading, String animeName, String animePoster, String animeBanner, int episodeNumber, List<? extends AnimeLanguage> availableLanguages, AnimeLanguage preferredLanguage, boolean isPremium2, boolean isPremiumAccount, boolean isSessionLoading, boolean isChristmasGiftActive, String downloadMessage, boolean adRewarded, boolean pointUnlocked, int pointKawaii, boolean isSpendingPoint, String spendMessage) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(downloadedLanguages, (String)"downloadedLanguages");
            Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
            this.animeId = var1_1;
            this.previousEpisode = var2_2;
            this.nextEpisode = var3_3;
            this.resumePositionMs = resumePositionMs;
            this.resumeDurationMs = resumeDurationMs;
            this.downloadedLanguages = downloadedLanguages;
            this.isLoading = isLoading;
            this.animeName = animeName;
            this.animePoster = animePoster;
            this.animeBanner = animeBanner;
            this.episodeNumber = episodeNumber;
            this.availableLanguages = availableLanguages;
            this.preferredLanguage = preferredLanguage;
            this.isPremium = isPremium2;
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

        public /* synthetic */ LanguageUiState(int n, Integer n2, Integer n3, long l, long l2, Set set, boolean bl, String string2, String string3, String string4, int n4, List list, AnimeLanguage animeLanguage, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string5, boolean bl6, boolean bl7, int n5, boolean bl8, String string6, int n6) {
            if ((n6 & 1) != 0) {
                n = 0;
            }
            if ((n6 & 0x20) != 0) {
                set = SetsKt.emptySet();
            }
            if ((n6 & 0x40) != 0) {
                bl = true;
            }
            if ((n6 & 0x400) != 0) {
                n4 = 0;
            }
            if ((n6 & 0x800) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((n6 & 0x4000) != 0) {
                bl3 = false;
            }
            if ((n6 & 0x8000) != 0) {
                bl4 = false;
            }
            if ((n6 & 0x10000) != 0) {
                bl5 = false;
            }
            this(n, null, null, 0L, 0L, set, bl, null, null, null, n4, list, null, false, bl3, bl4, bl5, null, false, false, 0, false, null);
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
            return !this.isSessionLoading && !this.isPremiumAccount && !this.isPremium && !this.isChristmasGiftActive;
        }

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

        /*
         * WARNING - void declaration
         */
        private static LanguageUiState copy(int animeId, Integer previousEpisode, Integer nextEpisode, long resumePositionMs, long resumeDurationMs, Set<? extends AnimeLanguage> downloadedLanguages, boolean isLoading, String animeName, String animePoster, String animeBanner, int episodeNumber, List<? extends AnimeLanguage> availableLanguages, AnimeLanguage preferredLanguage, boolean isPremium2, boolean isPremiumAccount, boolean isSessionLoading, boolean isChristmasGiftActive, String downloadMessage, boolean adRewarded, boolean pointUnlocked, int pointKawaii, boolean isSpendingPoint, String spendMessage) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter(downloadedLanguages, (String)"downloadedLanguages");
            Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
            return new LanguageUiState(n, (Integer)var1_1, (Integer)var2_2, (long)var3_3, resumeDurationMs, downloadedLanguages, isLoading, animeName, animePoster, animeBanner, episodeNumber, availableLanguages, preferredLanguage, isPremium2, isPremiumAccount, isSessionLoading, isChristmasGiftActive, downloadMessage, adRewarded, pointUnlocked, pointKawaii, isSpendingPoint, spendMessage);
        }

        /*
         * WARNING - void declaration
         */
        public static /* synthetic */ LanguageUiState copy$default$ab4e12(LanguageUiState languageUiState, int n, Integer n2, Integer object, long l, long l2, Set set, boolean bl, String object2, String string2, String string3, int n3, List list, AnimeLanguage object3, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string4, boolean bl6, boolean bl7, int n4, boolean bl8, String string5, int n5) {
            String string6;
            boolean bl9;
            int n6;
            boolean bl10;
            boolean bl11;
            String string7;
            boolean bl12;
            boolean bl13;
            void var26_35;
            if ((var26_35 & 1) != 0) {
                n = languageUiState.animeId;
            }
            if ((var26_35 & 2) != 0) {
                n2 = languageUiState.previousEpisode;
            }
            if ((var26_35 & 4) != 0) {
                object = languageUiState.nextEpisode;
            }
            if ((var26_35 & 8) != 0) {
                l = languageUiState.resumePositionMs;
            }
            if ((var26_35 & 0x10) != 0) {
                l2 = languageUiState.resumeDurationMs;
            }
            if ((var26_35 & 0x20) != 0) {
                set = languageUiState.downloadedLanguages;
            }
            if ((var26_35 & 0x40) != 0) {
                bl = languageUiState.isLoading;
            }
            if ((var26_35 & 0x80) != 0) {
                object2 = languageUiState.animeName;
            }
            if ((var26_35 & 0x100) != 0) {
                string2 = languageUiState.animePoster;
            }
            if ((var26_35 & 0x200) != 0) {
                string3 = languageUiState.animeBanner;
            }
            if ((var26_35 & 0x400) != 0) {
                n3 = languageUiState.episodeNumber;
            }
            if ((var26_35 & 0x800) != 0) {
                list = languageUiState.availableLanguages;
            }
            if ((var26_35 & 0x1000) != 0) {
                object3 = languageUiState.preferredLanguage;
            }
            if ((var26_35 & 0x2000) != 0) {
                bl2 = languageUiState.isPremium;
            }
            if ((var26_35 & 0x4000) != 0) {
                bl3 = languageUiState.isPremiumAccount;
            }
            if ((var26_35 & 0x8000) != 0) {
                bl13 = languageUiState.isSessionLoading;
            }
            if ((var26_35 & 0x10000) != 0) {
                bl12 = languageUiState.isChristmasGiftActive;
            }
            if ((var26_35 & 0x20000) != 0) {
                string7 = languageUiState.downloadMessage;
            }
            if ((var26_35 & 0x40000) != 0) {
                bl11 = languageUiState.adRewarded;
            }
            if ((var26_35 & 0x80000) != 0) {
                bl10 = languageUiState.pointUnlocked;
            }
            if ((var26_35 & 0x100000) != 0) {
                n6 = languageUiState.pointKawaii;
            }
            if ((var26_35 & 0x200000) != 0) {
                bl9 = languageUiState.isSpendingPoint;
            }
            if ((var26_35 & 0x400000) != 0) {
                string6 = languageUiState.spendMessage;
            }
            Integer n7 = n2;
            Set<AnimeLanguage> set2 = object;
            String string8 = object2;
            int n8 = n3;
            Object object4 = object3;
            boolean bl14 = bl2;
            boolean bl15 = bl3;
            boolean bl16 = bl12;
            String string9 = string7;
            string7 = string6;
            bl12 = bl9;
            int n9 = n6;
            bl3 = bl10;
            bl2 = bl11;
            object3 = string9;
            boolean bl132 = bl16;
            n3 = bl13 ? 1 : 0;
            boolean bl142 = bl15;
            boolean bl152 = bl14;
            object2 = object4;
            List<AnimeLanguage> list2 = list;
            int n92 = n8;
            String string10 = string3;
            String string92 = string2;
            String string11 = string8;
            boolean bl162 = bl;
            object = set;
            long l3 = l2;
            long l4 = l;
            n2 = set2;
            Integer n10 = n7;
            int n11 = n;
            Intrinsics.checkNotNullParameter(object, (String)"downloadedLanguages");
            Intrinsics.checkNotNullParameter(list2, (String)"availableLanguages");
            return new LanguageUiState(n11, n10, (Integer)n2, l4, l3, object, bl162, string11, string92, string10, n92, list2, (AnimeLanguage)((Object)object2), bl152, bl142, n3 != 0, bl132, (String)object3, bl2, bl3, n9, bl12, string7);
        }

        public final String toString() {
            return "LanguageUiState(animeId=" + this.animeId + ", previousEpisode=" + this.previousEpisode + ", nextEpisode=" + this.nextEpisode + ", resumePositionMs=" + this.resumePositionMs + ", resumeDurationMs=" + this.resumeDurationMs + ", downloadedLanguages=" + this.downloadedLanguages + ", isLoading=" + this.isLoading + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", animeBanner=" + this.animeBanner + ", episodeNumber=" + this.episodeNumber + ", availableLanguages=" + this.availableLanguages + ", preferredLanguage=" + this.preferredLanguage + ", isPremium=" + this.isPremium + ", isPremiumAccount=" + this.isPremiumAccount + ", isSessionLoading=" + this.isSessionLoading + ", isChristmasGiftActive=" + this.isChristmasGiftActive + ", downloadMessage=" + this.downloadMessage + ", adRewarded=" + this.adRewarded + ", pointUnlocked=" + this.pointUnlocked + ", pointKawaii=" + this.pointKawaii + ", isSpendingPoint=" + this.isSpendingPoint + ", spendMessage=" + this.spendMessage + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.animeId);
            n = n * 31 + (this.previousEpisode == null ? 0 : ((Object)this.previousEpisode).hashCode());
            n = n * 31 + (this.nextEpisode == null ? 0 : ((Object)this.nextEpisode).hashCode());
            n = n * 31 + Long.hashCode(this.resumePositionMs);
            n = n * 31 + Long.hashCode(this.resumeDurationMs);
            n = n * 31 + ((Object)this.downloadedLanguages).hashCode();
            n = n * 31 + Boolean.hashCode(this.isLoading);
            n = n * 31 + (this.animeName == null ? 0 : this.animeName.hashCode());
            n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
            n = n * 31 + (this.animeBanner == null ? 0 : this.animeBanner.hashCode());
            n = n * 31 + Integer.hashCode(this.episodeNumber);
            n = n * 31 + ((Object)this.availableLanguages).hashCode();
            n = n * 31 + (this.preferredLanguage == null ? 0 : this.preferredLanguage.hashCode());
            n = n * 31 + Boolean.hashCode(this.isPremium);
            n = n * 31 + Boolean.hashCode(this.isPremiumAccount);
            n = n * 31 + Boolean.hashCode(this.isSessionLoading);
            n = n * 31 + Boolean.hashCode(this.isChristmasGiftActive);
            n = n * 31 + (this.downloadMessage == null ? 0 : this.downloadMessage.hashCode());
            n = n * 31 + Boolean.hashCode(this.adRewarded);
            n = n * 31 + Boolean.hashCode(this.pointUnlocked);
            n = n * 31 + Integer.hashCode(this.pointKawaii);
            n = n * 31 + Boolean.hashCode(this.isSpendingPoint);
            n = n * 31 + (this.spendMessage == null ? 0 : this.spendMessage.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            LanguageUiState languageUiState;
            if (this == other) {
                return true;
            }
            if (!(other instanceof LanguageUiState)) {
                return false;
            }
            languageUiState = languageUiState;
            if (this.animeId != languageUiState.animeId) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.previousEpisode, (Object)languageUiState.previousEpisode)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.nextEpisode, (Object)languageUiState.nextEpisode)) {
                return false;
            }
            if (this.resumePositionMs != languageUiState.resumePositionMs) {
                return false;
            }
            if (this.resumeDurationMs != languageUiState.resumeDurationMs) {
                return false;
            }
            if (!Intrinsics.areEqual(this.downloadedLanguages, languageUiState.downloadedLanguages)) {
                return false;
            }
            if (this.isLoading != languageUiState.isLoading) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animeName, (Object)languageUiState.animeName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animePoster, (Object)languageUiState.animePoster)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animeBanner, (Object)languageUiState.animeBanner)) {
                return false;
            }
            if (this.episodeNumber != languageUiState.episodeNumber) {
                return false;
            }
            if (!Intrinsics.areEqual(this.availableLanguages, languageUiState.availableLanguages)) {
                return false;
            }
            if (this.preferredLanguage != languageUiState.preferredLanguage) {
                return false;
            }
            if (this.isPremium != languageUiState.isPremium) {
                return false;
            }
            if (this.isPremiumAccount != languageUiState.isPremiumAccount) {
                return false;
            }
            if (this.isSessionLoading != languageUiState.isSessionLoading) {
                return false;
            }
            if (this.isChristmasGiftActive != languageUiState.isChristmasGiftActive) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.downloadMessage, (Object)languageUiState.downloadMessage)) {
                return false;
            }
            if (this.adRewarded != languageUiState.adRewarded) {
                return false;
            }
            if (this.pointUnlocked != languageUiState.pointUnlocked) {
                return false;
            }
            if (this.pointKawaii != languageUiState.pointKawaii) {
                return false;
            }
            if (this.isSpendingPoint != languageUiState.isSpendingPoint) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.spendMessage, (Object)languageUiState.spendMessage);
        }

        public LanguageUiState() {
            this(0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, null, false, false, 0, false, null, 0x7FFFFF);
        }
    }
}

