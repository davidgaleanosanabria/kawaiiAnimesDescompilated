package com.darkdeveloper.kawaiianimes.di;

import androidx.datastore.core.DataStore;
import app.cash.sqldelight.db.SqlDriver;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseFactoryKt;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.data.remote.logging.SafeNetworkLogger;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimeByIdUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimesByGenreUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCalendarUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCastellanoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLanguagesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLanguagesForAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLatinoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMostViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMoviesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetNewAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecentAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecommendationsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRelatedAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.ObserveAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.ObserveRecommendationCandidatesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SearchAdvancedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SearchAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SearchWithFiltersUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SetViewsAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.LoginUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.LogoutUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.ObserveAuthStateUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RegisterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RequestPasswordCodeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RestorePasswordUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.UpdateProfileUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.CanDownloadMoreUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.DeleteDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.GetTotalDownloadedBytesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.IsEpisodeDownloadedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveActiveDownloadsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveAllDownloadsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveCompletedDownloadsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveDownloadsByAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.PauseDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.QueueDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ResumeDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.StartDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetEpisodeWithAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetEpisodesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.episode.GetRecentEpisodesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.BuildPlayerUrlUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetAvailableLanguagesByAnimeNumberUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetEpisodeLanguagesForAnimeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetPlayersForEpisodeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetServersForPlayerUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.player.GetServersUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.BulkSyncUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.ObserveSyncStateUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.SyncCatalogUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.AddToSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ClearSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.DeleteAnimeProgressUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.DeleteEpisodeProgressUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.GetKeepWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.HasAnyLocalListsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsFavoriteUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsViewUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsWatchLaterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.IsWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.MarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.MigrateGuestDataUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.NeedsReverseSyncUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveAppSettingsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveFavoritesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveViewedEpisodesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveViewsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.RefreshUserListsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.RemoveFromSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.SyncUserListsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleFavoriteUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleViewUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchLaterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchingUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UnmarkEpisodeViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UpdateAutoPlayUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UpdateProgressUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.UploadLocalProgressUseCase;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.HttpCallValidatorConfig;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.LoggingConfig;
import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.http.ContentType;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.dsl.OptionDSLKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.DefinitionBindingKt;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: SharedModules.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0003\"\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"networkModule", "Lorg/koin/core/module/Module;", "getNetworkModule", "()Lorg/koin/core/module/Module;", "databaseModule", "getDatabaseModule", "repositoryModule", "getRepositoryModule", "useCaseModule", "getUseCaseModule", "viewModelModule", "getViewModelModule", "sharedModules", "", "getSharedModules", "()Ljava/util/List;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSharedModules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 7 SingleOf.kt\norg/koin/core/module/dsl/SingleOfKt\n+ 8 FactoryOf.kt\norg/koin/core/module/dsl/FactoryOfKt\n+ 9 ViewModelOf.kt\norg/koin/core/module/dsl/ViewModelOfKt\n+ 10 ModuleExt.kt\norg/koin/core/module/dsl/ModuleExtKt\n*L\n1#1,556:1\n149#2,5:557\n149#2,5:562\n149#2,5:567\n149#2,5:572\n149#2,5:577\n149#2,5:774\n149#2,5:779\n149#2,5:784\n149#2,5:885\n149#2,5:890\n149#2,5:895\n149#2,5:904\n149#2,5:909\n149#2,5:914\n149#2,5:919\n149#2,5:924\n149#2,5:929\n149#2,5:4330\n149#2,5:4335\n149#2,5:4340\n149#2,5:4345\n149#2,5:4350\n105#3,6:582\n111#3,5:609\n105#3,6:614\n111#3,5:641\n105#3,6:646\n111#3,5:673\n105#3,6:678\n111#3,5:705\n105#3,6:710\n111#3,5:737\n105#3,6:742\n111#3,5:769\n105#3,6:789\n111#3,5:816\n105#3,6:821\n111#3,5:848\n105#3,6:853\n111#3,5:880\n105#3,6:934\n111#3,5:961\n105#3,6:970\n111#3,5:997\n105#3,6:1006\n111#3,5:1033\n105#3,6:1042\n111#3,5:1069\n105#3,6:1074\n111#3,5:1101\n105#3,6:1110\n111#3,5:1137\n105#3,6:1146\n111#3,5:1173\n105#3,6:1178\n111#3,5:1205\n105#3,6:1210\n111#3,5:1237\n105#3,6:1242\n111#3,5:1269\n105#3,6:1274\n111#3,5:1301\n105#3,6:1310\n111#3,5:1337\n105#3,6:1346\n111#3,5:1373\n105#3,6:1382\n111#3,5:1409\n149#3,14:1418\n163#3,2:1448\n149#3,14:1454\n163#3,2:1484\n149#3,14:1490\n163#3,2:1520\n149#3,14:1526\n163#3,2:1556\n149#3,14:1562\n163#3,2:1592\n149#3,14:1598\n163#3,2:1628\n149#3,14:1634\n163#3,2:1664\n149#3,14:1670\n163#3,2:1700\n149#3,14:1706\n163#3,2:1736\n149#3,14:1742\n163#3,2:1772\n149#3,14:1778\n163#3,2:1808\n149#3,14:1814\n163#3,2:1844\n149#3,14:1850\n163#3,2:1880\n149#3,14:1886\n163#3,2:1916\n149#3,14:1922\n163#3,2:1952\n149#3,14:1958\n163#3,2:1988\n149#3,14:1994\n163#3,2:2024\n149#3,14:2030\n163#3,2:2060\n149#3,14:2066\n163#3,2:2096\n149#3,14:2102\n163#3,2:2132\n149#3,14:2138\n163#3,2:2168\n149#3,14:2174\n163#3,2:2204\n149#3,14:2210\n163#3,2:2240\n149#3,14:2246\n163#3,2:2276\n149#3,14:2282\n163#3,2:2312\n149#3,14:2318\n163#3,2:2348\n149#3,14:2354\n163#3,2:2384\n149#3,14:2390\n163#3,2:2420\n149#3,14:2426\n163#3,2:2456\n149#3,14:2462\n163#3,2:2492\n149#3,14:2498\n163#3,2:2528\n149#3,14:2534\n163#3,2:2564\n149#3,14:2570\n163#3,2:2600\n149#3,14:2606\n163#3,2:2636\n149#3,14:2642\n163#3,2:2672\n149#3,14:2678\n163#3,2:2708\n149#3,14:2714\n163#3,2:2744\n149#3,14:2750\n163#3,2:2780\n149#3,14:2786\n163#3,2:2816\n149#3,14:2822\n163#3,2:2852\n149#3,14:2858\n163#3,2:2888\n149#3,14:2894\n163#3,2:2924\n149#3,14:2930\n163#3,2:2960\n149#3,14:2966\n163#3,2:2996\n149#3,14:3002\n163#3,2:3032\n149#3,14:3038\n163#3,2:3068\n149#3,14:3074\n163#3,2:3104\n149#3,14:3110\n163#3,2:3140\n149#3,14:3146\n163#3,2:3176\n149#3,14:3182\n163#3,2:3212\n149#3,14:3218\n163#3,2:3248\n149#3,14:3254\n163#3,2:3284\n149#3,14:3290\n163#3,2:3320\n149#3,14:3326\n163#3,2:3356\n149#3,14:3362\n163#3,2:3392\n149#3,14:3398\n163#3,2:3428\n149#3,14:3434\n163#3,2:3464\n149#3,14:3470\n163#3,2:3500\n149#3,14:3506\n163#3,2:3536\n149#3,14:3542\n163#3,2:3572\n149#3,14:3578\n163#3,2:3608\n149#3,14:3614\n163#3,2:3644\n149#3,14:3650\n163#3,2:3680\n149#3,14:3686\n163#3,2:3716\n149#3,14:3722\n163#3,2:3752\n149#3,14:3758\n163#3,2:3788\n149#3,14:3794\n163#3,2:3824\n149#3,14:3830\n163#3,2:3860\n149#3,14:3866\n163#3,2:3896\n149#3,14:3902\n163#3,2:3932\n149#3,14:3938\n163#3,2:3968\n149#3,14:3974\n163#3,2:4004\n149#3,14:4010\n163#3,2:4040\n149#3,14:4046\n163#3,2:4076\n149#3,14:4082\n163#3,2:4112\n149#3,14:4118\n163#3,2:4148\n149#3,14:4154\n163#3,2:4184\n149#3,14:4190\n163#3,2:4220\n149#3,14:4226\n163#3,2:4256\n149#3,14:4262\n163#3,2:4292\n149#3,14:4298\n163#3,2:4328\n153#3,10:4364\n163#3,2:4390\n153#3,10:4401\n163#3,2:4427\n153#3,10:4438\n163#3,2:4464\n153#3,10:4475\n163#3,2:4501\n153#3,10:4512\n163#3,2:4538\n153#3,10:4549\n163#3,2:4575\n153#3,10:4586\n163#3,2:4612\n153#3,10:4623\n163#3,2:4649\n105#3,6:4651\n111#3,5:4678\n105#3,6:4683\n111#3,5:4710\n153#3,10:4724\n163#3,2:4750\n153#3,10:4761\n163#3,2:4787\n153#3,10:4798\n163#3,2:4824\n153#3,10:4835\n163#3,2:4861\n153#3,10:4872\n163#3,2:4898\n105#3,6:4900\n111#3,5:4927\n153#3,10:4941\n163#3,2:4967\n153#3,10:4978\n163#3,2:5004\n153#3,10:5011\n163#3,2:5037\n214#4,6:588\n220#4:608\n214#4,6:620\n220#4:640\n214#4,6:652\n220#4:672\n214#4,6:684\n220#4:704\n214#4,6:716\n220#4:736\n214#4,6:748\n220#4:768\n214#4,6:795\n220#4:815\n214#4,6:827\n220#4:847\n214#4,6:859\n220#4:879\n214#4,6:940\n220#4:960\n214#4,6:976\n220#4:996\n214#4,6:1012\n220#4:1032\n214#4,6:1048\n220#4:1068\n214#4,6:1080\n220#4:1100\n214#4,6:1116\n220#4:1136\n214#4,6:1152\n220#4:1172\n214#4,6:1184\n220#4:1204\n214#4,6:1216\n220#4:1236\n214#4,6:1248\n220#4:1268\n214#4,6:1280\n220#4:1300\n214#4,6:1316\n220#4:1336\n214#4,6:1352\n220#4:1372\n214#4,6:1388\n220#4:1408\n229#4:1432\n230#4:1447\n229#4:1468\n230#4:1483\n229#4:1504\n230#4:1519\n229#4:1540\n230#4:1555\n229#4:1576\n230#4:1591\n229#4:1612\n230#4:1627\n229#4:1648\n230#4:1663\n229#4:1684\n230#4:1699\n229#4:1720\n230#4:1735\n229#4:1756\n230#4:1771\n229#4:1792\n230#4:1807\n229#4:1828\n230#4:1843\n229#4:1864\n230#4:1879\n229#4:1900\n230#4:1915\n229#4:1936\n230#4:1951\n229#4:1972\n230#4:1987\n229#4:2008\n230#4:2023\n229#4:2044\n230#4:2059\n229#4:2080\n230#4:2095\n229#4:2116\n230#4:2131\n229#4:2152\n230#4:2167\n229#4:2188\n230#4:2203\n229#4:2224\n230#4:2239\n229#4:2260\n230#4:2275\n229#4:2296\n230#4:2311\n229#4:2332\n230#4:2347\n229#4:2368\n230#4:2383\n229#4:2404\n230#4:2419\n229#4:2440\n230#4:2455\n229#4:2476\n230#4:2491\n229#4:2512\n230#4:2527\n229#4:2548\n230#4:2563\n229#4:2584\n230#4:2599\n229#4:2620\n230#4:2635\n229#4:2656\n230#4:2671\n229#4:2692\n230#4:2707\n229#4:2728\n230#4:2743\n229#4:2764\n230#4:2779\n229#4:2800\n230#4:2815\n229#4:2836\n230#4:2851\n229#4:2872\n230#4:2887\n229#4:2908\n230#4:2923\n229#4:2944\n230#4:2959\n229#4:2980\n230#4:2995\n229#4:3016\n230#4:3031\n229#4:3052\n230#4:3067\n229#4:3088\n230#4:3103\n229#4:3124\n230#4:3139\n229#4:3160\n230#4:3175\n229#4:3196\n230#4:3211\n229#4:3232\n230#4:3247\n229#4:3268\n230#4:3283\n229#4:3304\n230#4:3319\n229#4:3340\n230#4:3355\n229#4:3376\n230#4:3391\n229#4:3412\n230#4:3427\n229#4:3448\n230#4:3463\n229#4:3484\n230#4:3499\n229#4:3520\n230#4:3535\n229#4:3556\n230#4:3571\n229#4:3592\n230#4:3607\n229#4:3628\n230#4:3643\n229#4:3664\n230#4:3679\n229#4:3700\n230#4:3715\n229#4:3736\n230#4:3751\n229#4:3772\n230#4:3787\n229#4:3808\n230#4:3823\n229#4:3844\n230#4:3859\n229#4:3880\n230#4:3895\n229#4:3916\n230#4:3931\n229#4:3952\n230#4:3967\n229#4:3988\n230#4:4003\n229#4:4024\n230#4:4039\n229#4:4060\n230#4:4075\n229#4:4096\n230#4:4111\n229#4:4132\n230#4:4147\n229#4:4168\n230#4:4183\n229#4:4204\n230#4:4219\n229#4:4240\n230#4:4255\n229#4:4276\n230#4:4291\n229#4:4312\n230#4:4327\n229#4:4374\n230#4:4389\n229#4:4411\n230#4:4426\n229#4:4448\n230#4:4463\n229#4:4485\n230#4:4500\n229#4:4522\n230#4:4537\n229#4:4559\n230#4:4574\n229#4:4596\n230#4:4611\n229#4:4633\n230#4:4648\n214#4,6:4657\n220#4:4677\n214#4,6:4689\n220#4:4709\n229#4:4734\n230#4:4749\n229#4:4771\n230#4:4786\n229#4:4808\n230#4:4823\n229#4:4845\n230#4:4860\n229#4:4882\n230#4:4897\n214#4,6:4906\n220#4:4926\n229#4:4951\n230#4:4966\n229#4:4988\n230#4:5003\n229#4:5021\n230#4:5036\n150#5,14:594\n150#5,14:626\n150#5,14:658\n150#5,14:690\n150#5,14:722\n150#5,14:754\n150#5,14:801\n150#5,14:833\n150#5,14:865\n150#5,14:946\n150#5,14:982\n150#5,14:1018\n150#5,14:1054\n150#5,14:1086\n150#5,14:1122\n150#5,14:1158\n150#5,14:1190\n150#5,14:1222\n150#5,14:1254\n150#5,14:1286\n150#5,14:1322\n150#5,14:1358\n150#5,14:1394\n150#5,14:1433\n150#5,14:1469\n150#5,14:1505\n150#5,14:1541\n150#5,14:1577\n150#5,14:1613\n150#5,14:1649\n150#5,14:1685\n150#5,14:1721\n150#5,14:1757\n150#5,14:1793\n150#5,14:1829\n150#5,14:1865\n150#5,14:1901\n150#5,14:1937\n150#5,14:1973\n150#5,14:2009\n150#5,14:2045\n150#5,14:2081\n150#5,14:2117\n150#5,14:2153\n150#5,14:2189\n150#5,14:2225\n150#5,14:2261\n150#5,14:2297\n150#5,14:2333\n150#5,14:2369\n150#5,14:2405\n150#5,14:2441\n150#5,14:2477\n150#5,14:2513\n150#5,14:2549\n150#5,14:2585\n150#5,14:2621\n150#5,14:2657\n150#5,14:2693\n150#5,14:2729\n150#5,14:2765\n150#5,14:2801\n150#5,14:2837\n150#5,14:2873\n150#5,14:2909\n150#5,14:2945\n150#5,14:2981\n150#5,14:3017\n150#5,14:3053\n150#5,14:3089\n150#5,14:3125\n150#5,14:3161\n150#5,14:3197\n150#5,14:3233\n150#5,14:3269\n150#5,14:3305\n150#5,14:3341\n150#5,14:3377\n150#5,14:3413\n150#5,14:3449\n150#5,14:3485\n150#5,14:3521\n150#5,14:3557\n150#5,14:3593\n150#5,14:3629\n150#5,14:3665\n150#5,14:3701\n150#5,14:3737\n150#5,14:3773\n150#5,14:3809\n150#5,14:3845\n150#5,14:3881\n150#5,14:3917\n150#5,14:3953\n150#5,14:3989\n150#5,14:4025\n150#5,14:4061\n150#5,14:4097\n150#5,14:4133\n150#5,14:4169\n150#5,14:4205\n150#5,14:4241\n150#5,14:4277\n150#5,14:4313\n150#5,14:4375\n150#5,14:4412\n150#5,14:4449\n150#5,14:4486\n150#5,14:4523\n150#5,14:4560\n150#5,14:4597\n150#5,14:4634\n150#5,14:4663\n150#5,14:4695\n150#5,14:4735\n150#5,14:4772\n150#5,14:4809\n150#5,14:4846\n150#5,14:4883\n150#5,14:4912\n150#5,14:4952\n150#5,14:4989\n150#5,14:5022\n56#6,4:900\n55#7,4:966\n47#7,4:1002\n63#7,4:1038\n79#7,4:1106\n47#7,4:1142\n95#7,4:1306\n55#7,4:1342\n47#7,4:1378\n47#8,4:1414\n47#8,4:1450\n47#8,4:1486\n47#8,4:1522\n47#8,4:1558\n47#8,4:1594\n47#8,4:1630\n47#8,4:1666\n47#8,4:1702\n47#8,4:1738\n47#8,4:1774\n47#8,4:1810\n47#8,4:1846\n47#8,4:1882\n47#8,4:1918\n47#8,4:1954\n47#8,4:1990\n47#8,4:2026\n47#8,4:2062\n47#8,4:2098\n47#8,4:2134\n47#8,4:2170\n47#8,4:2206\n47#8,4:2242\n47#8,4:2278\n47#8,4:2314\n47#8,4:2350\n47#8,4:2386\n47#8,4:2422\n47#8,4:2458\n47#8,4:2494\n47#8,4:2530\n47#8,4:2566\n47#8,4:2602\n47#8,4:2638\n47#8,4:2674\n47#8,4:2710\n47#8,4:2746\n47#8,4:2782\n47#8,4:2818\n47#8,4:2854\n47#8,4:2890\n47#8,4:2926\n47#8,4:2962\n47#8,4:2998\n47#8,4:3034\n47#8,4:3070\n47#8,4:3106\n47#8,4:3142\n47#8,4:3178\n47#8,4:3214\n47#8,4:3250\n47#8,4:3286\n47#8,4:3322\n47#8,4:3358\n47#8,4:3394\n47#8,4:3430\n47#8,4:3466\n47#8,4:3502\n47#8,4:3538\n47#8,4:3574\n47#8,4:3610\n47#8,4:3646\n47#8,4:3682\n47#8,4:3718\n47#8,4:3754\n47#8,4:3790\n47#8,4:3826\n47#8,4:3862\n47#8,4:3898\n47#8,4:3934\n47#8,4:3970\n47#8,4:4006\n47#8,4:4042\n47#8,4:4078\n47#8,4:4114\n55#8,4:4150\n55#8,4:4186\n47#8,4:4222\n55#8,4:4258\n47#8,4:4294\n216#9,4:4355\n200#9,4:4392\n104#9,4:4429\n64#9,4:4466\n48#9,4:4503\n88#9,4:4540\n128#9,4:4577\n152#9,4:4614\n184#9,4:4715\n96#9,4:4752\n72#9,4:4789\n56#9,4:4826\n96#9,4:4863\n80#9,4:4932\n56#9,4:4969\n33#10,5:4359\n33#10,5:4396\n33#10,5:4433\n33#10,5:4470\n33#10,5:4507\n33#10,5:4544\n33#10,5:4581\n33#10,5:4618\n33#10,5:4719\n33#10,5:4756\n33#10,5:4793\n33#10,5:4830\n33#10,5:4867\n33#10,5:4936\n33#10,5:4973\n33#10,5:5006\n*S KotlinDebug\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n*L\n195#1:557,5\n196#1:562,5\n212#1:567,5\n334#1:572,5\n335#1:577,5\n340#1:774,5\n341#1:779,5\n342#1:784,5\n349#1:885,5\n358#1:890,5\n359#1:895,5\n381#1:904,5\n382#1:909,5\n383#1:914,5\n384#1:919,5\n400#1:924,5\n404#1:929,5\n529#1:4330,5\n530#1:4335,5\n531#1:4340,5\n540#1:4345,5\n543#1:4350,5\n191#1:582,6\n191#1:609,5\n194#1:614,6\n194#1:641,5\n206#1:646,6\n206#1:673,5\n310#1:678,6\n310#1:705,5\n334#1:710,6\n334#1:737,5\n335#1:742,6\n335#1:769,5\n340#1:789,6\n340#1:816,5\n341#1:821,6\n341#1:848,5\n342#1:853,6\n342#1:880,5\n347#1:934,6\n347#1:961,5\n353#1:970,6\n353#1:997,5\n354#1:1006,6\n354#1:1033,5\n355#1:1042,6\n355#1:1069,5\n356#1:1074,6\n356#1:1101,5\n362#1:1110,6\n362#1:1137,5\n363#1:1146,6\n363#1:1173,5\n366#1:1178,6\n366#1:1205,5\n380#1:1210,6\n380#1:1237,5\n399#1:1242,6\n399#1:1269,5\n404#1:1274,6\n404#1:1301,5\n407#1:1310,6\n407#1:1337,5\n410#1:1346,6\n410#1:1373,5\n413#1:1382,6\n413#1:1409,5\n420#1:1418,14\n420#1:1448,2\n421#1:1454,14\n421#1:1484,2\n422#1:1490,14\n422#1:1520,2\n423#1:1526,14\n423#1:1556,2\n424#1:1562,14\n424#1:1592,2\n425#1:1598,14\n425#1:1628,2\n426#1:1634,14\n426#1:1664,2\n427#1:1670,14\n427#1:1700,2\n428#1:1706,14\n428#1:1736,2\n429#1:1742,14\n429#1:1772,2\n430#1:1778,14\n430#1:1808,2\n431#1:1814,14\n431#1:1844,2\n432#1:1850,14\n432#1:1880,2\n433#1:1886,14\n433#1:1916,2\n434#1:1922,14\n434#1:1952,2\n435#1:1958,14\n435#1:1988,2\n436#1:1994,14\n436#1:2024,2\n437#1:2030,14\n437#1:2060,2\n438#1:2066,14\n438#1:2096,2\n439#1:2102,14\n439#1:2132,2\n442#1:2138,14\n442#1:2168,2\n443#1:2174,14\n443#1:2204,2\n444#1:2210,14\n444#1:2240,2\n447#1:2246,14\n447#1:2276,2\n448#1:2282,14\n448#1:2312,2\n449#1:2318,14\n449#1:2348,2\n450#1:2354,14\n450#1:2384,2\n451#1:2390,14\n451#1:2420,2\n452#1:2426,14\n452#1:2456,2\n455#1:2462,14\n455#1:2492,2\n456#1:2498,14\n456#1:2528,2\n457#1:2534,14\n457#1:2564,2\n458#1:2570,14\n458#1:2600,2\n459#1:2606,14\n459#1:2636,2\n460#1:2642,14\n460#1:2672,2\n461#1:2678,14\n461#1:2708,2\n464#1:2714,14\n464#1:2744,2\n465#1:2750,14\n465#1:2780,2\n466#1:2786,14\n466#1:2816,2\n469#1:2822,14\n469#1:2852,2\n470#1:2858,14\n470#1:2888,2\n471#1:2894,14\n471#1:2924,2\n472#1:2930,14\n472#1:2960,2\n473#1:2966,14\n473#1:2996,2\n474#1:3002,14\n474#1:3032,2\n475#1:3038,14\n475#1:3068,2\n476#1:3074,14\n476#1:3104,2\n477#1:3110,14\n477#1:3140,2\n478#1:3146,14\n478#1:3176,2\n479#1:3182,14\n479#1:3212,2\n480#1:3218,14\n480#1:3248,2\n481#1:3254,14\n481#1:3284,2\n482#1:3290,14\n482#1:3320,2\n483#1:3326,14\n483#1:3356,2\n484#1:3362,14\n484#1:3392,2\n485#1:3398,14\n485#1:3428,2\n486#1:3434,14\n486#1:3464,2\n487#1:3470,14\n487#1:3500,2\n488#1:3506,14\n488#1:3536,2\n489#1:3542,14\n489#1:3572,2\n490#1:3578,14\n490#1:3608,2\n491#1:3614,14\n491#1:3644,2\n492#1:3650,14\n492#1:3680,2\n493#1:3686,14\n493#1:3716,2\n494#1:3722,14\n494#1:3752,2\n495#1:3758,14\n495#1:3788,2\n496#1:3794,14\n496#1:3824,2\n497#1:3830,14\n497#1:3860,2\n498#1:3866,14\n498#1:3896,2\n501#1:3902,14\n501#1:3932,2\n502#1:3938,14\n502#1:3968,2\n503#1:3974,14\n503#1:4004,2\n504#1:4010,14\n504#1:4040,2\n505#1:4046,14\n505#1:4076,2\n506#1:4082,14\n506#1:4112,2\n507#1:4118,14\n507#1:4148,2\n508#1:4154,14\n508#1:4184,2\n509#1:4190,14\n509#1:4220,2\n510#1:4226,14\n510#1:4256,2\n511#1:4262,14\n511#1:4292,2\n512#1:4298,14\n512#1:4328,2\n517#1:4364,10\n517#1:4390,2\n518#1:4401,10\n518#1:4427,2\n519#1:4438,10\n519#1:4464,2\n520#1:4475,10\n520#1:4501,2\n521#1:4512,10\n521#1:4538,2\n522#1:4549,10\n522#1:4575,2\n523#1:4586,10\n523#1:4612,2\n524#1:4623,10\n524#1:4649,2\n527#1:4651,6\n527#1:4678,5\n528#1:4683,6\n528#1:4710,5\n535#1:4724,10\n535#1:4750,2\n536#1:4761,10\n536#1:4787,2\n537#1:4798,10\n537#1:4824,2\n538#1:4835,10\n538#1:4861,2\n539#1:4872,10\n539#1:4898,2\n540#1:4900,6\n540#1:4927,5\n541#1:4941,10\n541#1:4967,2\n542#1:4978,10\n542#1:5004,2\n543#1:5011,10\n543#1:5037,2\n191#1:588,6\n191#1:608\n194#1:620,6\n194#1:640\n206#1:652,6\n206#1:672\n310#1:684,6\n310#1:704\n334#1:716,6\n334#1:736\n335#1:748,6\n335#1:768\n340#1:795,6\n340#1:815\n341#1:827,6\n341#1:847\n342#1:859,6\n342#1:879\n347#1:940,6\n347#1:960\n353#1:976,6\n353#1:996\n354#1:1012,6\n354#1:1032\n355#1:1048,6\n355#1:1068\n356#1:1080,6\n356#1:1100\n362#1:1116,6\n362#1:1136\n363#1:1152,6\n363#1:1172\n366#1:1184,6\n366#1:1204\n380#1:1216,6\n380#1:1236\n399#1:1248,6\n399#1:1268\n404#1:1280,6\n404#1:1300\n407#1:1316,6\n407#1:1336\n410#1:1352,6\n410#1:1372\n413#1:1388,6\n413#1:1408\n420#1:1432\n420#1:1447\n421#1:1468\n421#1:1483\n422#1:1504\n422#1:1519\n423#1:1540\n423#1:1555\n424#1:1576\n424#1:1591\n425#1:1612\n425#1:1627\n426#1:1648\n426#1:1663\n427#1:1684\n427#1:1699\n428#1:1720\n428#1:1735\n429#1:1756\n429#1:1771\n430#1:1792\n430#1:1807\n431#1:1828\n431#1:1843\n432#1:1864\n432#1:1879\n433#1:1900\n433#1:1915\n434#1:1936\n434#1:1951\n435#1:1972\n435#1:1987\n436#1:2008\n436#1:2023\n437#1:2044\n437#1:2059\n438#1:2080\n438#1:2095\n439#1:2116\n439#1:2131\n442#1:2152\n442#1:2167\n443#1:2188\n443#1:2203\n444#1:2224\n444#1:2239\n447#1:2260\n447#1:2275\n448#1:2296\n448#1:2311\n449#1:2332\n449#1:2347\n450#1:2368\n450#1:2383\n451#1:2404\n451#1:2419\n452#1:2440\n452#1:2455\n455#1:2476\n455#1:2491\n456#1:2512\n456#1:2527\n457#1:2548\n457#1:2563\n458#1:2584\n458#1:2599\n459#1:2620\n459#1:2635\n460#1:2656\n460#1:2671\n461#1:2692\n461#1:2707\n464#1:2728\n464#1:2743\n465#1:2764\n465#1:2779\n466#1:2800\n466#1:2815\n469#1:2836\n469#1:2851\n470#1:2872\n470#1:2887\n471#1:2908\n471#1:2923\n472#1:2944\n472#1:2959\n473#1:2980\n473#1:2995\n474#1:3016\n474#1:3031\n475#1:3052\n475#1:3067\n476#1:3088\n476#1:3103\n477#1:3124\n477#1:3139\n478#1:3160\n478#1:3175\n479#1:3196\n479#1:3211\n480#1:3232\n480#1:3247\n481#1:3268\n481#1:3283\n482#1:3304\n482#1:3319\n483#1:3340\n483#1:3355\n484#1:3376\n484#1:3391\n485#1:3412\n485#1:3427\n486#1:3448\n486#1:3463\n487#1:3484\n487#1:3499\n488#1:3520\n488#1:3535\n489#1:3556\n489#1:3571\n490#1:3592\n490#1:3607\n491#1:3628\n491#1:3643\n492#1:3664\n492#1:3679\n493#1:3700\n493#1:3715\n494#1:3736\n494#1:3751\n495#1:3772\n495#1:3787\n496#1:3808\n496#1:3823\n497#1:3844\n497#1:3859\n498#1:3880\n498#1:3895\n501#1:3916\n501#1:3931\n502#1:3952\n502#1:3967\n503#1:3988\n503#1:4003\n504#1:4024\n504#1:4039\n505#1:4060\n505#1:4075\n506#1:4096\n506#1:4111\n507#1:4132\n507#1:4147\n508#1:4168\n508#1:4183\n509#1:4204\n509#1:4219\n510#1:4240\n510#1:4255\n511#1:4276\n511#1:4291\n512#1:4312\n512#1:4327\n517#1:4374\n517#1:4389\n518#1:4411\n518#1:4426\n519#1:4448\n519#1:4463\n520#1:4485\n520#1:4500\n521#1:4522\n521#1:4537\n522#1:4559\n522#1:4574\n523#1:4596\n523#1:4611\n524#1:4633\n524#1:4648\n527#1:4657,6\n527#1:4677\n528#1:4689,6\n528#1:4709\n535#1:4734\n535#1:4749\n536#1:4771\n536#1:4786\n537#1:4808\n537#1:4823\n538#1:4845\n538#1:4860\n539#1:4882\n539#1:4897\n540#1:4906,6\n540#1:4926\n541#1:4951\n541#1:4966\n542#1:4988\n542#1:5003\n543#1:5021\n543#1:5036\n191#1:594,14\n194#1:626,14\n206#1:658,14\n310#1:690,14\n334#1:722,14\n335#1:754,14\n340#1:801,14\n341#1:833,14\n342#1:865,14\n347#1:946,14\n353#1:982,14\n354#1:1018,14\n355#1:1054,14\n356#1:1086,14\n362#1:1122,14\n363#1:1158,14\n366#1:1190,14\n380#1:1222,14\n399#1:1254,14\n404#1:1286,14\n407#1:1322,14\n410#1:1358,14\n413#1:1394,14\n420#1:1433,14\n421#1:1469,14\n422#1:1505,14\n423#1:1541,14\n424#1:1577,14\n425#1:1613,14\n426#1:1649,14\n427#1:1685,14\n428#1:1721,14\n429#1:1757,14\n430#1:1793,14\n431#1:1829,14\n432#1:1865,14\n433#1:1901,14\n434#1:1937,14\n435#1:1973,14\n436#1:2009,14\n437#1:2045,14\n438#1:2081,14\n439#1:2117,14\n442#1:2153,14\n443#1:2189,14\n444#1:2225,14\n447#1:2261,14\n448#1:2297,14\n449#1:2333,14\n450#1:2369,14\n451#1:2405,14\n452#1:2441,14\n455#1:2477,14\n456#1:2513,14\n457#1:2549,14\n458#1:2585,14\n459#1:2621,14\n460#1:2657,14\n461#1:2693,14\n464#1:2729,14\n465#1:2765,14\n466#1:2801,14\n469#1:2837,14\n470#1:2873,14\n471#1:2909,14\n472#1:2945,14\n473#1:2981,14\n474#1:3017,14\n475#1:3053,14\n476#1:3089,14\n477#1:3125,14\n478#1:3161,14\n479#1:3197,14\n480#1:3233,14\n481#1:3269,14\n482#1:3305,14\n483#1:3341,14\n484#1:3377,14\n485#1:3413,14\n486#1:3449,14\n487#1:3485,14\n488#1:3521,14\n489#1:3557,14\n490#1:3593,14\n491#1:3629,14\n492#1:3665,14\n493#1:3701,14\n494#1:3737,14\n495#1:3773,14\n496#1:3809,14\n497#1:3845,14\n498#1:3881,14\n501#1:3917,14\n502#1:3953,14\n503#1:3989,14\n504#1:4025,14\n505#1:4061,14\n506#1:4097,14\n507#1:4133,14\n508#1:4169,14\n509#1:4205,14\n510#1:4241,14\n511#1:4277,14\n512#1:4313,14\n517#1:4375,14\n518#1:4412,14\n519#1:4449,14\n520#1:4486,14\n521#1:4523,14\n522#1:4560,14\n523#1:4597,14\n524#1:4634,14\n527#1:4663,14\n528#1:4695,14\n535#1:4735,14\n536#1:4772,14\n537#1:4809,14\n538#1:4846,14\n539#1:4883,14\n540#1:4912,14\n541#1:4952,14\n542#1:4989,14\n543#1:5022,14\n367#1:900,4\n353#1:966,4\n354#1:1002,4\n355#1:1038,4\n362#1:1106,4\n363#1:1142,4\n407#1:1306,4\n410#1:1342,4\n413#1:1378,4\n420#1:1414,4\n421#1:1450,4\n422#1:1486,4\n423#1:1522,4\n424#1:1558,4\n425#1:1594,4\n426#1:1630,4\n427#1:1666,4\n428#1:1702,4\n429#1:1738,4\n430#1:1774,4\n431#1:1810,4\n432#1:1846,4\n433#1:1882,4\n434#1:1918,4\n435#1:1954,4\n436#1:1990,4\n437#1:2026,4\n438#1:2062,4\n439#1:2098,4\n442#1:2134,4\n443#1:2170,4\n444#1:2206,4\n447#1:2242,4\n448#1:2278,4\n449#1:2314,4\n450#1:2350,4\n451#1:2386,4\n452#1:2422,4\n455#1:2458,4\n456#1:2494,4\n457#1:2530,4\n458#1:2566,4\n459#1:2602,4\n460#1:2638,4\n461#1:2674,4\n464#1:2710,4\n465#1:2746,4\n466#1:2782,4\n469#1:2818,4\n470#1:2854,4\n471#1:2890,4\n472#1:2926,4\n473#1:2962,4\n474#1:2998,4\n475#1:3034,4\n476#1:3070,4\n477#1:3106,4\n478#1:3142,4\n479#1:3178,4\n480#1:3214,4\n481#1:3250,4\n482#1:3286,4\n483#1:3322,4\n484#1:3358,4\n485#1:3394,4\n486#1:3430,4\n487#1:3466,4\n488#1:3502,4\n489#1:3538,4\n490#1:3574,4\n491#1:3610,4\n492#1:3646,4\n493#1:3682,4\n494#1:3718,4\n495#1:3754,4\n496#1:3790,4\n497#1:3826,4\n498#1:3862,4\n501#1:3898,4\n502#1:3934,4\n503#1:3970,4\n504#1:4006,4\n505#1:4042,4\n506#1:4078,4\n507#1:4114,4\n508#1:4150,4\n509#1:4186,4\n510#1:4222,4\n511#1:4258,4\n512#1:4294,4\n517#1:4355,4\n518#1:4392,4\n519#1:4429,4\n520#1:4466,4\n521#1:4503,4\n522#1:4540,4\n523#1:4577,4\n524#1:4614,4\n535#1:4715,4\n536#1:4752,4\n537#1:4789,4\n538#1:4826,4\n539#1:4863,4\n541#1:4932,4\n542#1:4969,4\n517#1:4359,5\n518#1:4396,5\n519#1:4433,5\n520#1:4470,5\n521#1:4507,5\n522#1:4544,5\n523#1:4581,5\n524#1:4618,5\n535#1:4719,5\n536#1:4756,5\n537#1:4793,5\n538#1:4830,5\n539#1:4867,5\n541#1:4936,5\n542#1:4973,5\n543#1:5006,5\n*E\n"})
public final class SharedModulesKt {
    private static final Module networkModule = ModuleDSLKt.module$default(false, SharedModulesKt::networkModule$lambda$0, 1, (Object) null);
    private static final Module databaseModule = ModuleDSLKt.module$default(false, SharedModulesKt::databaseModule$lambda$0, 1, (Object) null);
    private static final Module repositoryModule = ModuleDSLKt.module$default(false, SharedModulesKt::repositoryModule$lambda$0, 1, (Object) null);
    private static final Module useCaseModule = ModuleDSLKt.module$default(false, SharedModulesKt::useCaseModule$lambda$0, 1, (Object) null);
    private static final Module viewModelModule = ModuleDSLKt.module$default(false, SharedModulesKt::viewModelModule$lambda$0, 1, (Object) null);
    private static final List<Module> sharedModules = CollectionsKt.listOf(new Module[]{networkModule, databaseModule, repositoryModule, useCaseModule, viewModelModule, AppNavigationGraphKt.getAppNavigationModule(), PlatformModule_desktopKt.getPlatformModule()});

    private static Module getNetworkModule() {
        return networkModule;
    }

    private static final SessionRejections networkModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SessionRejections();
    }

    private static final Unit networkModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2 definition$iv$iv = SharedModulesKt::networkModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(SessionRejections.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2 definition$iv$iv2 = SharedModulesKt::networkModule$lambda$0$1;
        Qualifier scopeQualifier$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(DohRuntimeConfig.class), (Qualifier) null, definition$iv$iv2, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(def$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory2);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory2);
        }
        new KoinDefinition($this$module, singleInstanceFactory2);
        Function2 definition$iv$iv3 = SharedModulesKt::networkModule$lambda$0$2;
        Qualifier scopeQualifier$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, definition$iv$iv3, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(def$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory3);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition($this$module, singleInstanceFactory3);
        Function2 definition$iv$iv4 = SharedModulesKt::networkModule$lambda$0$3;
        Qualifier scopeQualifier$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv4 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv4, Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), (Qualifier) null, definition$iv$iv4, kind$iv$iv$iv4, secondaryTypes$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory4 = new SingleInstanceFactory(def$iv$iv4);
        $this$module.indexPrimaryType(singleInstanceFactory4);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory4);
        }
        new KoinDefinition($this$module, singleInstanceFactory4);
        Function2 definition$iv$iv5 = SharedModulesKt::networkModule$lambda$0$4;
        Qualifier scopeQualifier$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv5 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv5, Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, definition$iv$iv5, kind$iv$iv$iv5, secondaryTypes$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory5 = new SingleInstanceFactory(def$iv$iv5);
        $this$module.indexPrimaryType(singleInstanceFactory5);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition($this$module, singleInstanceFactory5);
        Function2 definition$iv$iv6 = SharedModulesKt::networkModule$lambda$0$5;
        Qualifier scopeQualifier$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv6 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv6, Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, definition$iv$iv6, kind$iv$iv$iv6, secondaryTypes$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory6 = new SingleInstanceFactory(def$iv$iv6);
        $this$module.indexPrimaryType(singleInstanceFactory6);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory6);
        }
        new KoinDefinition($this$module, singleInstanceFactory6);
        return Unit.INSTANCE;
    }

    private static final DohRuntimeConfig networkModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        AppSettingsRepository settingsRepository = (AppSettingsRepository) $this$single.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
        BuildersKt.launch$default((CoroutineScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null), (CoroutineContext) null, (CoroutineStart) null, new SharedModulesKt$networkModule$1$2$1(settingsRepository, null), 3, (Object) null);
        return DohRuntimeConfig.INSTANCE;
    }

    private static final HttpClient networkModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Json networkJson = JsonKt.Json$default((Json) null, SharedModulesKt::networkModule$lambda$0$2$0, 1, (Object) null);
        SessionRejections sessionRejections = (SessionRejections) $this$single.get(Reflection.getOrCreateKotlinClass(SessionRejections.class), (Qualifier) null, (Function0) null);
        return PlatformHttpClient_desktopKt.createPlatformHttpClient(HttpClientPurpose.STRICT, false, (v2) -> {
            return networkModule$lambda$0$2$1(r2, r3, v2);
        });
    }

    private static final Unit networkModule$lambda$0$2$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        $this$Json.setLenient(true);
        $this$Json.setEncodeDefaults(false);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1(Json $networkJson, SessionRejections $sessionRejections, HttpClientConfig $this$createPlatformHttpClient) {
        Intrinsics.checkNotNullParameter($this$createPlatformHttpClient, "$this$createPlatformHttpClient");
        $this$createPlatformHttpClient.install(ContentNegotiationKt.getContentNegotiation(), (v1) -> {
            return networkModule$lambda$0$2$1$0(r2, v1);
        });
        $this$createPlatformHttpClient.install(HttpTimeoutKt.getHttpTimeout(), SharedModulesKt::networkModule$lambda$0$2$1$1);
        DefaultRequestKt.defaultRequest($this$createPlatformHttpClient, SharedModulesKt::networkModule$lambda$0$2$1$2);
        $this$createPlatformHttpClient.install(LoggingKt.getLogging(), SharedModulesKt::networkModule$lambda$0$2$1$3);
        HttpCallValidatorKt.HttpResponseValidator($this$createPlatformHttpClient, (v2) -> {
            return networkModule$lambda$0$2$1$4(r1, r2, v2);
        });
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$0(Json $networkJson, ContentNegotiationConfig $this$install) {
        Intrinsics.checkNotNullParameter($this$install, "$this$install");
        JsonSupportKt.json$default((Configuration) $this$install, $networkJson, (ContentType) null, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$1(HttpTimeoutConfig $this$install) {
        Intrinsics.checkNotNullParameter($this$install, "$this$install");
        $this$install.setRequestTimeoutMillis(30000L);
        $this$install.setConnectTimeoutMillis(30000L);
        $this$install.setSocketTimeoutMillis(30000L);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$2(DefaultRequest.DefaultRequestBuilder $this$defaultRequest) {
        Intrinsics.checkNotNullParameter($this$defaultRequest, "$this$defaultRequest");
        $this$defaultRequest.getHeaders().append("Accept", "application/json");
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$3(LoggingConfig $this$install) {
        Intrinsics.checkNotNullParameter($this$install, "$this$install");
        $this$install.setLogger(new SafeNetworkLogger("KtorApi"));
        $this$install.setLevel(LogLevel.NONE);
        LoggingConfig.sanitizeHeader$default($this$install, (String) null, SharedModulesKt::networkModule$lambda$0$2$1$3$0, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final boolean networkModule$lambda$0$2$1$3$0(String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return StringsKt.equals(header, "Authorization", true) || StringsKt.equals(header, "Cookie", true) || StringsKt.equals(header, "Set-Cookie", true);
    }

    private static final Unit networkModule$lambda$0$2$1$4(Json $networkJson, SessionRejections $sessionRejections, HttpCallValidatorConfig $this$HttpResponseValidator) {
        Intrinsics.checkNotNullParameter($this$HttpResponseValidator, "$this$HttpResponseValidator");
        $this$HttpResponseValidator.validateResponse(new SharedModulesKt$networkModule$1$3$1$5$1($networkJson, $sessionRejections, null));
        return Unit.INSTANCE;
    }

    private static final StreamingHttpClient networkModule$lambda$0$3(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new StreamingHttpClient(PlatformHttpClient_desktopKt.createPlatformHttpClient(HttpClientPurpose.STREAMING_COMPATIBILITY, true, SharedModulesKt::networkModule$lambda$0$3$0));
    }

    private static final Unit networkModule$lambda$0$3$0(HttpClientConfig $this$createPlatformHttpClient) {
        Intrinsics.checkNotNullParameter($this$createPlatformHttpClient, "$this$createPlatformHttpClient");
        $this$createPlatformHttpClient.install(HttpTimeoutKt.getHttpTimeout(), SharedModulesKt::networkModule$lambda$0$3$0$0);
        $this$createPlatformHttpClient.install(LoggingKt.getLogging(), SharedModulesKt::networkModule$lambda$0$3$0$1);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$3$0$0(HttpTimeoutConfig $this$install) {
        Intrinsics.checkNotNullParameter($this$install, "$this$install");
        $this$install.setRequestTimeoutMillis(30000L);
        $this$install.setConnectTimeoutMillis(30000L);
        $this$install.setSocketTimeoutMillis(30000L);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$3$0$1(LoggingConfig $this$install) {
        Intrinsics.checkNotNullParameter($this$install, "$this$install");
        $this$install.setLogger(new SafeNetworkLogger("KtorStreaming"));
        $this$install.setLevel(LogLevel.NONE);
        LoggingConfig.sanitizeHeader$default($this$install, (String) null, SharedModulesKt::networkModule$lambda$0$3$0$1$0, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final boolean networkModule$lambda$0$3$0$1$0(String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return StringsKt.equals(header, "Authorization", true) || StringsKt.equals(header, "Cookie", true) || StringsKt.equals(header, "Set-Cookie", true);
    }

    private static final KawaiiApiService networkModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new KawaiiApiService((HttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, (Function0) null), (CatalogRequestSecurity) $this$single.get(Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class), (Qualifier) null, (Function0) null), null, 4);
    }

    private static final ChristmasGiftGate networkModule$lambda$0$5(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ChristmasGiftGate(new SharedModulesKt$networkModule$1$6$1($this$single.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null)), null, 2);
    }

    private static Module getDatabaseModule() {
        return databaseModule;
    }

    private static final SqlDriver databaseModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return DriverFactory.createDriver();
    }

    private static final Unit databaseModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2 definition$iv$iv = SharedModulesKt::databaseModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(SqlDriver.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2 definition$iv$iv2 = SharedModulesKt::databaseModule$lambda$0$1;
        Qualifier scopeQualifier$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, definition$iv$iv2, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(def$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory2);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory2);
        }
        new KoinDefinition($this$module, singleInstanceFactory2);
        Function2 definition$iv$iv3 = SharedModulesKt::databaseModule$lambda$0$2;
        Qualifier scopeQualifier$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, definition$iv$iv3, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(def$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory3);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition($this$module, singleInstanceFactory3);
        return Unit.INSTANCE;
    }

    private static final KawaiiDatabase databaseModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return DatabaseFactoryKt.createKawaiiDatabase((SqlDriver) $this$single.get(Reflection.getOrCreateKotlinClass(SqlDriver.class), (Qualifier) null, (Function0) null));
    }

    private static final NotificationInbox databaseModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new NotificationInbox((KawaiiDatabase) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null), (DataStore) $this$single.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null));
    }

    private static Module getRepositoryModule() {
        return repositoryModule;
    }

    private static final Unit repositoryModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2 definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2<Scope, ParametersHolder, AnimeRepositoryImpl> function2 = new Function2<Scope, ParametersHolder, AnimeRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$1
            private static AnimeRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                KawaiiApiService p1 = (KawaiiApiService) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null);
                KawaiiDatabase p0 = (KawaiiDatabase) obj;
                return new AnimeRepositoryImpl(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                return new AnimeRepositoryImpl((KawaiiDatabase) obj, (KawaiiApiService) scope.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(AnimeRepositoryImpl.class), (Qualifier) null, function2, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(def$iv$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory2);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory2);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory2), (Function1) null), Reflection.getOrCreateKotlinClass(AnimeRepository.class));
        Function2<Scope, ParametersHolder, EpisodeRepositoryImpl> function3 = new Function2<Scope, ParametersHolder, EpisodeRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$2
            private static EpisodeRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                KawaiiDatabase p0 = (KawaiiDatabase) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                return new EpisodeRepositoryImpl(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new EpisodeRepositoryImpl((KawaiiDatabase) scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv$iv2, Reflection.getOrCreateKotlinClass(EpisodeRepositoryImpl.class), (Qualifier) null, function3, kind$iv$iv$iv$iv2, secondaryTypes$iv$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(def$iv$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory3);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory3), (Function1) null), Reflection.getOrCreateKotlinClass(EpisodeRepository.class));
        Function2<Scope, ParametersHolder, PlayerRepositoryImpl> function4 = new Function2<Scope, ParametersHolder, PlayerRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$3
            private static PlayerRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$single.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer p2 = (PremiumEntitlementAuthorizer) $this$single.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                SessionManager p1 = (SessionManager) obj2;
                KawaiiDatabase p0 = (KawaiiDatabase) obj;
                return new PlayerRepositoryImpl(p0, p1, p2);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer premiumEntitlementAuthorizer = (PremiumEntitlementAuthorizer) scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                return new PlayerRepositoryImpl((KawaiiDatabase) obj, (SessionManager) obj2, premiumEntitlementAuthorizer);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv$iv3, Reflection.getOrCreateKotlinClass(PlayerRepositoryImpl.class), (Qualifier) null, function4, kind$iv$iv$iv$iv3, secondaryTypes$iv$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory4 = new SingleInstanceFactory(def$iv$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory4);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory4);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory4), (Function1) null), Reflection.getOrCreateKotlinClass(PlayerRepository.class));
        Function2 definition$iv$iv2 = SharedModulesKt::repositoryModule$lambda$0$4;
        Qualifier scopeQualifier$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, definition$iv$iv2, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory5 = new SingleInstanceFactory(def$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory5);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition($this$module, singleInstanceFactory5);
        Function2<Scope, ParametersHolder, SyncRepositoryImpl> function5 = new Function2<Scope, ParametersHolder, SyncRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$4
            private static SyncRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$single.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$single.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$single.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                KawaiiDatabase p4 = (KawaiiDatabase) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                PlayerRepository p3 = (PlayerRepository) obj4;
                EpisodeRepository p2 = (EpisodeRepository) obj3;
                AnimeRepository p1 = (AnimeRepository) obj2;
                KawaiiApiService p0 = (KawaiiApiService) obj;
                return new SyncRepositoryImpl(p0, p1, p2, p3, p4);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                KawaiiDatabase kawaiiDatabase = (KawaiiDatabase) scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                return new SyncRepositoryImpl((KawaiiApiService) obj, (AnimeRepository) obj2, (EpisodeRepository) obj3, (PlayerRepository) obj4, kawaiiDatabase);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv4 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv$iv4, Reflection.getOrCreateKotlinClass(SyncRepositoryImpl.class), (Qualifier) null, function5, kind$iv$iv$iv$iv4, secondaryTypes$iv$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory6 = new SingleInstanceFactory(def$iv$iv$iv4);
        $this$module.indexPrimaryType(singleInstanceFactory6);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory6);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory6), (Function1) null), Reflection.getOrCreateKotlinClass(SyncRepository.class));
        Function2<Scope, ParametersHolder, AppSettingsRepositoryImpl> function6 = new Function2<Scope, ParametersHolder, AppSettingsRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$5
            private static AppSettingsRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                DataStore p0 = (DataStore) $this$single.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null);
                return new AppSettingsRepositoryImpl(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AppSettingsRepositoryImpl((DataStore) scope.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv5 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv$iv5, Reflection.getOrCreateKotlinClass(AppSettingsRepositoryImpl.class), (Qualifier) null, function6, kind$iv$iv$iv$iv5, secondaryTypes$iv$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory7 = new SingleInstanceFactory(def$iv$iv$iv5);
        $this$module.indexPrimaryType(singleInstanceFactory7);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory7), (Function1) null), Reflection.getOrCreateKotlinClass(AppSettingsRepository.class));
        Function2 definition$iv$iv3 = SharedModulesKt::repositoryModule$lambda$0$7;
        Qualifier scopeQualifier$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, definition$iv$iv3, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory8 = new SingleInstanceFactory(def$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory8);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory8);
        }
        new KoinDefinition($this$module, singleInstanceFactory8);
        Function2 definition$iv$iv4 = SharedModulesKt::repositoryModule$lambda$0$8;
        Qualifier scopeQualifier$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv4 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv4, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, definition$iv$iv4, kind$iv$iv$iv4, secondaryTypes$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory9 = new SingleInstanceFactory(def$iv$iv4);
        $this$module.indexPrimaryType(singleInstanceFactory9);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition($this$module, singleInstanceFactory9);
        Function2 definition$iv$iv5 = SharedModulesKt::repositoryModule$lambda$0$9;
        Qualifier scopeQualifier$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv5 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv5, Reflection.getOrCreateKotlinClass(PremiumEntitlementManager.class), (Qualifier) null, definition$iv$iv5, kind$iv$iv$iv5, secondaryTypes$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory10 = new SingleInstanceFactory(def$iv$iv5);
        $this$module.indexPrimaryType(singleInstanceFactory10);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory10);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory10), Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class));
        Function2 definition$iv$iv6 = SharedModulesKt::repositoryModule$lambda$0$10;
        Qualifier scopeQualifier$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv6 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv6, Reflection.getOrCreateKotlinClass(EpisodeAdGateManager.class), (Qualifier) null, definition$iv$iv6, kind$iv$iv$iv6, secondaryTypes$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory11 = new SingleInstanceFactory(def$iv$iv6);
        $this$module.indexPrimaryType(singleInstanceFactory11);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        new KoinDefinition($this$module, singleInstanceFactory11);
        Function2<Scope, ParametersHolder, UserListsRepositoryImpl> function7 = new Function2<Scope, ParametersHolder, UserListsRepositoryImpl>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$6
            private static UserListsRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$single.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$single.get(Reflection.getOrCreateKotlinClass(FirebaseService.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$single.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                NetworkMonitor p6 = (NetworkMonitor) $this$single.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null);
                ApplicationScope p5 = (ApplicationScope) obj6;
                AppSettingsRepository p4 = (AppSettingsRepository) obj5;
                FirebaseService p3 = (FirebaseService) obj4;
                SessionManager p2 = (SessionManager) obj3;
                KawaiiApiService p1 = (KawaiiApiService) obj2;
                KawaiiDatabase p0 = (KawaiiDatabase) obj;
                return new UserListsRepositoryImpl(p0, p1, p2, p3, p4, p5, p6);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(FirebaseService.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                NetworkMonitor networkMonitor = (NetworkMonitor) scope.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null);
                return new UserListsRepositoryImpl((KawaiiDatabase) obj, (KawaiiApiService) obj2, (SessionManager) obj3, (FirebaseService) obj4, (AppSettingsRepository) obj5, (ApplicationScope) obj6, networkMonitor);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv6 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv$iv6, Reflection.getOrCreateKotlinClass(UserListsRepositoryImpl.class), (Qualifier) null, function7, kind$iv$iv$iv$iv6, secondaryTypes$iv$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory12 = new SingleInstanceFactory(def$iv$iv$iv6);
        $this$module.indexPrimaryType(singleInstanceFactory12);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory12);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory12), (Function1) null), Reflection.getOrCreateKotlinClass(UserListsRepository.class));
        Function2<Scope, ParametersHolder, SavedAccountsManager> function8 = new Function2<Scope, ParametersHolder, SavedAccountsManager>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$7
            private static SavedAccountsManager invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$single.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null);
                SecureTokenStore p1 = (SecureTokenStore) $this$single.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), (Qualifier) null, (Function0) null);
                DataStore p0 = (DataStore) obj;
                return new SavedAccountsManager(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null);
                return new SavedAccountsManager((DataStore) obj, (SecureTokenStore) scope.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv7 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv7 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv7 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv7 = new BeanDefinition(scopeQualifier$iv$iv$iv7, Reflection.getOrCreateKotlinClass(SavedAccountsManager.class), (Qualifier) null, function8, kind$iv$iv$iv$iv7, secondaryTypes$iv$iv$iv$iv7, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory13 = new SingleInstanceFactory(def$iv$iv$iv7);
        $this$module.indexPrimaryType(singleInstanceFactory13);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory13);
        }
        OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory13), (Function1) null);
        Function2<Scope, ParametersHolder, UpdateChecker> function9 = new Function2<Scope, ParametersHolder, UpdateChecker>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$lambda$0$$inlined$singleOf$default$8
            private static UpdateChecker invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                HttpClient p0 = (HttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, (Function0) null);
                return new UpdateChecker(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$single");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UpdateChecker((HttpClient) scope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv8 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv8 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv$iv8 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv8 = new BeanDefinition(scopeQualifier$iv$iv$iv8, Reflection.getOrCreateKotlinClass(UpdateChecker.class), (Qualifier) null, function9, kind$iv$iv$iv$iv8, secondaryTypes$iv$iv$iv$iv8, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory14 = new SingleInstanceFactory(def$iv$iv$iv8);
        $this$module.indexPrimaryType(singleInstanceFactory14);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory14);
        }
        OptionDSLKt.onOptions(new KoinDefinition($this$module, singleInstanceFactory14), (Function1) null);
        return Unit.INSTANCE;
    }

    private static final CatalogStartupCoordinator repositoryModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new CatalogStartupCoordinator((CatalogRequestSecurity) $this$single.get(Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class), (Qualifier) null, (Function0) null), (ApplicationScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null), (NetworkMonitor) $this$single.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null), "https://apiv2.kawaiianimes.app/api");
    }

    private static final AuthRepository repositoryModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AuthRepositoryImpl((KawaiiApiService) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), (Qualifier) null, (Function0) null), (DataStore) $this$single.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null), (SecureTokenStore) $this$single.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), (Qualifier) null, (Function0) null), (ApplicationScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null), null, (SessionRejections) $this$single.get(Reflection.getOrCreateKotlinClass(SessionRejections.class), (Qualifier) null, (Function0) null), (RemoteProfileFrames) $this$single.get(Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null), 16);
    }

    private static final SessionManager repositoryModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        ApplicationScope scope = (ApplicationScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
        SessionManager session = new SessionManager((AuthRepository) $this$single.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null), scope);
        RemoteProfileFrames frames = (RemoteProfileFrames) $this$single.get(Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null);
        NetworkMonitor network = (NetworkMonitor) $this$single.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null);
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new SharedModulesKt$repositoryModule$1$9$1(session, network, frames, null), 3, (Object) null);
        return session;
    }

    private static final PremiumEntitlementManager repositoryModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PremiumEntitlementManager((AuthRepository) $this$single.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null), (ApplicationScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null), null, 4);
    }

    private static final EpisodeAdGateManager repositoryModule$lambda$0$10(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new EpisodeAdGateManager((EpisodeRepository) $this$single.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null), (AppSettingsRepository) $this$single.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null), (ApplicationScope) $this$single.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null));
    }

    private static Module getUseCaseModule() {
        return useCaseModule;
    }

    private static final Unit useCaseModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2<Scope, ParametersHolder, GetAnimeByIdUseCase> function2 = new Function2<Scope, ParametersHolder, GetAnimeByIdUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$1
            private static GetAnimeByIdUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetAnimeByIdUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetAnimeByIdUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, function2, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        $this$module.indexPrimaryType(factoryInstanceFactory);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory), (Function1) null);
        Function2<Scope, ParametersHolder, SearchAnimesUseCase> function3 = new Function2<Scope, ParametersHolder, SearchAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$2
            private static SearchAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new SearchAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SearchAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv2 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv$iv2, Reflection.getOrCreateKotlinClass(SearchAnimesUseCase.class), (Qualifier) null, function3, kind$iv$iv$iv$iv$iv2, secondaryTypes$iv$iv$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(def$iv$iv$iv$iv2);
        $this$module.indexPrimaryType(factoryInstanceFactory2);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory2), (Function1) null);
        Function2<Scope, ParametersHolder, GetAnimesByGenreUseCase> function4 = new Function2<Scope, ParametersHolder, GetAnimesByGenreUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$3
            private static GetAnimesByGenreUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetAnimesByGenreUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetAnimesByGenreUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv3 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv$iv3, Reflection.getOrCreateKotlinClass(GetAnimesByGenreUseCase.class), (Qualifier) null, function4, kind$iv$iv$iv$iv$iv3, secondaryTypes$iv$iv$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(def$iv$iv$iv$iv3);
        $this$module.indexPrimaryType(factoryInstanceFactory3);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory3), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveAnimesUseCase> function5 = new Function2<Scope, ParametersHolder, ObserveAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$4
            private static ObserveAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv4 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv$iv4, Reflection.getOrCreateKotlinClass(ObserveAnimesUseCase.class), (Qualifier) null, function5, kind$iv$iv$iv$iv$iv4, secondaryTypes$iv$iv$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(def$iv$iv$iv$iv4);
        $this$module.indexPrimaryType(factoryInstanceFactory4);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory4), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveRecommendationCandidatesUseCase> function6 = new Function2<Scope, ParametersHolder, ObserveRecommendationCandidatesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$5
            private static ObserveRecommendationCandidatesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveRecommendationCandidatesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveRecommendationCandidatesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv5 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv$iv5, Reflection.getOrCreateKotlinClass(ObserveRecommendationCandidatesUseCase.class), (Qualifier) null, function6, kind$iv$iv$iv$iv$iv5, secondaryTypes$iv$iv$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(def$iv$iv$iv$iv5);
        $this$module.indexPrimaryType(factoryInstanceFactory5);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory5), (Function1) null);
        Function2<Scope, ParametersHolder, GetRecentAnimesUseCase> function7 = new Function2<Scope, ParametersHolder, GetRecentAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$6
            private static GetRecentAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetRecentAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetRecentAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv6 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv$iv6, Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), (Qualifier) null, function7, kind$iv$iv$iv$iv$iv6, secondaryTypes$iv$iv$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(def$iv$iv$iv$iv6);
        $this$module.indexPrimaryType(factoryInstanceFactory6);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory6), (Function1) null);
        Function2<Scope, ParametersHolder, GetNewAnimesUseCase> function8 = new Function2<Scope, ParametersHolder, GetNewAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$7
            private static GetNewAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetNewAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetNewAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv7 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv7 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv7 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv7 = new BeanDefinition(scopeQualifier$iv$iv$iv7, Reflection.getOrCreateKotlinClass(GetNewAnimesUseCase.class), (Qualifier) null, function8, kind$iv$iv$iv$iv$iv7, secondaryTypes$iv$iv$iv$iv$iv7, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(def$iv$iv$iv$iv7);
        $this$module.indexPrimaryType(factoryInstanceFactory7);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory7), (Function1) null);
        Function2<Scope, ParametersHolder, GetMostViewedUseCase> function9 = new Function2<Scope, ParametersHolder, GetMostViewedUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$8
            private static GetMostViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetMostViewedUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetMostViewedUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv8 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv8 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv8 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv8 = new BeanDefinition(scopeQualifier$iv$iv$iv8, Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), (Qualifier) null, function9, kind$iv$iv$iv$iv$iv8, secondaryTypes$iv$iv$iv$iv$iv8, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(def$iv$iv$iv$iv8);
        $this$module.indexPrimaryType(factoryInstanceFactory8);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory8), (Function1) null);
        Function2<Scope, ParametersHolder, GetPopularAnimesUseCase> function10 = new Function2<Scope, ParametersHolder, GetPopularAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$9
            private static GetPopularAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetPopularAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetPopularAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv9 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv9 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv9 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv9 = new BeanDefinition(scopeQualifier$iv$iv$iv9, Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, function10, kind$iv$iv$iv$iv$iv9, secondaryTypes$iv$iv$iv$iv$iv9, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(def$iv$iv$iv$iv9);
        $this$module.indexPrimaryType(factoryInstanceFactory9);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory9), (Function1) null);
        Function2<Scope, ParametersHolder, GetMoviesUseCase> function11 = new Function2<Scope, ParametersHolder, GetMoviesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$10
            private static GetMoviesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetMoviesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetMoviesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv10 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv10 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv10 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv10 = new BeanDefinition(scopeQualifier$iv$iv$iv10, Reflection.getOrCreateKotlinClass(GetMoviesUseCase.class), (Qualifier) null, function11, kind$iv$iv$iv$iv$iv10, secondaryTypes$iv$iv$iv$iv$iv10, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(def$iv$iv$iv$iv10);
        $this$module.indexPrimaryType(factoryInstanceFactory10);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory10), (Function1) null);
        Function2<Scope, ParametersHolder, GetCalendarUseCase> function12 = new Function2<Scope, ParametersHolder, GetCalendarUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$11
            private static GetCalendarUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetCalendarUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetCalendarUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv11 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv11 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv11 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv11 = new BeanDefinition(scopeQualifier$iv$iv$iv11, Reflection.getOrCreateKotlinClass(GetCalendarUseCase.class), (Qualifier) null, function12, kind$iv$iv$iv$iv$iv11, secondaryTypes$iv$iv$iv$iv$iv11, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(def$iv$iv$iv$iv11);
        $this$module.indexPrimaryType(factoryInstanceFactory11);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory11), (Function1) null);
        Function2<Scope, ParametersHolder, GetLatinoAnimesUseCase> function13 = new Function2<Scope, ParametersHolder, GetLatinoAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$12
            private static GetLatinoAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetLatinoAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetLatinoAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv12 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv12 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv12 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv12 = new BeanDefinition(scopeQualifier$iv$iv$iv12, Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), (Qualifier) null, function13, kind$iv$iv$iv$iv$iv12, secondaryTypes$iv$iv$iv$iv$iv12, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(def$iv$iv$iv$iv12);
        $this$module.indexPrimaryType(factoryInstanceFactory12);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory12), (Function1) null);
        Function2<Scope, ParametersHolder, GetCastellanoAnimesUseCase> function14 = new Function2<Scope, ParametersHolder, GetCastellanoAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$13
            private static GetCastellanoAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetCastellanoAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetCastellanoAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv13 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv13 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv13 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv13 = new BeanDefinition(scopeQualifier$iv$iv$iv13, Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), (Qualifier) null, function14, kind$iv$iv$iv$iv$iv13, secondaryTypes$iv$iv$iv$iv$iv13, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(def$iv$iv$iv$iv13);
        $this$module.indexPrimaryType(factoryInstanceFactory13);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory13), (Function1) null);
        Function2<Scope, ParametersHolder, GetRecommendationsUseCase> function15 = new Function2<Scope, ParametersHolder, GetRecommendationsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$14
            private static GetRecommendationsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetRecommendationsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetRecommendationsUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv14 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv14 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv14 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv14 = new BeanDefinition(scopeQualifier$iv$iv$iv14, Reflection.getOrCreateKotlinClass(GetRecommendationsUseCase.class), (Qualifier) null, function15, kind$iv$iv$iv$iv$iv14, secondaryTypes$iv$iv$iv$iv$iv14, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(def$iv$iv$iv$iv14);
        $this$module.indexPrimaryType(factoryInstanceFactory14);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory14), (Function1) null);
        Function2<Scope, ParametersHolder, SetViewsAnimeUseCase> function16 = new Function2<Scope, ParametersHolder, SetViewsAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$15
            private static SetViewsAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new SetViewsAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SetViewsAnimeUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv15 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv15 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv15 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv15 = new BeanDefinition(scopeQualifier$iv$iv$iv15, Reflection.getOrCreateKotlinClass(SetViewsAnimeUseCase.class), (Qualifier) null, function16, kind$iv$iv$iv$iv$iv15, secondaryTypes$iv$iv$iv$iv$iv15, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(def$iv$iv$iv$iv15);
        $this$module.indexPrimaryType(factoryInstanceFactory15);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory15), (Function1) null);
        Function2<Scope, ParametersHolder, SearchAdvancedUseCase> function17 = new Function2<Scope, ParametersHolder, SearchAdvancedUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$16
            private static SearchAdvancedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new SearchAdvancedUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SearchAdvancedUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv16 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv16 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv16 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv16 = new BeanDefinition(scopeQualifier$iv$iv$iv16, Reflection.getOrCreateKotlinClass(SearchAdvancedUseCase.class), (Qualifier) null, function17, kind$iv$iv$iv$iv$iv16, secondaryTypes$iv$iv$iv$iv$iv16, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(def$iv$iv$iv$iv16);
        $this$module.indexPrimaryType(factoryInstanceFactory16);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory16), (Function1) null);
        Function2<Scope, ParametersHolder, SearchWithFiltersUseCase> function18 = new Function2<Scope, ParametersHolder, SearchWithFiltersUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$17
            private static SearchWithFiltersUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new SearchWithFiltersUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SearchWithFiltersUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv17 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv17 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv17 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv17 = new BeanDefinition(scopeQualifier$iv$iv$iv17, Reflection.getOrCreateKotlinClass(SearchWithFiltersUseCase.class), (Qualifier) null, function18, kind$iv$iv$iv$iv$iv17, secondaryTypes$iv$iv$iv$iv$iv17, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(def$iv$iv$iv$iv17);
        $this$module.indexPrimaryType(factoryInstanceFactory17);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory17), (Function1) null);
        Function2<Scope, ParametersHolder, GetLanguagesForAnimesUseCase> function19 = new Function2<Scope, ParametersHolder, GetLanguagesForAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$18
            private static GetLanguagesForAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetLanguagesForAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetLanguagesForAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv18 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv18 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv18 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv18 = new BeanDefinition(scopeQualifier$iv$iv$iv18, Reflection.getOrCreateKotlinClass(GetLanguagesForAnimesUseCase.class), (Qualifier) null, function19, kind$iv$iv$iv$iv$iv18, secondaryTypes$iv$iv$iv$iv$iv18, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(def$iv$iv$iv$iv18);
        $this$module.indexPrimaryType(factoryInstanceFactory18);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory18), (Function1) null);
        Function2<Scope, ParametersHolder, GetLanguagesForAnimeUseCase> function20 = new Function2<Scope, ParametersHolder, GetLanguagesForAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$19
            private static GetLanguagesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetLanguagesForAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetLanguagesForAnimeUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv19 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv19 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv19 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv19 = new BeanDefinition(scopeQualifier$iv$iv$iv19, Reflection.getOrCreateKotlinClass(GetLanguagesForAnimeUseCase.class), (Qualifier) null, function20, kind$iv$iv$iv$iv$iv19, secondaryTypes$iv$iv$iv$iv$iv19, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(def$iv$iv$iv$iv19);
        $this$module.indexPrimaryType(factoryInstanceFactory19);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory19), (Function1) null);
        Function2<Scope, ParametersHolder, GetRelatedAnimesUseCase> function21 = new Function2<Scope, ParametersHolder, GetRelatedAnimesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$20
            private static GetRelatedAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AnimeRepository p0 = (AnimeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                return new GetRelatedAnimesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetRelatedAnimesUseCase((AnimeRepository) scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv20 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv20 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv20 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv20 = new BeanDefinition(scopeQualifier$iv$iv$iv20, Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), (Qualifier) null, function21, kind$iv$iv$iv$iv$iv20, secondaryTypes$iv$iv$iv$iv$iv20, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(def$iv$iv$iv$iv20);
        $this$module.indexPrimaryType(factoryInstanceFactory20);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory20), (Function1) null);
        Function2<Scope, ParametersHolder, GetEpisodesForAnimeUseCase> function22 = new Function2<Scope, ParametersHolder, GetEpisodesForAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$21
            private static GetEpisodesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                EpisodeRepository p0 = (EpisodeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                return new GetEpisodesForAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetEpisodesForAnimeUseCase((EpisodeRepository) scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv21 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv21 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv21 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv21 = new BeanDefinition(scopeQualifier$iv$iv$iv21, Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), (Qualifier) null, function22, kind$iv$iv$iv$iv$iv21, secondaryTypes$iv$iv$iv$iv$iv21, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(def$iv$iv$iv$iv21);
        $this$module.indexPrimaryType(factoryInstanceFactory21);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory21), (Function1) null);
        Function2<Scope, ParametersHolder, GetRecentEpisodesUseCase> function23 = new Function2<Scope, ParametersHolder, GetRecentEpisodesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$22
            private static GetRecentEpisodesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                EpisodeRepository p0 = (EpisodeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                return new GetRecentEpisodesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetRecentEpisodesUseCase((EpisodeRepository) scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv22 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv22 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv22 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv22 = new BeanDefinition(scopeQualifier$iv$iv$iv22, Reflection.getOrCreateKotlinClass(GetRecentEpisodesUseCase.class), (Qualifier) null, function23, kind$iv$iv$iv$iv$iv22, secondaryTypes$iv$iv$iv$iv$iv22, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(def$iv$iv$iv$iv22);
        $this$module.indexPrimaryType(factoryInstanceFactory22);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory22), (Function1) null);
        Function2<Scope, ParametersHolder, GetEpisodeWithAnimeUseCase> function24 = new Function2<Scope, ParametersHolder, GetEpisodeWithAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$23
            private static GetEpisodeWithAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                EpisodeRepository p0 = (EpisodeRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                return new GetEpisodeWithAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetEpisodeWithAnimeUseCase((EpisodeRepository) scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv23 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv23 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv23 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv23 = new BeanDefinition(scopeQualifier$iv$iv$iv23, Reflection.getOrCreateKotlinClass(GetEpisodeWithAnimeUseCase.class), (Qualifier) null, function24, kind$iv$iv$iv$iv$iv23, secondaryTypes$iv$iv$iv$iv$iv23, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(def$iv$iv$iv$iv23);
        $this$module.indexPrimaryType(factoryInstanceFactory23);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory23), (Function1) null);
        Function2<Scope, ParametersHolder, GetPlayersForEpisodeUseCase> function25 = new Function2<Scope, ParametersHolder, GetPlayersForEpisodeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$24
            private static GetPlayersForEpisodeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new GetPlayersForEpisodeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetPlayersForEpisodeUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv24 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv24 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv24 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv24 = new BeanDefinition(scopeQualifier$iv$iv$iv24, Reflection.getOrCreateKotlinClass(GetPlayersForEpisodeUseCase.class), (Qualifier) null, function25, kind$iv$iv$iv$iv$iv24, secondaryTypes$iv$iv$iv$iv$iv24, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(def$iv$iv$iv$iv24);
        $this$module.indexPrimaryType(factoryInstanceFactory24);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory24), (Function1) null);
        Function2<Scope, ParametersHolder, GetServersUseCase> function26 = new Function2<Scope, ParametersHolder, GetServersUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$25
            private static GetServersUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new GetServersUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetServersUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv25 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv25 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv25 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv25 = new BeanDefinition(scopeQualifier$iv$iv$iv25, Reflection.getOrCreateKotlinClass(GetServersUseCase.class), (Qualifier) null, function26, kind$iv$iv$iv$iv$iv25, secondaryTypes$iv$iv$iv$iv$iv25, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(def$iv$iv$iv$iv25);
        $this$module.indexPrimaryType(factoryInstanceFactory25);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory25), (Function1) null);
        Function2<Scope, ParametersHolder, BuildPlayerUrlUseCase> function27 = new Function2<Scope, ParametersHolder, BuildPlayerUrlUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$26
            private static BuildPlayerUrlUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new BuildPlayerUrlUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new BuildPlayerUrlUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv26 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv26 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv26 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv26 = new BeanDefinition(scopeQualifier$iv$iv$iv26, Reflection.getOrCreateKotlinClass(BuildPlayerUrlUseCase.class), (Qualifier) null, function27, kind$iv$iv$iv$iv$iv26, secondaryTypes$iv$iv$iv$iv$iv26, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(def$iv$iv$iv$iv26);
        $this$module.indexPrimaryType(factoryInstanceFactory26);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory26), (Function1) null);
        Function2<Scope, ParametersHolder, GetServersForPlayerUseCase> function28 = new Function2<Scope, ParametersHolder, GetServersForPlayerUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$27
            private static GetServersForPlayerUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new GetServersForPlayerUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetServersForPlayerUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv27 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv27 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv27 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv27 = new BeanDefinition(scopeQualifier$iv$iv$iv27, Reflection.getOrCreateKotlinClass(GetServersForPlayerUseCase.class), (Qualifier) null, function28, kind$iv$iv$iv$iv$iv27, secondaryTypes$iv$iv$iv$iv$iv27, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(def$iv$iv$iv$iv27);
        $this$module.indexPrimaryType(factoryInstanceFactory27);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory27), (Function1) null);
        Function2<Scope, ParametersHolder, GetAvailableLanguagesByAnimeNumberUseCase> function29 = new Function2<Scope, ParametersHolder, GetAvailableLanguagesByAnimeNumberUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$28
            private static GetAvailableLanguagesByAnimeNumberUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new GetAvailableLanguagesByAnimeNumberUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetAvailableLanguagesByAnimeNumberUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv28 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv28 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv28 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv28 = new BeanDefinition(scopeQualifier$iv$iv$iv28, Reflection.getOrCreateKotlinClass(GetAvailableLanguagesByAnimeNumberUseCase.class), (Qualifier) null, function29, kind$iv$iv$iv$iv$iv28, secondaryTypes$iv$iv$iv$iv$iv28, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(def$iv$iv$iv$iv28);
        $this$module.indexPrimaryType(factoryInstanceFactory28);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory28), (Function1) null);
        Function2<Scope, ParametersHolder, GetEpisodeLanguagesForAnimeUseCase> function30 = new Function2<Scope, ParametersHolder, GetEpisodeLanguagesForAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$29
            private static GetEpisodeLanguagesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerRepository p0 = (PlayerRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                return new GetEpisodeLanguagesForAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetEpisodeLanguagesForAnimeUseCase((PlayerRepository) scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv29 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv29 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv29 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv29 = new BeanDefinition(scopeQualifier$iv$iv$iv29, Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), (Qualifier) null, function30, kind$iv$iv$iv$iv$iv29, secondaryTypes$iv$iv$iv$iv$iv29, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(def$iv$iv$iv$iv29);
        $this$module.indexPrimaryType(factoryInstanceFactory29);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory29), (Function1) null);
        Function2<Scope, ParametersHolder, LoginUseCase> function31 = new Function2<Scope, ParametersHolder, LoginUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$30
            private static LoginUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new LoginUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new LoginUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv30 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv30 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv30 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv30 = new BeanDefinition(scopeQualifier$iv$iv$iv30, Reflection.getOrCreateKotlinClass(LoginUseCase.class), (Qualifier) null, function31, kind$iv$iv$iv$iv$iv30, secondaryTypes$iv$iv$iv$iv$iv30, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(def$iv$iv$iv$iv30);
        $this$module.indexPrimaryType(factoryInstanceFactory30);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory30), (Function1) null);
        Function2<Scope, ParametersHolder, LogoutUseCase> function32 = new Function2<Scope, ParametersHolder, LogoutUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$31
            private static LogoutUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new LogoutUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new LogoutUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv31 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv31 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv31 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv31 = new BeanDefinition(scopeQualifier$iv$iv$iv31, Reflection.getOrCreateKotlinClass(LogoutUseCase.class), (Qualifier) null, function32, kind$iv$iv$iv$iv$iv31, secondaryTypes$iv$iv$iv$iv$iv31, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(def$iv$iv$iv$iv31);
        $this$module.indexPrimaryType(factoryInstanceFactory31);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory31), (Function1) null);
        Function2<Scope, ParametersHolder, RegisterUseCase> function33 = new Function2<Scope, ParametersHolder, RegisterUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$32
            private static RegisterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new RegisterUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new RegisterUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv32 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv32 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv32 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv32 = new BeanDefinition(scopeQualifier$iv$iv$iv32, Reflection.getOrCreateKotlinClass(RegisterUseCase.class), (Qualifier) null, function33, kind$iv$iv$iv$iv$iv32, secondaryTypes$iv$iv$iv$iv$iv32, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(def$iv$iv$iv$iv32);
        $this$module.indexPrimaryType(factoryInstanceFactory32);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory32), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveAuthStateUseCase> function34 = new Function2<Scope, ParametersHolder, ObserveAuthStateUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$33
            private static ObserveAuthStateUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveAuthStateUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveAuthStateUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv33 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv33 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv33 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv33 = new BeanDefinition(scopeQualifier$iv$iv$iv33, Reflection.getOrCreateKotlinClass(ObserveAuthStateUseCase.class), (Qualifier) null, function34, kind$iv$iv$iv$iv$iv33, secondaryTypes$iv$iv$iv$iv$iv33, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(def$iv$iv$iv$iv33);
        $this$module.indexPrimaryType(factoryInstanceFactory33);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory33), (Function1) null);
        Function2<Scope, ParametersHolder, RequestPasswordCodeUseCase> function35 = new Function2<Scope, ParametersHolder, RequestPasswordCodeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$34
            private static RequestPasswordCodeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new RequestPasswordCodeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new RequestPasswordCodeUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv34 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv34 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv34 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv34 = new BeanDefinition(scopeQualifier$iv$iv$iv34, Reflection.getOrCreateKotlinClass(RequestPasswordCodeUseCase.class), (Qualifier) null, function35, kind$iv$iv$iv$iv$iv34, secondaryTypes$iv$iv$iv$iv$iv34, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(def$iv$iv$iv$iv34);
        $this$module.indexPrimaryType(factoryInstanceFactory34);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory34), (Function1) null);
        Function2<Scope, ParametersHolder, RestorePasswordUseCase> function36 = new Function2<Scope, ParametersHolder, RestorePasswordUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$35
            private static RestorePasswordUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new RestorePasswordUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new RestorePasswordUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv35 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv35 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv35 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv35 = new BeanDefinition(scopeQualifier$iv$iv$iv35, Reflection.getOrCreateKotlinClass(RestorePasswordUseCase.class), (Qualifier) null, function36, kind$iv$iv$iv$iv$iv35, secondaryTypes$iv$iv$iv$iv$iv35, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(def$iv$iv$iv$iv35);
        $this$module.indexPrimaryType(factoryInstanceFactory35);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory35), (Function1) null);
        Function2<Scope, ParametersHolder, UpdateProfileUseCase> function37 = new Function2<Scope, ParametersHolder, UpdateProfileUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$36
            private static UpdateProfileUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AuthRepository p0 = (AuthRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new UpdateProfileUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UpdateProfileUseCase((AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv36 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv36 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv36 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv36 = new BeanDefinition(scopeQualifier$iv$iv$iv36, Reflection.getOrCreateKotlinClass(UpdateProfileUseCase.class), (Qualifier) null, function37, kind$iv$iv$iv$iv$iv36, secondaryTypes$iv$iv$iv$iv$iv36, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(def$iv$iv$iv$iv36);
        $this$module.indexPrimaryType(factoryInstanceFactory36);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory36), (Function1) null);
        Function2<Scope, ParametersHolder, SyncCatalogUseCase> function38 = new Function2<Scope, ParametersHolder, SyncCatalogUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$37
            private static SyncCatalogUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                SyncRepository p0 = (SyncRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null);
                return new SyncCatalogUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SyncCatalogUseCase((SyncRepository) scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv37 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv37 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv37 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv37 = new BeanDefinition(scopeQualifier$iv$iv$iv37, Reflection.getOrCreateKotlinClass(SyncCatalogUseCase.class), (Qualifier) null, function38, kind$iv$iv$iv$iv$iv37, secondaryTypes$iv$iv$iv$iv$iv37, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(def$iv$iv$iv$iv37);
        $this$module.indexPrimaryType(factoryInstanceFactory37);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory37), (Function1) null);
        Function2<Scope, ParametersHolder, BulkSyncUseCase> function39 = new Function2<Scope, ParametersHolder, BulkSyncUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$38
            private static BulkSyncUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                SyncRepository p0 = (SyncRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null);
                return new BulkSyncUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new BulkSyncUseCase((SyncRepository) scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv38 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv38 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv38 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv38 = new BeanDefinition(scopeQualifier$iv$iv$iv38, Reflection.getOrCreateKotlinClass(BulkSyncUseCase.class), (Qualifier) null, function39, kind$iv$iv$iv$iv$iv38, secondaryTypes$iv$iv$iv$iv$iv38, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(def$iv$iv$iv$iv38);
        $this$module.indexPrimaryType(factoryInstanceFactory38);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory38), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveSyncStateUseCase> function40 = new Function2<Scope, ParametersHolder, ObserveSyncStateUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$39
            private static ObserveSyncStateUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                SyncRepository p0 = (SyncRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveSyncStateUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveSyncStateUseCase((SyncRepository) scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv39 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv39 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv39 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv39 = new BeanDefinition(scopeQualifier$iv$iv$iv39, Reflection.getOrCreateKotlinClass(ObserveSyncStateUseCase.class), (Qualifier) null, function40, kind$iv$iv$iv$iv$iv39, secondaryTypes$iv$iv$iv$iv$iv39, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(def$iv$iv$iv$iv39);
        $this$module.indexPrimaryType(factoryInstanceFactory39);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory39), (Function1) null);
        Function2<Scope, ParametersHolder, ToggleFavoriteUseCase> function41 = new Function2<Scope, ParametersHolder, ToggleFavoriteUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$40
            private static ToggleFavoriteUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ToggleFavoriteUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ToggleFavoriteUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv40 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv40 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv40 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv40 = new BeanDefinition(scopeQualifier$iv$iv$iv40, Reflection.getOrCreateKotlinClass(ToggleFavoriteUseCase.class), (Qualifier) null, function41, kind$iv$iv$iv$iv$iv40, secondaryTypes$iv$iv$iv$iv$iv40, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(def$iv$iv$iv$iv40);
        $this$module.indexPrimaryType(factoryInstanceFactory40);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory40), (Function1) null);
        Function2<Scope, ParametersHolder, ToggleWatchingUseCase> function42 = new Function2<Scope, ParametersHolder, ToggleWatchingUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$41
            private static ToggleWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ToggleWatchingUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ToggleWatchingUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv41 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv41 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv41 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv41 = new BeanDefinition(scopeQualifier$iv$iv$iv41, Reflection.getOrCreateKotlinClass(ToggleWatchingUseCase.class), (Qualifier) null, function42, kind$iv$iv$iv$iv$iv41, secondaryTypes$iv$iv$iv$iv$iv41, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory41 = new FactoryInstanceFactory(def$iv$iv$iv$iv41);
        $this$module.indexPrimaryType(factoryInstanceFactory41);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory41), (Function1) null);
        Function2<Scope, ParametersHolder, ToggleViewUseCase> function43 = new Function2<Scope, ParametersHolder, ToggleViewUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$42
            private static ToggleViewUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ToggleViewUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ToggleViewUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv42 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv42 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv42 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv42 = new BeanDefinition(scopeQualifier$iv$iv$iv42, Reflection.getOrCreateKotlinClass(ToggleViewUseCase.class), (Qualifier) null, function43, kind$iv$iv$iv$iv$iv42, secondaryTypes$iv$iv$iv$iv$iv42, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory42 = new FactoryInstanceFactory(def$iv$iv$iv$iv42);
        $this$module.indexPrimaryType(factoryInstanceFactory42);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory42), (Function1) null);
        Function2<Scope, ParametersHolder, ToggleWatchLaterUseCase> function44 = new Function2<Scope, ParametersHolder, ToggleWatchLaterUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$43
            private static ToggleWatchLaterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ToggleWatchLaterUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ToggleWatchLaterUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv43 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv43 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv43 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv43 = new BeanDefinition(scopeQualifier$iv$iv$iv43, Reflection.getOrCreateKotlinClass(ToggleWatchLaterUseCase.class), (Qualifier) null, function44, kind$iv$iv$iv$iv$iv43, secondaryTypes$iv$iv$iv$iv$iv43, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory43 = new FactoryInstanceFactory(def$iv$iv$iv$iv43);
        $this$module.indexPrimaryType(factoryInstanceFactory43);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory43), (Function1) null);
        Function2<Scope, ParametersHolder, UpdateProgressUseCase> function45 = new Function2<Scope, ParametersHolder, UpdateProgressUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$44
            private static UpdateProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new UpdateProgressUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UpdateProgressUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv44 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv44 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv44 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv44 = new BeanDefinition(scopeQualifier$iv$iv$iv44, Reflection.getOrCreateKotlinClass(UpdateProgressUseCase.class), (Qualifier) null, function45, kind$iv$iv$iv$iv$iv44, secondaryTypes$iv$iv$iv$iv$iv44, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory44 = new FactoryInstanceFactory(def$iv$iv$iv$iv44);
        $this$module.indexPrimaryType(factoryInstanceFactory44);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory44), (Function1) null);
        Function2<Scope, ParametersHolder, GetKeepWatchingUseCase> function46 = new Function2<Scope, ParametersHolder, GetKeepWatchingUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$45
            private static GetKeepWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new GetKeepWatchingUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetKeepWatchingUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv45 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv45 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv45 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv45 = new BeanDefinition(scopeQualifier$iv$iv$iv45, Reflection.getOrCreateKotlinClass(GetKeepWatchingUseCase.class), (Qualifier) null, function46, kind$iv$iv$iv$iv$iv45, secondaryTypes$iv$iv$iv$iv$iv45, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory45 = new FactoryInstanceFactory(def$iv$iv$iv$iv45);
        $this$module.indexPrimaryType(factoryInstanceFactory45);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory45), (Function1) null);
        Function2<Scope, ParametersHolder, SyncUserListsUseCase> function47 = new Function2<Scope, ParametersHolder, SyncUserListsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$46
            private static SyncUserListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new SyncUserListsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new SyncUserListsUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv46 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv46 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv46 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv46 = new BeanDefinition(scopeQualifier$iv$iv$iv46, Reflection.getOrCreateKotlinClass(SyncUserListsUseCase.class), (Qualifier) null, function47, kind$iv$iv$iv$iv$iv46, secondaryTypes$iv$iv$iv$iv$iv46, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory46 = new FactoryInstanceFactory(def$iv$iv$iv$iv46);
        $this$module.indexPrimaryType(factoryInstanceFactory46);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory46), (Function1) null);
        Function2<Scope, ParametersHolder, RefreshUserListsUseCase> function48 = new Function2<Scope, ParametersHolder, RefreshUserListsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$47
            private static RefreshUserListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new RefreshUserListsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new RefreshUserListsUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv47 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv47 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv47 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv47 = new BeanDefinition(scopeQualifier$iv$iv$iv47, Reflection.getOrCreateKotlinClass(RefreshUserListsUseCase.class), (Qualifier) null, function48, kind$iv$iv$iv$iv$iv47, secondaryTypes$iv$iv$iv$iv$iv47, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory47 = new FactoryInstanceFactory(def$iv$iv$iv$iv47);
        $this$module.indexPrimaryType(factoryInstanceFactory47);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory47), (Function1) null);
        Function2<Scope, ParametersHolder, HasAnyLocalListsUseCase> function49 = new Function2<Scope, ParametersHolder, HasAnyLocalListsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$48
            private static HasAnyLocalListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new HasAnyLocalListsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new HasAnyLocalListsUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv48 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv48 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv48 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv48 = new BeanDefinition(scopeQualifier$iv$iv$iv48, Reflection.getOrCreateKotlinClass(HasAnyLocalListsUseCase.class), (Qualifier) null, function49, kind$iv$iv$iv$iv$iv48, secondaryTypes$iv$iv$iv$iv$iv48, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory48 = new FactoryInstanceFactory(def$iv$iv$iv$iv48);
        $this$module.indexPrimaryType(factoryInstanceFactory48);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory48), (Function1) null);
        Function2<Scope, ParametersHolder, NeedsReverseSyncUseCase> function50 = new Function2<Scope, ParametersHolder, NeedsReverseSyncUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$49
            private static NeedsReverseSyncUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new NeedsReverseSyncUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new NeedsReverseSyncUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv49 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv49 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv49 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv49 = new BeanDefinition(scopeQualifier$iv$iv$iv49, Reflection.getOrCreateKotlinClass(NeedsReverseSyncUseCase.class), (Qualifier) null, function50, kind$iv$iv$iv$iv$iv49, secondaryTypes$iv$iv$iv$iv$iv49, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory49 = new FactoryInstanceFactory(def$iv$iv$iv$iv49);
        $this$module.indexPrimaryType(factoryInstanceFactory49);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory49), (Function1) null);
        Function2<Scope, ParametersHolder, MigrateGuestDataUseCase> function51 = new Function2<Scope, ParametersHolder, MigrateGuestDataUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$50
            private static MigrateGuestDataUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new MigrateGuestDataUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new MigrateGuestDataUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv50 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv50 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv50 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv50 = new BeanDefinition(scopeQualifier$iv$iv$iv50, Reflection.getOrCreateKotlinClass(MigrateGuestDataUseCase.class), (Qualifier) null, function51, kind$iv$iv$iv$iv$iv50, secondaryTypes$iv$iv$iv$iv$iv50, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory50 = new FactoryInstanceFactory(def$iv$iv$iv$iv50);
        $this$module.indexPrimaryType(factoryInstanceFactory50);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory50), (Function1) null);
        Function2<Scope, ParametersHolder, UploadLocalProgressUseCase> function52 = new Function2<Scope, ParametersHolder, UploadLocalProgressUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$51
            private static UploadLocalProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new UploadLocalProgressUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UploadLocalProgressUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv51 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv51 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv51 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv51 = new BeanDefinition(scopeQualifier$iv$iv$iv51, Reflection.getOrCreateKotlinClass(UploadLocalProgressUseCase.class), (Qualifier) null, function52, kind$iv$iv$iv$iv$iv51, secondaryTypes$iv$iv$iv$iv$iv51, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory51 = new FactoryInstanceFactory(def$iv$iv$iv$iv51);
        $this$module.indexPrimaryType(factoryInstanceFactory51);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory51), (Function1) null);
        Function2<Scope, ParametersHolder, DeleteEpisodeProgressUseCase> function53 = new Function2<Scope, ParametersHolder, DeleteEpisodeProgressUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$52
            private static DeleteEpisodeProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new DeleteEpisodeProgressUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new DeleteEpisodeProgressUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv52 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv52 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv52 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv52 = new BeanDefinition(scopeQualifier$iv$iv$iv52, Reflection.getOrCreateKotlinClass(DeleteEpisodeProgressUseCase.class), (Qualifier) null, function53, kind$iv$iv$iv$iv$iv52, secondaryTypes$iv$iv$iv$iv$iv52, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory52 = new FactoryInstanceFactory(def$iv$iv$iv$iv52);
        $this$module.indexPrimaryType(factoryInstanceFactory52);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory52), (Function1) null);
        Function2<Scope, ParametersHolder, DeleteAnimeProgressUseCase> function54 = new Function2<Scope, ParametersHolder, DeleteAnimeProgressUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$53
            private static DeleteAnimeProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new DeleteAnimeProgressUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new DeleteAnimeProgressUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv53 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv53 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv53 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv53 = new BeanDefinition(scopeQualifier$iv$iv$iv53, Reflection.getOrCreateKotlinClass(DeleteAnimeProgressUseCase.class), (Qualifier) null, function54, kind$iv$iv$iv$iv$iv53, secondaryTypes$iv$iv$iv$iv$iv53, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory53 = new FactoryInstanceFactory(def$iv$iv$iv$iv53);
        $this$module.indexPrimaryType(factoryInstanceFactory53);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory53), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveFavoritesUseCase> function55 = new Function2<Scope, ParametersHolder, ObserveFavoritesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$54
            private static ObserveFavoritesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveFavoritesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveFavoritesUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv54 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv54 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv54 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv54 = new BeanDefinition(scopeQualifier$iv$iv$iv54, Reflection.getOrCreateKotlinClass(ObserveFavoritesUseCase.class), (Qualifier) null, function55, kind$iv$iv$iv$iv$iv54, secondaryTypes$iv$iv$iv$iv$iv54, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory54 = new FactoryInstanceFactory(def$iv$iv$iv$iv54);
        $this$module.indexPrimaryType(factoryInstanceFactory54);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory54), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveWatchingUseCase> function56 = new Function2<Scope, ParametersHolder, ObserveWatchingUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$55
            private static ObserveWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveWatchingUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveWatchingUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv55 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv55 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv55 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv55 = new BeanDefinition(scopeQualifier$iv$iv$iv55, Reflection.getOrCreateKotlinClass(ObserveWatchingUseCase.class), (Qualifier) null, function56, kind$iv$iv$iv$iv$iv55, secondaryTypes$iv$iv$iv$iv$iv55, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory55 = new FactoryInstanceFactory(def$iv$iv$iv$iv55);
        $this$module.indexPrimaryType(factoryInstanceFactory55);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory55), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveViewsUseCase> function57 = new Function2<Scope, ParametersHolder, ObserveViewsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$56
            private static ObserveViewsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveViewsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveViewsUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv56 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv56 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv56 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv56 = new BeanDefinition(scopeQualifier$iv$iv$iv56, Reflection.getOrCreateKotlinClass(ObserveViewsUseCase.class), (Qualifier) null, function57, kind$iv$iv$iv$iv$iv56, secondaryTypes$iv$iv$iv$iv$iv56, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory56 = new FactoryInstanceFactory(def$iv$iv$iv$iv56);
        $this$module.indexPrimaryType(factoryInstanceFactory56);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory56), (Function1) null);
        Function2<Scope, ParametersHolder, IsFavoriteUseCase> function58 = new Function2<Scope, ParametersHolder, IsFavoriteUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$57
            private static IsFavoriteUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new IsFavoriteUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new IsFavoriteUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv57 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv57 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv57 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv57 = new BeanDefinition(scopeQualifier$iv$iv$iv57, Reflection.getOrCreateKotlinClass(IsFavoriteUseCase.class), (Qualifier) null, function58, kind$iv$iv$iv$iv$iv57, secondaryTypes$iv$iv$iv$iv$iv57, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory57 = new FactoryInstanceFactory(def$iv$iv$iv$iv57);
        $this$module.indexPrimaryType(factoryInstanceFactory57);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory57), (Function1) null);
        Function2<Scope, ParametersHolder, IsViewUseCase> function59 = new Function2<Scope, ParametersHolder, IsViewUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$58
            private static IsViewUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new IsViewUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new IsViewUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv58 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv58 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv58 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv58 = new BeanDefinition(scopeQualifier$iv$iv$iv58, Reflection.getOrCreateKotlinClass(IsViewUseCase.class), (Qualifier) null, function59, kind$iv$iv$iv$iv$iv58, secondaryTypes$iv$iv$iv$iv$iv58, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory58 = new FactoryInstanceFactory(def$iv$iv$iv$iv58);
        $this$module.indexPrimaryType(factoryInstanceFactory58);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory58), (Function1) null);
        Function2<Scope, ParametersHolder, IsWatchingUseCase> function60 = new Function2<Scope, ParametersHolder, IsWatchingUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$59
            private static IsWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new IsWatchingUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new IsWatchingUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv59 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv59 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv59 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv59 = new BeanDefinition(scopeQualifier$iv$iv$iv59, Reflection.getOrCreateKotlinClass(IsWatchingUseCase.class), (Qualifier) null, function60, kind$iv$iv$iv$iv$iv59, secondaryTypes$iv$iv$iv$iv$iv59, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory59 = new FactoryInstanceFactory(def$iv$iv$iv$iv59);
        $this$module.indexPrimaryType(factoryInstanceFactory59);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory59), (Function1) null);
        Function2<Scope, ParametersHolder, IsWatchLaterUseCase> function61 = new Function2<Scope, ParametersHolder, IsWatchLaterUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$60
            private static IsWatchLaterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new IsWatchLaterUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new IsWatchLaterUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv60 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv60 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv60 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv60 = new BeanDefinition(scopeQualifier$iv$iv$iv60, Reflection.getOrCreateKotlinClass(IsWatchLaterUseCase.class), (Qualifier) null, function61, kind$iv$iv$iv$iv$iv60, secondaryTypes$iv$iv$iv$iv$iv60, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory60 = new FactoryInstanceFactory(def$iv$iv$iv$iv60);
        $this$module.indexPrimaryType(factoryInstanceFactory60);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory60), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveSearchHistoryUseCase> function62 = new Function2<Scope, ParametersHolder, ObserveSearchHistoryUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$61
            private static ObserveSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveSearchHistoryUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveSearchHistoryUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv61 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv61 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv61 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv61 = new BeanDefinition(scopeQualifier$iv$iv$iv61, Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), (Qualifier) null, function62, kind$iv$iv$iv$iv$iv61, secondaryTypes$iv$iv$iv$iv$iv61, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory61 = new FactoryInstanceFactory(def$iv$iv$iv$iv61);
        $this$module.indexPrimaryType(factoryInstanceFactory61);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory61), (Function1) null);
        Function2<Scope, ParametersHolder, AddToSearchHistoryUseCase> function63 = new Function2<Scope, ParametersHolder, AddToSearchHistoryUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$62
            private static AddToSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new AddToSearchHistoryUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AddToSearchHistoryUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv62 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv62 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv62 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv62 = new BeanDefinition(scopeQualifier$iv$iv$iv62, Reflection.getOrCreateKotlinClass(AddToSearchHistoryUseCase.class), (Qualifier) null, function63, kind$iv$iv$iv$iv$iv62, secondaryTypes$iv$iv$iv$iv$iv62, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory62 = new FactoryInstanceFactory(def$iv$iv$iv$iv62);
        $this$module.indexPrimaryType(factoryInstanceFactory62);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory62), (Function1) null);
        Function2<Scope, ParametersHolder, RemoveFromSearchHistoryUseCase> function64 = new Function2<Scope, ParametersHolder, RemoveFromSearchHistoryUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$63
            private static RemoveFromSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new RemoveFromSearchHistoryUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new RemoveFromSearchHistoryUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv63 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv63 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv63 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv63 = new BeanDefinition(scopeQualifier$iv$iv$iv63, Reflection.getOrCreateKotlinClass(RemoveFromSearchHistoryUseCase.class), (Qualifier) null, function64, kind$iv$iv$iv$iv$iv63, secondaryTypes$iv$iv$iv$iv$iv63, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory63 = new FactoryInstanceFactory(def$iv$iv$iv$iv63);
        $this$module.indexPrimaryType(factoryInstanceFactory63);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory63), (Function1) null);
        Function2<Scope, ParametersHolder, ClearSearchHistoryUseCase> function65 = new Function2<Scope, ParametersHolder, ClearSearchHistoryUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$64
            private static ClearSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ClearSearchHistoryUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ClearSearchHistoryUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv64 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv64 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv64 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv64 = new BeanDefinition(scopeQualifier$iv$iv$iv64, Reflection.getOrCreateKotlinClass(ClearSearchHistoryUseCase.class), (Qualifier) null, function65, kind$iv$iv$iv$iv$iv64, secondaryTypes$iv$iv$iv$iv$iv64, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory64 = new FactoryInstanceFactory(def$iv$iv$iv$iv64);
        $this$module.indexPrimaryType(factoryInstanceFactory64);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory64), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveViewedEpisodesUseCase> function66 = new Function2<Scope, ParametersHolder, ObserveViewedEpisodesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$65
            private static ObserveViewedEpisodesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveViewedEpisodesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveViewedEpisodesUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv65 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv65 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv65 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv65 = new BeanDefinition(scopeQualifier$iv$iv$iv65, Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), (Qualifier) null, function66, kind$iv$iv$iv$iv$iv65, secondaryTypes$iv$iv$iv$iv$iv65, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory65 = new FactoryInstanceFactory(def$iv$iv$iv$iv65);
        $this$module.indexPrimaryType(factoryInstanceFactory65);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory65), (Function1) null);
        Function2<Scope, ParametersHolder, MarkEpisodeViewedUseCase> function67 = new Function2<Scope, ParametersHolder, MarkEpisodeViewedUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$66
            private static MarkEpisodeViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new MarkEpisodeViewedUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new MarkEpisodeViewedUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv66 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv66 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv66 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv66 = new BeanDefinition(scopeQualifier$iv$iv$iv66, Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), (Qualifier) null, function67, kind$iv$iv$iv$iv$iv66, secondaryTypes$iv$iv$iv$iv$iv66, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory66 = new FactoryInstanceFactory(def$iv$iv$iv$iv66);
        $this$module.indexPrimaryType(factoryInstanceFactory66);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory66), (Function1) null);
        Function2<Scope, ParametersHolder, UnmarkEpisodeViewedUseCase> function68 = new Function2<Scope, ParametersHolder, UnmarkEpisodeViewedUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$67
            private static UnmarkEpisodeViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                UserListsRepository p0 = (UserListsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new UnmarkEpisodeViewedUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UnmarkEpisodeViewedUseCase((UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv67 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv67 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv67 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv67 = new BeanDefinition(scopeQualifier$iv$iv$iv67, Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), (Qualifier) null, function68, kind$iv$iv$iv$iv$iv67, secondaryTypes$iv$iv$iv$iv$iv67, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory67 = new FactoryInstanceFactory(def$iv$iv$iv$iv67);
        $this$module.indexPrimaryType(factoryInstanceFactory67);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory67), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveAppSettingsUseCase> function69 = new Function2<Scope, ParametersHolder, ObserveAppSettingsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$68
            private static ObserveAppSettingsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AppSettingsRepository p0 = (AppSettingsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveAppSettingsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveAppSettingsUseCase((AppSettingsRepository) scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv68 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv68 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv68 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv68 = new BeanDefinition(scopeQualifier$iv$iv$iv68, Reflection.getOrCreateKotlinClass(ObserveAppSettingsUseCase.class), (Qualifier) null, function69, kind$iv$iv$iv$iv$iv68, secondaryTypes$iv$iv$iv$iv$iv68, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory68 = new FactoryInstanceFactory(def$iv$iv$iv$iv68);
        $this$module.indexPrimaryType(factoryInstanceFactory68);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory68), (Function1) null);
        Function2<Scope, ParametersHolder, UpdateAutoPlayUseCase> function70 = new Function2<Scope, ParametersHolder, UpdateAutoPlayUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$69
            private static UpdateAutoPlayUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                AppSettingsRepository p0 = (AppSettingsRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                return new UpdateAutoPlayUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new UpdateAutoPlayUseCase((AppSettingsRepository) scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv69 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv69 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv69 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv69 = new BeanDefinition(scopeQualifier$iv$iv$iv69, Reflection.getOrCreateKotlinClass(UpdateAutoPlayUseCase.class), (Qualifier) null, function70, kind$iv$iv$iv$iv$iv69, secondaryTypes$iv$iv$iv$iv$iv69, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory69 = new FactoryInstanceFactory(def$iv$iv$iv$iv69);
        $this$module.indexPrimaryType(factoryInstanceFactory69);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory69), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveAllDownloadsUseCase> function71 = new Function2<Scope, ParametersHolder, ObserveAllDownloadsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$70
            private static ObserveAllDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveAllDownloadsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveAllDownloadsUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv70 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv70 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv70 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv70 = new BeanDefinition(scopeQualifier$iv$iv$iv70, Reflection.getOrCreateKotlinClass(ObserveAllDownloadsUseCase.class), (Qualifier) null, function71, kind$iv$iv$iv$iv$iv70, secondaryTypes$iv$iv$iv$iv$iv70, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory70 = new FactoryInstanceFactory(def$iv$iv$iv$iv70);
        $this$module.indexPrimaryType(factoryInstanceFactory70);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory70), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveDownloadsByAnimeUseCase> function72 = new Function2<Scope, ParametersHolder, ObserveDownloadsByAnimeUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$71
            private static ObserveDownloadsByAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveDownloadsByAnimeUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveDownloadsByAnimeUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv71 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv71 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv71 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv71 = new BeanDefinition(scopeQualifier$iv$iv$iv71, Reflection.getOrCreateKotlinClass(ObserveDownloadsByAnimeUseCase.class), (Qualifier) null, function72, kind$iv$iv$iv$iv$iv71, secondaryTypes$iv$iv$iv$iv$iv71, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory71 = new FactoryInstanceFactory(def$iv$iv$iv$iv71);
        $this$module.indexPrimaryType(factoryInstanceFactory71);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory71), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveActiveDownloadsUseCase> function73 = new Function2<Scope, ParametersHolder, ObserveActiveDownloadsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$72
            private static ObserveActiveDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveActiveDownloadsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveActiveDownloadsUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv72 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv72 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv72 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv72 = new BeanDefinition(scopeQualifier$iv$iv$iv72, Reflection.getOrCreateKotlinClass(ObserveActiveDownloadsUseCase.class), (Qualifier) null, function73, kind$iv$iv$iv$iv$iv72, secondaryTypes$iv$iv$iv$iv$iv72, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory72 = new FactoryInstanceFactory(def$iv$iv$iv$iv72);
        $this$module.indexPrimaryType(factoryInstanceFactory72);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory72), (Function1) null);
        Function2<Scope, ParametersHolder, ObserveCompletedDownloadsUseCase> function74 = new Function2<Scope, ParametersHolder, ObserveCompletedDownloadsUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$73
            private static ObserveCompletedDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new ObserveCompletedDownloadsUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new ObserveCompletedDownloadsUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv73 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv73 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv73 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv73 = new BeanDefinition(scopeQualifier$iv$iv$iv73, Reflection.getOrCreateKotlinClass(ObserveCompletedDownloadsUseCase.class), (Qualifier) null, function74, kind$iv$iv$iv$iv$iv73, secondaryTypes$iv$iv$iv$iv$iv73, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory73 = new FactoryInstanceFactory(def$iv$iv$iv$iv73);
        $this$module.indexPrimaryType(factoryInstanceFactory73);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory73), (Function1) null);
        Function2<Scope, ParametersHolder, CanDownloadMoreUseCase> function75 = new Function2<Scope, ParametersHolder, CanDownloadMoreUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$74
            private static CanDownloadMoreUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new CanDownloadMoreUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new CanDownloadMoreUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv74 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv74 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv74 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv74 = new BeanDefinition(scopeQualifier$iv$iv$iv74, Reflection.getOrCreateKotlinClass(CanDownloadMoreUseCase.class), (Qualifier) null, function75, kind$iv$iv$iv$iv$iv74, secondaryTypes$iv$iv$iv$iv$iv74, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory74 = new FactoryInstanceFactory(def$iv$iv$iv$iv74);
        $this$module.indexPrimaryType(factoryInstanceFactory74);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory74), (Function1) null);
        Function2<Scope, ParametersHolder, IsEpisodeDownloadedUseCase> function76 = new Function2<Scope, ParametersHolder, IsEpisodeDownloadedUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$75
            private static IsEpisodeDownloadedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new IsEpisodeDownloadedUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new IsEpisodeDownloadedUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv75 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv75 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv75 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv75 = new BeanDefinition(scopeQualifier$iv$iv$iv75, Reflection.getOrCreateKotlinClass(IsEpisodeDownloadedUseCase.class), (Qualifier) null, function76, kind$iv$iv$iv$iv$iv75, secondaryTypes$iv$iv$iv$iv$iv75, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory75 = new FactoryInstanceFactory(def$iv$iv$iv$iv75);
        $this$module.indexPrimaryType(factoryInstanceFactory75);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory75), (Function1) null);
        Function2<Scope, ParametersHolder, GetTotalDownloadedBytesUseCase> function77 = new Function2<Scope, ParametersHolder, GetTotalDownloadedBytesUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$76
            private static GetTotalDownloadedBytesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new GetTotalDownloadedBytesUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new GetTotalDownloadedBytesUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv76 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv76 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv76 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv76 = new BeanDefinition(scopeQualifier$iv$iv$iv76, Reflection.getOrCreateKotlinClass(GetTotalDownloadedBytesUseCase.class), (Qualifier) null, function77, kind$iv$iv$iv$iv$iv76, secondaryTypes$iv$iv$iv$iv$iv76, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory76 = new FactoryInstanceFactory(def$iv$iv$iv$iv76);
        $this$module.indexPrimaryType(factoryInstanceFactory76);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory76), (Function1) null);
        Function2<Scope, ParametersHolder, StartDownloadUseCase> function78 = new Function2<Scope, ParametersHolder, StartDownloadUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$77
            private static StartDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer p1 = (PremiumEntitlementAuthorizer) $this$factory.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                DownloadRepository p0 = (DownloadRepository) obj;
                return new StartDownloadUseCase(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new StartDownloadUseCase((DownloadRepository) obj, (PremiumEntitlementAuthorizer) scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv77 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv77 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv77 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv77 = new BeanDefinition(scopeQualifier$iv$iv$iv77, Reflection.getOrCreateKotlinClass(StartDownloadUseCase.class), (Qualifier) null, function78, kind$iv$iv$iv$iv$iv77, secondaryTypes$iv$iv$iv$iv$iv77, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory77 = new FactoryInstanceFactory(def$iv$iv$iv$iv77);
        $this$module.indexPrimaryType(factoryInstanceFactory77);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory77), (Function1) null);
        Function2<Scope, ParametersHolder, QueueDownloadUseCase> function79 = new Function2<Scope, ParametersHolder, QueueDownloadUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$78
            private static QueueDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer p1 = (PremiumEntitlementAuthorizer) $this$factory.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                DownloadRepository p0 = (DownloadRepository) obj;
                return new QueueDownloadUseCase(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new QueueDownloadUseCase((DownloadRepository) obj, (PremiumEntitlementAuthorizer) scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv78 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv78 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv78 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv78 = new BeanDefinition(scopeQualifier$iv$iv$iv78, Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), (Qualifier) null, function79, kind$iv$iv$iv$iv$iv78, secondaryTypes$iv$iv$iv$iv$iv78, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory78 = new FactoryInstanceFactory(def$iv$iv$iv$iv78);
        $this$module.indexPrimaryType(factoryInstanceFactory78);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory78), (Function1) null);
        Function2<Scope, ParametersHolder, PauseDownloadUseCase> function80 = new Function2<Scope, ParametersHolder, PauseDownloadUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$79
            private static PauseDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new PauseDownloadUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new PauseDownloadUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv79 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv79 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv79 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv79 = new BeanDefinition(scopeQualifier$iv$iv$iv79, Reflection.getOrCreateKotlinClass(PauseDownloadUseCase.class), (Qualifier) null, function80, kind$iv$iv$iv$iv$iv79, secondaryTypes$iv$iv$iv$iv$iv79, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory79 = new FactoryInstanceFactory(def$iv$iv$iv$iv79);
        $this$module.indexPrimaryType(factoryInstanceFactory79);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory79), (Function1) null);
        Function2<Scope, ParametersHolder, ResumeDownloadUseCase> function81 = new Function2<Scope, ParametersHolder, ResumeDownloadUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$80
            private static ResumeDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer p1 = (PremiumEntitlementAuthorizer) $this$factory.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                DownloadRepository p0 = (DownloadRepository) obj;
                return new ResumeDownloadUseCase(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new ResumeDownloadUseCase((DownloadRepository) obj, (PremiumEntitlementAuthorizer) scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv80 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv80 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv80 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv80 = new BeanDefinition(scopeQualifier$iv$iv$iv80, Reflection.getOrCreateKotlinClass(ResumeDownloadUseCase.class), (Qualifier) null, function81, kind$iv$iv$iv$iv$iv80, secondaryTypes$iv$iv$iv$iv$iv80, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory80 = new FactoryInstanceFactory(def$iv$iv$iv$iv80);
        $this$module.indexPrimaryType(factoryInstanceFactory80);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory80), (Function1) null);
        Function2<Scope, ParametersHolder, DeleteDownloadUseCase> function82 = new Function2<Scope, ParametersHolder, DeleteDownloadUseCase>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$useCaseModule$lambda$0$$inlined$factoryOf$default$81
            private static DeleteDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                DownloadRepository p0 = (DownloadRepository) $this$factory.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                return new DeleteDownloadUseCase(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$factory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new DeleteDownloadUseCase((DownloadRepository) scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv81 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv81 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv81 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv81 = new BeanDefinition(scopeQualifier$iv$iv$iv81, Reflection.getOrCreateKotlinClass(DeleteDownloadUseCase.class), (Qualifier) null, function82, kind$iv$iv$iv$iv$iv81, secondaryTypes$iv$iv$iv$iv$iv81, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory81 = new FactoryInstanceFactory(def$iv$iv$iv$iv81);
        $this$module.indexPrimaryType(factoryInstanceFactory81);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory81), (Function1) null);
        return Unit.INSTANCE;
    }

    private static Module getViewModelModule() {
        return viewModelModule;
    }

    private static final Unit viewModelModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2<Scope, ParametersHolder, HomeViewModel> function2 = new Function2<Scope, ParametersHolder, HomeViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$1
            private static HomeViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetKeepWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRecentEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveRecommendationCandidatesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveFavoritesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj9 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj10 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveViewsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj11 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj12 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj13 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj14 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj15 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SyncUserListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj16 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(RefreshUserListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj17 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(HasAnyLocalListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj18 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(NeedsReverseSyncUseCase.class), (Qualifier) null, (Function0) null);
                Object obj19 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(MigrateGuestDataUseCase.class), (Qualifier) null, (Function0) null);
                Object obj20 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DeleteAnimeProgressUseCase.class), (Qualifier) null, (Function0) null);
                Object obj21 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SyncCatalogUseCase.class), (Qualifier) null, (Function0) null);
                ObserveSyncStateUseCase p21 = (ObserveSyncStateUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveSyncStateUseCase.class), (Qualifier) null, (Function0) null);
                SyncCatalogUseCase p20 = (SyncCatalogUseCase) obj21;
                DeleteAnimeProgressUseCase p19 = (DeleteAnimeProgressUseCase) obj20;
                MigrateGuestDataUseCase p18 = (MigrateGuestDataUseCase) obj19;
                NeedsReverseSyncUseCase p17 = (NeedsReverseSyncUseCase) obj18;
                HasAnyLocalListsUseCase p16 = (HasAnyLocalListsUseCase) obj17;
                RefreshUserListsUseCase p15 = (RefreshUserListsUseCase) obj16;
                SyncUserListsUseCase p14 = (SyncUserListsUseCase) obj15;
                SessionManager p13 = (SessionManager) obj14;
                GetMostViewedUseCase p12 = (GetMostViewedUseCase) obj13;
                GetPopularAnimesUseCase p11 = (GetPopularAnimesUseCase) obj12;
                ObserveSearchHistoryUseCase p10 = (ObserveSearchHistoryUseCase) obj11;
                ObserveViewsUseCase p9 = (ObserveViewsUseCase) obj10;
                ObserveWatchingUseCase p8 = (ObserveWatchingUseCase) obj9;
                ObserveFavoritesUseCase p7 = (ObserveFavoritesUseCase) obj8;
                GetRelatedAnimesUseCase p6 = (GetRelatedAnimesUseCase) obj7;
                ObserveRecommendationCandidatesUseCase p5 = (ObserveRecommendationCandidatesUseCase) obj6;
                GetCastellanoAnimesUseCase p4 = (GetCastellanoAnimesUseCase) obj5;
                GetLatinoAnimesUseCase p3 = (GetLatinoAnimesUseCase) obj4;
                GetRecentAnimesUseCase p2 = (GetRecentAnimesUseCase) obj3;
                GetRecentEpisodesUseCase p1 = (GetRecentEpisodesUseCase) obj2;
                GetKeepWatchingUseCase p0 = (GetKeepWatchingUseCase) obj;
                return new HomeViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(GetKeepWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetRecentEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(ObserveRecommendationCandidatesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = scope.get(Reflection.getOrCreateKotlinClass(ObserveFavoritesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj9 = scope.get(Reflection.getOrCreateKotlinClass(ObserveWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj10 = scope.get(Reflection.getOrCreateKotlinClass(ObserveViewsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj11 = scope.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj12 = scope.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj13 = scope.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj14 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj15 = scope.get(Reflection.getOrCreateKotlinClass(SyncUserListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj16 = scope.get(Reflection.getOrCreateKotlinClass(RefreshUserListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj17 = scope.get(Reflection.getOrCreateKotlinClass(HasAnyLocalListsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj18 = scope.get(Reflection.getOrCreateKotlinClass(NeedsReverseSyncUseCase.class), (Qualifier) null, (Function0) null);
                Object obj19 = scope.get(Reflection.getOrCreateKotlinClass(MigrateGuestDataUseCase.class), (Qualifier) null, (Function0) null);
                Object obj20 = scope.get(Reflection.getOrCreateKotlinClass(DeleteAnimeProgressUseCase.class), (Qualifier) null, (Function0) null);
                Object obj21 = scope.get(Reflection.getOrCreateKotlinClass(SyncCatalogUseCase.class), (Qualifier) null, (Function0) null);
                ObserveSyncStateUseCase observeSyncStateUseCase = (ObserveSyncStateUseCase) scope.get(Reflection.getOrCreateKotlinClass(ObserveSyncStateUseCase.class), (Qualifier) null, (Function0) null);
                return new HomeViewModel((GetKeepWatchingUseCase) obj, (GetRecentEpisodesUseCase) obj2, (GetRecentAnimesUseCase) obj3, (GetLatinoAnimesUseCase) obj4, (GetCastellanoAnimesUseCase) obj5, (ObserveRecommendationCandidatesUseCase) obj6, (GetRelatedAnimesUseCase) obj7, (ObserveFavoritesUseCase) obj8, (ObserveWatchingUseCase) obj9, (ObserveViewsUseCase) obj10, (ObserveSearchHistoryUseCase) obj11, (GetPopularAnimesUseCase) obj12, (GetMostViewedUseCase) obj13, (SessionManager) obj14, (SyncUserListsUseCase) obj15, (RefreshUserListsUseCase) obj16, (HasAnyLocalListsUseCase) obj17, (NeedsReverseSyncUseCase) obj18, (MigrateGuestDataUseCase) obj19, (DeleteAnimeProgressUseCase) obj20, (SyncCatalogUseCase) obj21, observeSyncStateUseCase);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(HomeViewModel.class), (Qualifier) null, function2, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        $this$module.indexPrimaryType(factoryInstanceFactory);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory), (Function1) null);
        Function2<Scope, ParametersHolder, AnimeDetailViewModel> function3 = new Function2<Scope, ParametersHolder, AnimeDetailViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$2
            private static AnimeDetailViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRecommendationsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj9 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj10 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ToggleFavoriteUseCase.class), (Qualifier) null, (Function0) null);
                Object obj11 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ToggleWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj12 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ToggleViewUseCase.class), (Qualifier) null, (Function0) null);
                Object obj13 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ToggleWatchLaterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj14 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(IsFavoriteUseCase.class), (Qualifier) null, (Function0) null);
                Object obj15 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(IsWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj16 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(IsViewUseCase.class), (Qualifier) null, (Function0) null);
                Object obj17 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(IsWatchLaterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj18 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj19 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                UnmarkEpisodeViewedUseCase p19 = (UnmarkEpisodeViewedUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                MarkEpisodeViewedUseCase p18 = (MarkEpisodeViewedUseCase) obj19;
                ObserveViewedEpisodesUseCase p17 = (ObserveViewedEpisodesUseCase) obj18;
                IsWatchLaterUseCase p16 = (IsWatchLaterUseCase) obj17;
                IsViewUseCase p15 = (IsViewUseCase) obj16;
                IsWatchingUseCase p14 = (IsWatchingUseCase) obj15;
                IsFavoriteUseCase p13 = (IsFavoriteUseCase) obj14;
                ToggleWatchLaterUseCase p12 = (ToggleWatchLaterUseCase) obj13;
                ToggleViewUseCase p11 = (ToggleViewUseCase) obj12;
                ToggleWatchingUseCase p10 = (ToggleWatchingUseCase) obj11;
                ToggleFavoriteUseCase p9 = (ToggleFavoriteUseCase) obj10;
                UserListsRepository p8 = (UserListsRepository) obj9;
                SessionManager p7 = (SessionManager) obj8;
                GetEpisodeLanguagesForAnimeUseCase p6 = (GetEpisodeLanguagesForAnimeUseCase) obj7;
                GetEpisodesForAnimeUseCase p5 = (GetEpisodesForAnimeUseCase) obj6;
                GetRelatedAnimesUseCase p4 = (GetRelatedAnimesUseCase) obj5;
                GetRecommendationsUseCase p3 = (GetRecommendationsUseCase) obj4;
                GetLanguagesForAnimeUseCase p2 = (GetLanguagesForAnimeUseCase) obj3;
                GetAnimeByIdUseCase p1 = (GetAnimeByIdUseCase) obj2;
                AnimeDetailKey p0 = (AnimeDetailKey) obj;
                return new AnimeDetailViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(GetLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(GetRecommendationsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj9 = scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj10 = scope.get(Reflection.getOrCreateKotlinClass(ToggleFavoriteUseCase.class), (Qualifier) null, (Function0) null);
                Object obj11 = scope.get(Reflection.getOrCreateKotlinClass(ToggleWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj12 = scope.get(Reflection.getOrCreateKotlinClass(ToggleViewUseCase.class), (Qualifier) null, (Function0) null);
                Object obj13 = scope.get(Reflection.getOrCreateKotlinClass(ToggleWatchLaterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj14 = scope.get(Reflection.getOrCreateKotlinClass(IsFavoriteUseCase.class), (Qualifier) null, (Function0) null);
                Object obj15 = scope.get(Reflection.getOrCreateKotlinClass(IsWatchingUseCase.class), (Qualifier) null, (Function0) null);
                Object obj16 = scope.get(Reflection.getOrCreateKotlinClass(IsViewUseCase.class), (Qualifier) null, (Function0) null);
                Object obj17 = scope.get(Reflection.getOrCreateKotlinClass(IsWatchLaterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj18 = scope.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj19 = scope.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                UnmarkEpisodeViewedUseCase unmarkEpisodeViewedUseCase = (UnmarkEpisodeViewedUseCase) scope.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                return new AnimeDetailViewModel((AnimeDetailKey) obj, (GetAnimeByIdUseCase) obj2, (GetLanguagesForAnimeUseCase) obj3, (GetRecommendationsUseCase) obj4, (GetRelatedAnimesUseCase) obj5, (GetEpisodesForAnimeUseCase) obj6, (GetEpisodeLanguagesForAnimeUseCase) obj7, (SessionManager) obj8, (UserListsRepository) obj9, (ToggleFavoriteUseCase) obj10, (ToggleWatchingUseCase) obj11, (ToggleViewUseCase) obj12, (ToggleWatchLaterUseCase) obj13, (IsFavoriteUseCase) obj14, (IsWatchingUseCase) obj15, (IsViewUseCase) obj16, (IsWatchLaterUseCase) obj17, (ObserveViewedEpisodesUseCase) obj18, (MarkEpisodeViewedUseCase) obj19, unmarkEpisodeViewedUseCase);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv2 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv2, Reflection.getOrCreateKotlinClass(AnimeDetailViewModel.class), (Qualifier) null, function3, kind$iv$iv$iv$iv$iv$iv2, secondaryTypes$iv$iv$iv$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv2);
        $this$module.indexPrimaryType(factoryInstanceFactory2);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory2), (Function1) null);
        Function2<Scope, ParametersHolder, ExploreViewModel> function4 = new Function2<Scope, ParametersHolder, ExploreViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$3
            private static ExploreViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(String.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetNewAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetMoviesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                GetRecentAnimesUseCase p7 = (GetRecentAnimesUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), (Qualifier) null, (Function0) null);
                GetCastellanoAnimesUseCase p6 = (GetCastellanoAnimesUseCase) obj7;
                GetLatinoAnimesUseCase p5 = (GetLatinoAnimesUseCase) obj6;
                GetMoviesUseCase p4 = (GetMoviesUseCase) obj5;
                GetPopularAnimesUseCase p3 = (GetPopularAnimesUseCase) obj4;
                GetMostViewedUseCase p2 = (GetMostViewedUseCase) obj3;
                GetNewAnimesUseCase p1 = (GetNewAnimesUseCase) obj2;
                String p0 = (String) obj;
                return new ExploreViewModel(p0, p1, p2, p3, p4, p5, p6, p7);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(String.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetNewAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(GetMoviesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), (Qualifier) null, (Function0) null);
                GetRecentAnimesUseCase getRecentAnimesUseCase = (GetRecentAnimesUseCase) scope.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), (Qualifier) null, (Function0) null);
                return new ExploreViewModel((String) obj, (GetNewAnimesUseCase) obj2, (GetMostViewedUseCase) obj3, (GetPopularAnimesUseCase) obj4, (GetMoviesUseCase) obj5, (GetLatinoAnimesUseCase) obj6, (GetCastellanoAnimesUseCase) obj7, getRecentAnimesUseCase);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv3 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv3, Reflection.getOrCreateKotlinClass(ExploreViewModel.class), (Qualifier) null, function4, kind$iv$iv$iv$iv$iv$iv3, secondaryTypes$iv$iv$iv$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv3);
        $this$module.indexPrimaryType(factoryInstanceFactory3);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory3), (Function1) null);
        Function2<Scope, ParametersHolder, CalendarViewModel> function5 = new Function2<Scope, ParametersHolder, CalendarViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$4
            private static CalendarViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetCalendarUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                UserListsRepository p2 = (UserListsRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                EpisodeRepository p1 = (EpisodeRepository) obj2;
                GetCalendarUseCase p0 = (GetCalendarUseCase) obj;
                return new CalendarViewModel(p0, p1, p2);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(GetCalendarUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                UserListsRepository userListsRepository = (UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new CalendarViewModel((GetCalendarUseCase) obj, (EpisodeRepository) obj2, userListsRepository);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv4 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv4, Reflection.getOrCreateKotlinClass(CalendarViewModel.class), (Qualifier) null, function5, kind$iv$iv$iv$iv$iv$iv4, secondaryTypes$iv$iv$iv$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv4);
        $this$module.indexPrimaryType(factoryInstanceFactory4);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory4), (Function1) null);
        Function2<Scope, ParametersHolder, DebugSyncViewModel> function6 = new Function2<Scope, ParametersHolder, DebugSyncViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$5
            private static DebugSyncViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                BulkSyncUseCase p0 = (BulkSyncUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(BulkSyncUseCase.class), (Qualifier) null, (Function0) null);
                return new DebugSyncViewModel(p0);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new DebugSyncViewModel((BulkSyncUseCase) scope.get(Reflection.getOrCreateKotlinClass(BulkSyncUseCase.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv5 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv5, Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), (Qualifier) null, function6, kind$iv$iv$iv$iv$iv$iv5, secondaryTypes$iv$iv$iv$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv5);
        $this$module.indexPrimaryType(factoryInstanceFactory5);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory5), (Function1) null);
        Function2<Scope, ParametersHolder, SearchViewModel> function7 = new Function2<Scope, ParametersHolder, SearchViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$6
            private static SearchViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SearchWithFiltersUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AddToSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(RemoveFromSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                ClearSearchHistoryUseCase p5 = (ClearSearchHistoryUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(ClearSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                RemoveFromSearchHistoryUseCase p4 = (RemoveFromSearchHistoryUseCase) obj5;
                AddToSearchHistoryUseCase p3 = (AddToSearchHistoryUseCase) obj4;
                ObserveSearchHistoryUseCase p2 = (ObserveSearchHistoryUseCase) obj3;
                GetPopularAnimesUseCase p1 = (GetPopularAnimesUseCase) obj2;
                SearchWithFiltersUseCase p0 = (SearchWithFiltersUseCase) obj;
                return new SearchViewModel(p0, p1, p2, p3, p4, p5);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(SearchWithFiltersUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(AddToSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(RemoveFromSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                ClearSearchHistoryUseCase clearSearchHistoryUseCase = (ClearSearchHistoryUseCase) scope.get(Reflection.getOrCreateKotlinClass(ClearSearchHistoryUseCase.class), (Qualifier) null, (Function0) null);
                return new SearchViewModel((SearchWithFiltersUseCase) obj, (GetPopularAnimesUseCase) obj2, (ObserveSearchHistoryUseCase) obj3, (AddToSearchHistoryUseCase) obj4, (RemoveFromSearchHistoryUseCase) obj5, clearSearchHistoryUseCase);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv6 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv6, Reflection.getOrCreateKotlinClass(SearchViewModel.class), (Qualifier) null, function7, kind$iv$iv$iv$iv$iv$iv6, secondaryTypes$iv$iv$iv$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv6);
        $this$module.indexPrimaryType(factoryInstanceFactory6);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory6), (Function1) null);
        Function2<Scope, ParametersHolder, EpisodesViewModel> function8 = new Function2<Scope, ParametersHolder, EpisodesViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$7
            private static EpisodesViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(EpisodesKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj9 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj10 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer p10 = (PremiumEntitlementAuthorizer) $this$viewModel.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                DownloadRepository p9 = (DownloadRepository) obj10;
                QueueDownloadUseCase p8 = (QueueDownloadUseCase) obj9;
                UserListsRepository p7 = (UserListsRepository) obj8;
                UnmarkEpisodeViewedUseCase p6 = (UnmarkEpisodeViewedUseCase) obj7;
                MarkEpisodeViewedUseCase p5 = (MarkEpisodeViewedUseCase) obj6;
                ObserveViewedEpisodesUseCase p4 = (ObserveViewedEpisodesUseCase) obj5;
                GetEpisodeLanguagesForAnimeUseCase p3 = (GetEpisodeLanguagesForAnimeUseCase) obj4;
                GetAnimeByIdUseCase p2 = (GetAnimeByIdUseCase) obj3;
                GetEpisodesForAnimeUseCase p1 = (GetEpisodesForAnimeUseCase) obj2;
                EpisodesKey p0 = (EpisodesKey) obj;
                return new EpisodesViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(EpisodesKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj8 = scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj9 = scope.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj10 = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                PremiumEntitlementAuthorizer premiumEntitlementAuthorizer = (PremiumEntitlementAuthorizer) scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                return new EpisodesViewModel((EpisodesKey) obj, (GetEpisodesForAnimeUseCase) obj2, (GetAnimeByIdUseCase) obj3, (GetEpisodeLanguagesForAnimeUseCase) obj4, (ObserveViewedEpisodesUseCase) obj5, (MarkEpisodeViewedUseCase) obj6, (UnmarkEpisodeViewedUseCase) obj7, (UserListsRepository) obj8, (QueueDownloadUseCase) obj9, (DownloadRepository) obj10, premiumEntitlementAuthorizer);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv7 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv7 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv7 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv7 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv7, Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), (Qualifier) null, function8, kind$iv$iv$iv$iv$iv$iv7, secondaryTypes$iv$iv$iv$iv$iv$iv7, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv7);
        $this$module.indexPrimaryType(factoryInstanceFactory7);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory7), (Function1) null);
        Function2<Scope, ParametersHolder, LanguageSelectionViewModel> function9 = new Function2<Scope, ParametersHolder, LanguageSelectionViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$8
            private static LanguageSelectionViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetAvailableLanguagesByAnimeNumberUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(CanDownloadMoreUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(IsEpisodeDownloadedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj8 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj9 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj10 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                Object obj11 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj12 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj13 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                ChristmasGiftGate p13 = (ChristmasGiftGate) $this$viewModel.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null);
                ApplicationScope p12 = (ApplicationScope) obj13;
                AppSettingsRepository p11 = (AppSettingsRepository) obj12;
                PremiumEntitlementAuthorizer p10 = (PremiumEntitlementAuthorizer) obj11;
                AuthRepository p9 = (AuthRepository) obj10;
                DownloadRepository p8 = (DownloadRepository) obj9;
                EpisodeRepository p7 = (EpisodeRepository) obj8;
                SessionManager p6 = (SessionManager) obj7;
                QueueDownloadUseCase p5 = (QueueDownloadUseCase) obj6;
                IsEpisodeDownloadedUseCase p4 = (IsEpisodeDownloadedUseCase) obj5;
                CanDownloadMoreUseCase p3 = (CanDownloadMoreUseCase) obj4;
                GetAvailableLanguagesByAnimeNumberUseCase p2 = (GetAvailableLanguagesByAnimeNumberUseCase) obj3;
                GetAnimeByIdUseCase p1 = (GetAnimeByIdUseCase) obj2;
                LanguageSelectionKey p0 = (LanguageSelectionKey) obj;
                return new LanguageSelectionViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(GetAvailableLanguagesByAnimeNumberUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(CanDownloadMoreUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(IsEpisodeDownloadedUseCase.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj8 = scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj9 = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj10 = scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                Object obj11 = scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj12 = scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj13 = scope.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                ChristmasGiftGate christmasGiftGate = (ChristmasGiftGate) scope.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null);
                return new LanguageSelectionViewModel((LanguageSelectionKey) obj, (GetAnimeByIdUseCase) obj2, (GetAvailableLanguagesByAnimeNumberUseCase) obj3, (CanDownloadMoreUseCase) obj4, (IsEpisodeDownloadedUseCase) obj5, (QueueDownloadUseCase) obj6, (SessionManager) obj7, (EpisodeRepository) obj8, (DownloadRepository) obj9, (AuthRepository) obj10, (PremiumEntitlementAuthorizer) obj11, (AppSettingsRepository) obj12, (ApplicationScope) obj13, christmasGiftGate);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv8 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv8 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv8 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv8 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv8, Reflection.getOrCreateKotlinClass(LanguageSelectionViewModel.class), (Qualifier) null, function9, kind$iv$iv$iv$iv$iv$iv8, secondaryTypes$iv$iv$iv$iv$iv$iv8, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv8);
        $this$module.indexPrimaryType(factoryInstanceFactory8);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory8), (Function1) null);
        Function2 definition$iv$iv = SharedModulesKt::viewModelModule$lambda$0$8;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(StreamCache.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2 definition$iv$iv2 = SharedModulesKt::viewModelModule$lambda$0$9;
        Qualifier scopeQualifier$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(StreamExtractor.class), (Qualifier) null, definition$iv$iv2, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(def$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory2);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory2);
        }
        new KoinDefinition($this$module, singleInstanceFactory2);
        Function2<Scope, ParametersHolder, PlayerViewModel> function10 = new Function2<Scope, ParametersHolder, PlayerViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$9
            private static PlayerViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PlayerKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj7 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj8 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(StreamExtractor.class), (Qualifier) null, (Function0) null);
                Object obj9 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PlatformPlayer.class), (Qualifier) null, (Function0) null);
                Object obj10 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null);
                Object obj11 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj12 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj13 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                Object obj14 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(EpisodeAdGateManager.class), (Qualifier) null, (Function0) null);
                Object obj15 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                Object obj16 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null);
                Object obj17 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(StreamCache.class), (Qualifier) null, (Function0) null);
                ChristmasGiftGate p17 = (ChristmasGiftGate) $this$viewModel.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null);
                StreamCache p16 = (StreamCache) obj17;
                NetworkMonitor p15 = (NetworkMonitor) obj16;
                ApplicationScope p14 = (ApplicationScope) obj15;
                EpisodeAdGateManager p13 = (EpisodeAdGateManager) obj14;
                AuthRepository p12 = (AuthRepository) obj13;
                PremiumEntitlementAuthorizer p11 = (PremiumEntitlementAuthorizer) obj12;
                SessionManager p10 = (SessionManager) obj11;
                AdManager p9 = (AdManager) obj10;
                PlatformPlayer p8 = (PlatformPlayer) obj9;
                StreamExtractor p7 = (StreamExtractor) obj8;
                DownloadRepository p6 = (DownloadRepository) obj7;
                AppSettingsRepository p5 = (AppSettingsRepository) obj6;
                UserListsRepository p4 = (UserListsRepository) obj5;
                EpisodeRepository p3 = (EpisodeRepository) obj4;
                AnimeRepository p2 = (AnimeRepository) obj3;
                PlayerRepository p1 = (PlayerRepository) obj2;
                PlayerKey p0 = (PlayerKey) obj;
                return new PlayerViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(PlayerKey.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj7 = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj8 = scope.get(Reflection.getOrCreateKotlinClass(StreamExtractor.class), (Qualifier) null, (Function0) null);
                Object obj9 = scope.get(Reflection.getOrCreateKotlinClass(PlatformPlayer.class), (Qualifier) null, (Function0) null);
                Object obj10 = scope.get(Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null);
                Object obj11 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj12 = scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj13 = scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                Object obj14 = scope.get(Reflection.getOrCreateKotlinClass(EpisodeAdGateManager.class), (Qualifier) null, (Function0) null);
                Object obj15 = scope.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null);
                Object obj16 = scope.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null);
                Object obj17 = scope.get(Reflection.getOrCreateKotlinClass(StreamCache.class), (Qualifier) null, (Function0) null);
                ChristmasGiftGate christmasGiftGate = (ChristmasGiftGate) scope.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null);
                return new PlayerViewModel((PlayerKey) obj, (PlayerRepository) obj2, (AnimeRepository) obj3, (EpisodeRepository) obj4, (UserListsRepository) obj5, (AppSettingsRepository) obj6, (DownloadRepository) obj7, (StreamExtractor) obj8, (PlatformPlayer) obj9, (AdManager) obj10, (SessionManager) obj11, (PremiumEntitlementAuthorizer) obj12, (AuthRepository) obj13, (EpisodeAdGateManager) obj14, (ApplicationScope) obj15, (NetworkMonitor) obj16, (StreamCache) obj17, christmasGiftGate);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv9 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv9 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv9 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv9 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv9, Reflection.getOrCreateKotlinClass(PlayerViewModel.class), (Qualifier) null, function10, kind$iv$iv$iv$iv$iv$iv9, secondaryTypes$iv$iv$iv$iv$iv$iv9, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv9);
        $this$module.indexPrimaryType(factoryInstanceFactory9);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory9), (Function1) null);
        Function2<Scope, ParametersHolder, AuthViewModel> function11 = new Function2<Scope, ParametersHolder, AuthViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$10
            private static AuthViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(LoginUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(RegisterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(RequestPasswordCodeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(RestorePasswordUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SavedAccountsManager.class), (Qualifier) null, (Function0) null);
                AuthRepository p6 = (AuthRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                SavedAccountsManager p5 = (SavedAccountsManager) obj6;
                SessionManager p4 = (SessionManager) obj5;
                RestorePasswordUseCase p3 = (RestorePasswordUseCase) obj4;
                RequestPasswordCodeUseCase p2 = (RequestPasswordCodeUseCase) obj3;
                RegisterUseCase p1 = (RegisterUseCase) obj2;
                LoginUseCase p0 = (LoginUseCase) obj;
                return new AuthViewModel(p0, p1, p2, p3, p4, p5, p6);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(LoginUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(RegisterUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(RequestPasswordCodeUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(RestorePasswordUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(SavedAccountsManager.class), (Qualifier) null, (Function0) null);
                AuthRepository authRepository = (AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new AuthViewModel((LoginUseCase) obj, (RegisterUseCase) obj2, (RequestPasswordCodeUseCase) obj3, (RestorePasswordUseCase) obj4, (SessionManager) obj5, (SavedAccountsManager) obj6, authRepository);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv10 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv10 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv10 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv10 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv10, Reflection.getOrCreateKotlinClass(AuthViewModel.class), (Qualifier) null, function11, kind$iv$iv$iv$iv$iv$iv10, secondaryTypes$iv$iv$iv$iv$iv$iv10, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv10);
        $this$module.indexPrimaryType(factoryInstanceFactory10);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory10), (Function1) null);
        Function2<Scope, ParametersHolder, ProfileViewModel> function12 = new Function2<Scope, ParametersHolder, ProfileViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$11
            private static ProfileViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(UpdateProfileUseCase.class), (Qualifier) null, (Function0) null);
                AuthRepository p3 = (AuthRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                UpdateProfileUseCase p2 = (UpdateProfileUseCase) obj3;
                UserListsRepository p1 = (UserListsRepository) obj2;
                SessionManager p0 = (SessionManager) obj;
                return new ProfileViewModel(p0, p1, p2, p3);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(UpdateProfileUseCase.class), (Qualifier) null, (Function0) null);
                AuthRepository authRepository = (AuthRepository) scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null);
                return new ProfileViewModel((SessionManager) obj, (UserListsRepository) obj2, (UpdateProfileUseCase) obj3, authRepository);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv11 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv11 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv11 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv11 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv11, Reflection.getOrCreateKotlinClass(ProfileViewModel.class), (Qualifier) null, function12, kind$iv$iv$iv$iv$iv$iv11, secondaryTypes$iv$iv$iv$iv$iv$iv11, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv11);
        $this$module.indexPrimaryType(factoryInstanceFactory11);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory11), (Function1) null);
        Function2<Scope, ParametersHolder, ProfileListViewModel> function13 = new Function2<Scope, ParametersHolder, ProfileListViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$12
            private static ProfileListViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ProfileListKey.class), (Qualifier) null, (Function0) null);
                UserListsRepository p1 = (UserListsRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                ProfileListKey p0 = (ProfileListKey) obj;
                return new ProfileListViewModel(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(ProfileListKey.class), (Qualifier) null, (Function0) null);
                return new ProfileListViewModel((ProfileListKey) obj, (UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv12 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv12 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv12 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv12 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv12, Reflection.getOrCreateKotlinClass(ProfileListViewModel.class), (Qualifier) null, function13, kind$iv$iv$iv$iv$iv$iv12, secondaryTypes$iv$iv$iv$iv$iv$iv12, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv12);
        $this$module.indexPrimaryType(factoryInstanceFactory12);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory12), (Function1) null);
        Function2<Scope, ParametersHolder, DownloadsViewModel> function14 = new Function2<Scope, ParametersHolder, DownloadsViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$13
            private static DownloadsViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ObserveAllDownloadsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PauseDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(ResumeDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DeleteDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                UserListsRepository p6 = (UserListsRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                SessionManager p5 = (SessionManager) obj6;
                DownloadRepository p4 = (DownloadRepository) obj5;
                DeleteDownloadUseCase p3 = (DeleteDownloadUseCase) obj4;
                ResumeDownloadUseCase p2 = (ResumeDownloadUseCase) obj3;
                PauseDownloadUseCase p1 = (PauseDownloadUseCase) obj2;
                ObserveAllDownloadsUseCase p0 = (ObserveAllDownloadsUseCase) obj;
                return new DownloadsViewModel(p0, p1, p2, p3, p4, p5, p6);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(ObserveAllDownloadsUseCase.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(PauseDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(ResumeDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(DeleteDownloadUseCase.class), (Qualifier) null, (Function0) null);
                Object obj5 = scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null);
                Object obj6 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                UserListsRepository userListsRepository = (UserListsRepository) scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null);
                return new DownloadsViewModel((ObserveAllDownloadsUseCase) obj, (PauseDownloadUseCase) obj2, (ResumeDownloadUseCase) obj3, (DeleteDownloadUseCase) obj4, (DownloadRepository) obj5, (SessionManager) obj6, userListsRepository);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv13 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv13 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv13 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv13 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv13, Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), (Qualifier) null, function14, kind$iv$iv$iv$iv$iv$iv13, secondaryTypes$iv$iv$iv$iv$iv$iv13, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv13);
        $this$module.indexPrimaryType(factoryInstanceFactory13);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory13), (Function1) null);
        Function2 definition$iv$iv3 = SharedModulesKt::viewModelModule$lambda$0$15;
        Qualifier scopeQualifier$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(CacheSettingsObserver.class), (Qualifier) null, definition$iv$iv3, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(def$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory3);
        $this$module.prepareForCreationAtStart(singleInstanceFactory3);
        DefinitionBindingKt.onClose(new KoinDefinition($this$module, singleInstanceFactory3), SharedModulesKt::viewModelModule$lambda$0$16);
        Function2<Scope, ParametersHolder, SettingsViewModel> function15 = new Function2<Scope, ParametersHolder, SettingsViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$14
            private static SettingsViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj2 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj3 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj4 = $this$viewModel.get(Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null);
                AppCacheManager p4 = (AppCacheManager) $this$viewModel.get(Reflection.getOrCreateKotlinClass(AppCacheManager.class), (Qualifier) null, (Function0) null);
                AdManager p3 = (AdManager) obj4;
                PremiumEntitlementAuthorizer p2 = (PremiumEntitlementAuthorizer) obj3;
                SessionManager p1 = (SessionManager) obj2;
                AppSettingsRepository p0 = (AppSettingsRepository) obj;
                return new SettingsViewModel(p0, p1, p2, p3, p4);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null);
                Object obj2 = scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
                Object obj3 = scope.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
                Object obj4 = scope.get(Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null);
                AppCacheManager appCacheManager = (AppCacheManager) scope.get(Reflection.getOrCreateKotlinClass(AppCacheManager.class), (Qualifier) null, (Function0) null);
                return new SettingsViewModel((AppSettingsRepository) obj, (SessionManager) obj2, (PremiumEntitlementAuthorizer) obj3, (AdManager) obj4, appCacheManager);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv14 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv14 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv14 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv14 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv14, Reflection.getOrCreateKotlinClass(SettingsViewModel.class), (Qualifier) null, function15, kind$iv$iv$iv$iv$iv$iv14, secondaryTypes$iv$iv$iv$iv$iv$iv14, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv14);
        $this$module.indexPrimaryType(factoryInstanceFactory14);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory14), (Function1) null);
        Function2<Scope, ParametersHolder, GenresViewModel> function16 = new Function2<Scope, ParametersHolder, GenresViewModel>() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$viewModelModule$lambda$0$$inlined$viewModelOf$default$15
            private static GenresViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = $this$viewModel.get(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), (Qualifier) null, (Function0) null);
                GetAnimesByGenreUseCase p1 = (GetAnimesByGenreUseCase) $this$viewModel.get(Reflection.getOrCreateKotlinClass(GetAnimesByGenreUseCase.class), (Qualifier) null, (Function0) null);
                GenreResultsKey p0 = (GenreResultsKey) obj;
                return new GenresViewModel(p0, p1);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$viewModel");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                Object obj = scope.get(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), (Qualifier) null, (Function0) null);
                return new GenresViewModel((GenreResultsKey) obj, (GetAnimesByGenreUseCase) scope.get(Reflection.getOrCreateKotlinClass(GetAnimesByGenreUseCase.class), (Qualifier) null, (Function0) null));
            }
        };
        Qualifier scopeQualifier$iv$iv$iv$iv15 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv$iv15 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv15 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv15 = new BeanDefinition(scopeQualifier$iv$iv$iv$iv15, Reflection.getOrCreateKotlinClass(GenresViewModel.class), (Qualifier) null, function16, kind$iv$iv$iv$iv$iv$iv15, secondaryTypes$iv$iv$iv$iv$iv$iv15, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv15);
        $this$module.indexPrimaryType(factoryInstanceFactory15);
        OptionDSLKt.onOptions(new KoinDefinition($this$module, factoryInstanceFactory15), (Function1) null);
        Function2 definition$iv = SharedModulesKt::viewModelModule$lambda$0$19;
        Qualifier scopeQualifier$iv$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(PointsViewModel.class), (Qualifier) null, definition$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        $this$module.indexPrimaryType(factoryInstanceFactory16);
        new KoinDefinition($this$module, factoryInstanceFactory16);
        return Unit.INSTANCE;
    }

    private static final StreamCache viewModelModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new StreamCache();
    }

    private static final StreamExtractor viewModelModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        SessionManager sessionManager = (SessionManager) $this$single.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null);
        PremiumEntitlementAuthorizer premiumEntitlement = (PremiumEntitlementAuthorizer) $this$single.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null);
        return new StreamExtractorService(((StreamingHttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), (Qualifier) null, (Function0) null)).getClient(), () -> {
            return viewModelModule$lambda$0$9$0(r3, r4);
        });
    }

    private static final boolean viewModelModule$lambda$0$9$0(SessionManager $sessionManager, PremiumEntitlementAuthorizer $premiumEntitlement) {
        return $sessionManager.isLoggedIn() && $premiumEntitlement.hasValidEntitlement();
    }

    private static final CacheSettingsObserver viewModelModule$lambda$0$15(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new CacheSettingsObserver((AppSettingsRepository) $this$single.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null), (AppCacheManager) $this$single.get(Reflection.getOrCreateKotlinClass(AppCacheManager.class), (Qualifier) null, (Function0) null));
    }

    private static final Unit viewModelModule$lambda$0$16(CacheSettingsObserver it) {
        if (it != null) {
            it.close();
        }
        return Unit.INSTANCE;
    }

    private static final PointsViewModel viewModelModule$lambda$0$19(Scope $this$viewModel, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PointsViewModel((AuthRepository) $this$viewModel.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), (Qualifier) null, (Function0) null), (SessionManager) $this$viewModel.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null), (ApplicationScope) $this$viewModel.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null), (NetworkMonitor) $this$viewModel.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null), null, null, 48);
    }

    public static final List<Module> getSharedModules() {
        return sharedModules;
    }

    private static final ApplicationScope repositoryModule$lambda$0$7(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ApplicationScope(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()).plus((CoroutineExceptionHandler) new SharedModulesKt$repositoryModule$lambda$0$7$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key))));
    }
}
