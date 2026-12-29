/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.preferences.core.Preferences
 *  app.cash.sqldelight.db.SqlDriver
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.ktor.client.HttpClient
 *  io.ktor.client.HttpClientConfig
 *  io.ktor.client.plugins.DefaultRequest$DefaultRequestBuilder
 *  io.ktor.client.plugins.DefaultRequestKt
 *  io.ktor.client.plugins.HttpCallValidatorConfig
 *  io.ktor.client.plugins.HttpCallValidatorKt
 *  io.ktor.client.plugins.HttpClientPlugin
 *  io.ktor.client.plugins.HttpTimeoutConfig
 *  io.ktor.client.plugins.HttpTimeoutKt
 *  io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig
 *  io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt
 *  io.ktor.client.plugins.logging.LogLevel
 *  io.ktor.client.plugins.logging.Logger
 *  io.ktor.client.plugins.logging.LoggingConfig
 *  io.ktor.client.plugins.logging.LoggingKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.http.HttpStatusCodeKt
 *  io.ktor.serialization.Configuration
 *  io.ktor.serialization.kotlinx.json.JsonSupportKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.coroutines.jvm.internal.SuspendFunction
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  kotlinx.coroutines.CoroutineExceptionHandler$Key
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonArray
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.json.JsonObject
 *  kotlinx.serialization.json.JsonPrimitive
 *  org.koin.core.definition.BeanDefinition
 *  org.koin.core.definition.Kind
 *  org.koin.core.definition.KoinDefinition
 *  org.koin.core.instance.FactoryInstanceFactory
 *  org.koin.core.instance.InstanceFactory
 *  org.koin.core.instance.SingleInstanceFactory
 *  org.koin.core.module.Module
 *  org.koin.core.module.dsl.OptionDSLKt
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.registry.ScopeRegistry
 *  org.koin.core.scope.Scope
 *  org.koin.dsl.DefinitionBindingKt
 *  org.koin.dsl.ModuleDSLKt
 */
package com.darkdeveloper.kawaiianimes.di;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import app.cash.sqldelight.db.SqlDriver;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseFactoryKt;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.data.remote.logging.SafeNetworkLogger;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.LocalProfileFrame;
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
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.di.HttpClientPurpose;
import com.darkdeveloper.kawaiianimes.di.PlatformHttpClient_desktopKt;
import com.darkdeveloper.kawaiianimes.di.PlatformModule_desktopKt;
import com.darkdeveloper.kawaiianimes.di.SharedModulesKt;
import com.darkdeveloper.kawaiianimes.di.StreamingHttpClient;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import com.darkdeveloper.kawaiianimes.domain.model.User;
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
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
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
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.LoggingConfig;
import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u0011\u0010\n\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0003\"\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2={"networkModule", "Lorg/koin/core/module/Module;", "getNetworkModule", "()Lorg/koin/core/module/Module;", "databaseModule", "getDatabaseModule", "repositoryModule", "getRepositoryModule", "useCaseModule", "getUseCaseModule", "viewModelModule", "getViewModelModule", "sharedModules", "", "getSharedModules", "()Ljava/util/List;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSharedModules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 7 SingleOf.kt\norg/koin/core/module/dsl/SingleOfKt\n+ 8 FactoryOf.kt\norg/koin/core/module/dsl/FactoryOfKt\n+ 9 ViewModelOf.kt\norg/koin/core/module/dsl/ViewModelOfKt\n+ 10 ModuleExt.kt\norg/koin/core/module/dsl/ModuleExtKt\n*L\n1#1,556:1\n149#2,5:557\n149#2,5:562\n149#2,5:567\n149#2,5:572\n149#2,5:577\n149#2,5:774\n149#2,5:779\n149#2,5:784\n149#2,5:885\n149#2,5:890\n149#2,5:895\n149#2,5:904\n149#2,5:909\n149#2,5:914\n149#2,5:919\n149#2,5:924\n149#2,5:929\n149#2,5:4330\n149#2,5:4335\n149#2,5:4340\n149#2,5:4345\n149#2,5:4350\n105#3,6:582\n111#3,5:609\n105#3,6:614\n111#3,5:641\n105#3,6:646\n111#3,5:673\n105#3,6:678\n111#3,5:705\n105#3,6:710\n111#3,5:737\n105#3,6:742\n111#3,5:769\n105#3,6:789\n111#3,5:816\n105#3,6:821\n111#3,5:848\n105#3,6:853\n111#3,5:880\n105#3,6:934\n111#3,5:961\n105#3,6:970\n111#3,5:997\n105#3,6:1006\n111#3,5:1033\n105#3,6:1042\n111#3,5:1069\n105#3,6:1074\n111#3,5:1101\n105#3,6:1110\n111#3,5:1137\n105#3,6:1146\n111#3,5:1173\n105#3,6:1178\n111#3,5:1205\n105#3,6:1210\n111#3,5:1237\n105#3,6:1242\n111#3,5:1269\n105#3,6:1274\n111#3,5:1301\n105#3,6:1310\n111#3,5:1337\n105#3,6:1346\n111#3,5:1373\n105#3,6:1382\n111#3,5:1409\n149#3,14:1418\n163#3,2:1448\n149#3,14:1454\n163#3,2:1484\n149#3,14:1490\n163#3,2:1520\n149#3,14:1526\n163#3,2:1556\n149#3,14:1562\n163#3,2:1592\n149#3,14:1598\n163#3,2:1628\n149#3,14:1634\n163#3,2:1664\n149#3,14:1670\n163#3,2:1700\n149#3,14:1706\n163#3,2:1736\n149#3,14:1742\n163#3,2:1772\n149#3,14:1778\n163#3,2:1808\n149#3,14:1814\n163#3,2:1844\n149#3,14:1850\n163#3,2:1880\n149#3,14:1886\n163#3,2:1916\n149#3,14:1922\n163#3,2:1952\n149#3,14:1958\n163#3,2:1988\n149#3,14:1994\n163#3,2:2024\n149#3,14:2030\n163#3,2:2060\n149#3,14:2066\n163#3,2:2096\n149#3,14:2102\n163#3,2:2132\n149#3,14:2138\n163#3,2:2168\n149#3,14:2174\n163#3,2:2204\n149#3,14:2210\n163#3,2:2240\n149#3,14:2246\n163#3,2:2276\n149#3,14:2282\n163#3,2:2312\n149#3,14:2318\n163#3,2:2348\n149#3,14:2354\n163#3,2:2384\n149#3,14:2390\n163#3,2:2420\n149#3,14:2426\n163#3,2:2456\n149#3,14:2462\n163#3,2:2492\n149#3,14:2498\n163#3,2:2528\n149#3,14:2534\n163#3,2:2564\n149#3,14:2570\n163#3,2:2600\n149#3,14:2606\n163#3,2:2636\n149#3,14:2642\n163#3,2:2672\n149#3,14:2678\n163#3,2:2708\n149#3,14:2714\n163#3,2:2744\n149#3,14:2750\n163#3,2:2780\n149#3,14:2786\n163#3,2:2816\n149#3,14:2822\n163#3,2:2852\n149#3,14:2858\n163#3,2:2888\n149#3,14:2894\n163#3,2:2924\n149#3,14:2930\n163#3,2:2960\n149#3,14:2966\n163#3,2:2996\n149#3,14:3002\n163#3,2:3032\n149#3,14:3038\n163#3,2:3068\n149#3,14:3074\n163#3,2:3104\n149#3,14:3110\n163#3,2:3140\n149#3,14:3146\n163#3,2:3176\n149#3,14:3182\n163#3,2:3212\n149#3,14:3218\n163#3,2:3248\n149#3,14:3254\n163#3,2:3284\n149#3,14:3290\n163#3,2:3320\n149#3,14:3326\n163#3,2:3356\n149#3,14:3362\n163#3,2:3392\n149#3,14:3398\n163#3,2:3428\n149#3,14:3434\n163#3,2:3464\n149#3,14:3470\n163#3,2:3500\n149#3,14:3506\n163#3,2:3536\n149#3,14:3542\n163#3,2:3572\n149#3,14:3578\n163#3,2:3608\n149#3,14:3614\n163#3,2:3644\n149#3,14:3650\n163#3,2:3680\n149#3,14:3686\n163#3,2:3716\n149#3,14:3722\n163#3,2:3752\n149#3,14:3758\n163#3,2:3788\n149#3,14:3794\n163#3,2:3824\n149#3,14:3830\n163#3,2:3860\n149#3,14:3866\n163#3,2:3896\n149#3,14:3902\n163#3,2:3932\n149#3,14:3938\n163#3,2:3968\n149#3,14:3974\n163#3,2:4004\n149#3,14:4010\n163#3,2:4040\n149#3,14:4046\n163#3,2:4076\n149#3,14:4082\n163#3,2:4112\n149#3,14:4118\n163#3,2:4148\n149#3,14:4154\n163#3,2:4184\n149#3,14:4190\n163#3,2:4220\n149#3,14:4226\n163#3,2:4256\n149#3,14:4262\n163#3,2:4292\n149#3,14:4298\n163#3,2:4328\n153#3,10:4364\n163#3,2:4390\n153#3,10:4401\n163#3,2:4427\n153#3,10:4438\n163#3,2:4464\n153#3,10:4475\n163#3,2:4501\n153#3,10:4512\n163#3,2:4538\n153#3,10:4549\n163#3,2:4575\n153#3,10:4586\n163#3,2:4612\n153#3,10:4623\n163#3,2:4649\n105#3,6:4651\n111#3,5:4678\n105#3,6:4683\n111#3,5:4710\n153#3,10:4724\n163#3,2:4750\n153#3,10:4761\n163#3,2:4787\n153#3,10:4798\n163#3,2:4824\n153#3,10:4835\n163#3,2:4861\n153#3,10:4872\n163#3,2:4898\n105#3,6:4900\n111#3,5:4927\n153#3,10:4941\n163#3,2:4967\n153#3,10:4978\n163#3,2:5004\n153#3,10:5011\n163#3,2:5037\n214#4,6:588\n220#4:608\n214#4,6:620\n220#4:640\n214#4,6:652\n220#4:672\n214#4,6:684\n220#4:704\n214#4,6:716\n220#4:736\n214#4,6:748\n220#4:768\n214#4,6:795\n220#4:815\n214#4,6:827\n220#4:847\n214#4,6:859\n220#4:879\n214#4,6:940\n220#4:960\n214#4,6:976\n220#4:996\n214#4,6:1012\n220#4:1032\n214#4,6:1048\n220#4:1068\n214#4,6:1080\n220#4:1100\n214#4,6:1116\n220#4:1136\n214#4,6:1152\n220#4:1172\n214#4,6:1184\n220#4:1204\n214#4,6:1216\n220#4:1236\n214#4,6:1248\n220#4:1268\n214#4,6:1280\n220#4:1300\n214#4,6:1316\n220#4:1336\n214#4,6:1352\n220#4:1372\n214#4,6:1388\n220#4:1408\n229#4:1432\n230#4:1447\n229#4:1468\n230#4:1483\n229#4:1504\n230#4:1519\n229#4:1540\n230#4:1555\n229#4:1576\n230#4:1591\n229#4:1612\n230#4:1627\n229#4:1648\n230#4:1663\n229#4:1684\n230#4:1699\n229#4:1720\n230#4:1735\n229#4:1756\n230#4:1771\n229#4:1792\n230#4:1807\n229#4:1828\n230#4:1843\n229#4:1864\n230#4:1879\n229#4:1900\n230#4:1915\n229#4:1936\n230#4:1951\n229#4:1972\n230#4:1987\n229#4:2008\n230#4:2023\n229#4:2044\n230#4:2059\n229#4:2080\n230#4:2095\n229#4:2116\n230#4:2131\n229#4:2152\n230#4:2167\n229#4:2188\n230#4:2203\n229#4:2224\n230#4:2239\n229#4:2260\n230#4:2275\n229#4:2296\n230#4:2311\n229#4:2332\n230#4:2347\n229#4:2368\n230#4:2383\n229#4:2404\n230#4:2419\n229#4:2440\n230#4:2455\n229#4:2476\n230#4:2491\n229#4:2512\n230#4:2527\n229#4:2548\n230#4:2563\n229#4:2584\n230#4:2599\n229#4:2620\n230#4:2635\n229#4:2656\n230#4:2671\n229#4:2692\n230#4:2707\n229#4:2728\n230#4:2743\n229#4:2764\n230#4:2779\n229#4:2800\n230#4:2815\n229#4:2836\n230#4:2851\n229#4:2872\n230#4:2887\n229#4:2908\n230#4:2923\n229#4:2944\n230#4:2959\n229#4:2980\n230#4:2995\n229#4:3016\n230#4:3031\n229#4:3052\n230#4:3067\n229#4:3088\n230#4:3103\n229#4:3124\n230#4:3139\n229#4:3160\n230#4:3175\n229#4:3196\n230#4:3211\n229#4:3232\n230#4:3247\n229#4:3268\n230#4:3283\n229#4:3304\n230#4:3319\n229#4:3340\n230#4:3355\n229#4:3376\n230#4:3391\n229#4:3412\n230#4:3427\n229#4:3448\n230#4:3463\n229#4:3484\n230#4:3499\n229#4:3520\n230#4:3535\n229#4:3556\n230#4:3571\n229#4:3592\n230#4:3607\n229#4:3628\n230#4:3643\n229#4:3664\n230#4:3679\n229#4:3700\n230#4:3715\n229#4:3736\n230#4:3751\n229#4:3772\n230#4:3787\n229#4:3808\n230#4:3823\n229#4:3844\n230#4:3859\n229#4:3880\n230#4:3895\n229#4:3916\n230#4:3931\n229#4:3952\n230#4:3967\n229#4:3988\n230#4:4003\n229#4:4024\n230#4:4039\n229#4:4060\n230#4:4075\n229#4:4096\n230#4:4111\n229#4:4132\n230#4:4147\n229#4:4168\n230#4:4183\n229#4:4204\n230#4:4219\n229#4:4240\n230#4:4255\n229#4:4276\n230#4:4291\n229#4:4312\n230#4:4327\n229#4:4374\n230#4:4389\n229#4:4411\n230#4:4426\n229#4:4448\n230#4:4463\n229#4:4485\n230#4:4500\n229#4:4522\n230#4:4537\n229#4:4559\n230#4:4574\n229#4:4596\n230#4:4611\n229#4:4633\n230#4:4648\n214#4,6:4657\n220#4:4677\n214#4,6:4689\n220#4:4709\n229#4:4734\n230#4:4749\n229#4:4771\n230#4:4786\n229#4:4808\n230#4:4823\n229#4:4845\n230#4:4860\n229#4:4882\n230#4:4897\n214#4,6:4906\n220#4:4926\n229#4:4951\n230#4:4966\n229#4:4988\n230#4:5003\n229#4:5021\n230#4:5036\n150#5,14:594\n150#5,14:626\n150#5,14:658\n150#5,14:690\n150#5,14:722\n150#5,14:754\n150#5,14:801\n150#5,14:833\n150#5,14:865\n150#5,14:946\n150#5,14:982\n150#5,14:1018\n150#5,14:1054\n150#5,14:1086\n150#5,14:1122\n150#5,14:1158\n150#5,14:1190\n150#5,14:1222\n150#5,14:1254\n150#5,14:1286\n150#5,14:1322\n150#5,14:1358\n150#5,14:1394\n150#5,14:1433\n150#5,14:1469\n150#5,14:1505\n150#5,14:1541\n150#5,14:1577\n150#5,14:1613\n150#5,14:1649\n150#5,14:1685\n150#5,14:1721\n150#5,14:1757\n150#5,14:1793\n150#5,14:1829\n150#5,14:1865\n150#5,14:1901\n150#5,14:1937\n150#5,14:1973\n150#5,14:2009\n150#5,14:2045\n150#5,14:2081\n150#5,14:2117\n150#5,14:2153\n150#5,14:2189\n150#5,14:2225\n150#5,14:2261\n150#5,14:2297\n150#5,14:2333\n150#5,14:2369\n150#5,14:2405\n150#5,14:2441\n150#5,14:2477\n150#5,14:2513\n150#5,14:2549\n150#5,14:2585\n150#5,14:2621\n150#5,14:2657\n150#5,14:2693\n150#5,14:2729\n150#5,14:2765\n150#5,14:2801\n150#5,14:2837\n150#5,14:2873\n150#5,14:2909\n150#5,14:2945\n150#5,14:2981\n150#5,14:3017\n150#5,14:3053\n150#5,14:3089\n150#5,14:3125\n150#5,14:3161\n150#5,14:3197\n150#5,14:3233\n150#5,14:3269\n150#5,14:3305\n150#5,14:3341\n150#5,14:3377\n150#5,14:3413\n150#5,14:3449\n150#5,14:3485\n150#5,14:3521\n150#5,14:3557\n150#5,14:3593\n150#5,14:3629\n150#5,14:3665\n150#5,14:3701\n150#5,14:3737\n150#5,14:3773\n150#5,14:3809\n150#5,14:3845\n150#5,14:3881\n150#5,14:3917\n150#5,14:3953\n150#5,14:3989\n150#5,14:4025\n150#5,14:4061\n150#5,14:4097\n150#5,14:4133\n150#5,14:4169\n150#5,14:4205\n150#5,14:4241\n150#5,14:4277\n150#5,14:4313\n150#5,14:4375\n150#5,14:4412\n150#5,14:4449\n150#5,14:4486\n150#5,14:4523\n150#5,14:4560\n150#5,14:4597\n150#5,14:4634\n150#5,14:4663\n150#5,14:4695\n150#5,14:4735\n150#5,14:4772\n150#5,14:4809\n150#5,14:4846\n150#5,14:4883\n150#5,14:4912\n150#5,14:4952\n150#5,14:4989\n150#5,14:5022\n56#6,4:900\n55#7,4:966\n47#7,4:1002\n63#7,4:1038\n79#7,4:1106\n47#7,4:1142\n95#7,4:1306\n55#7,4:1342\n47#7,4:1378\n47#8,4:1414\n47#8,4:1450\n47#8,4:1486\n47#8,4:1522\n47#8,4:1558\n47#8,4:1594\n47#8,4:1630\n47#8,4:1666\n47#8,4:1702\n47#8,4:1738\n47#8,4:1774\n47#8,4:1810\n47#8,4:1846\n47#8,4:1882\n47#8,4:1918\n47#8,4:1954\n47#8,4:1990\n47#8,4:2026\n47#8,4:2062\n47#8,4:2098\n47#8,4:2134\n47#8,4:2170\n47#8,4:2206\n47#8,4:2242\n47#8,4:2278\n47#8,4:2314\n47#8,4:2350\n47#8,4:2386\n47#8,4:2422\n47#8,4:2458\n47#8,4:2494\n47#8,4:2530\n47#8,4:2566\n47#8,4:2602\n47#8,4:2638\n47#8,4:2674\n47#8,4:2710\n47#8,4:2746\n47#8,4:2782\n47#8,4:2818\n47#8,4:2854\n47#8,4:2890\n47#8,4:2926\n47#8,4:2962\n47#8,4:2998\n47#8,4:3034\n47#8,4:3070\n47#8,4:3106\n47#8,4:3142\n47#8,4:3178\n47#8,4:3214\n47#8,4:3250\n47#8,4:3286\n47#8,4:3322\n47#8,4:3358\n47#8,4:3394\n47#8,4:3430\n47#8,4:3466\n47#8,4:3502\n47#8,4:3538\n47#8,4:3574\n47#8,4:3610\n47#8,4:3646\n47#8,4:3682\n47#8,4:3718\n47#8,4:3754\n47#8,4:3790\n47#8,4:3826\n47#8,4:3862\n47#8,4:3898\n47#8,4:3934\n47#8,4:3970\n47#8,4:4006\n47#8,4:4042\n47#8,4:4078\n47#8,4:4114\n55#8,4:4150\n55#8,4:4186\n47#8,4:4222\n55#8,4:4258\n47#8,4:4294\n216#9,4:4355\n200#9,4:4392\n104#9,4:4429\n64#9,4:4466\n48#9,4:4503\n88#9,4:4540\n128#9,4:4577\n152#9,4:4614\n184#9,4:4715\n96#9,4:4752\n72#9,4:4789\n56#9,4:4826\n96#9,4:4863\n80#9,4:4932\n56#9,4:4969\n33#10,5:4359\n33#10,5:4396\n33#10,5:4433\n33#10,5:4470\n33#10,5:4507\n33#10,5:4544\n33#10,5:4581\n33#10,5:4618\n33#10,5:4719\n33#10,5:4756\n33#10,5:4793\n33#10,5:4830\n33#10,5:4867\n33#10,5:4936\n33#10,5:4973\n33#10,5:5006\n*S KotlinDebug\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n*L\n195#1:557,5\n196#1:562,5\n212#1:567,5\n334#1:572,5\n335#1:577,5\n340#1:774,5\n341#1:779,5\n342#1:784,5\n349#1:885,5\n358#1:890,5\n359#1:895,5\n381#1:904,5\n382#1:909,5\n383#1:914,5\n384#1:919,5\n400#1:924,5\n404#1:929,5\n529#1:4330,5\n530#1:4335,5\n531#1:4340,5\n540#1:4345,5\n543#1:4350,5\n191#1:582,6\n191#1:609,5\n194#1:614,6\n194#1:641,5\n206#1:646,6\n206#1:673,5\n310#1:678,6\n310#1:705,5\n334#1:710,6\n334#1:737,5\n335#1:742,6\n335#1:769,5\n340#1:789,6\n340#1:816,5\n341#1:821,6\n341#1:848,5\n342#1:853,6\n342#1:880,5\n347#1:934,6\n347#1:961,5\n353#1:970,6\n353#1:997,5\n354#1:1006,6\n354#1:1033,5\n355#1:1042,6\n355#1:1069,5\n356#1:1074,6\n356#1:1101,5\n362#1:1110,6\n362#1:1137,5\n363#1:1146,6\n363#1:1173,5\n366#1:1178,6\n366#1:1205,5\n380#1:1210,6\n380#1:1237,5\n399#1:1242,6\n399#1:1269,5\n404#1:1274,6\n404#1:1301,5\n407#1:1310,6\n407#1:1337,5\n410#1:1346,6\n410#1:1373,5\n413#1:1382,6\n413#1:1409,5\n420#1:1418,14\n420#1:1448,2\n421#1:1454,14\n421#1:1484,2\n422#1:1490,14\n422#1:1520,2\n423#1:1526,14\n423#1:1556,2\n424#1:1562,14\n424#1:1592,2\n425#1:1598,14\n425#1:1628,2\n426#1:1634,14\n426#1:1664,2\n427#1:1670,14\n427#1:1700,2\n428#1:1706,14\n428#1:1736,2\n429#1:1742,14\n429#1:1772,2\n430#1:1778,14\n430#1:1808,2\n431#1:1814,14\n431#1:1844,2\n432#1:1850,14\n432#1:1880,2\n433#1:1886,14\n433#1:1916,2\n434#1:1922,14\n434#1:1952,2\n435#1:1958,14\n435#1:1988,2\n436#1:1994,14\n436#1:2024,2\n437#1:2030,14\n437#1:2060,2\n438#1:2066,14\n438#1:2096,2\n439#1:2102,14\n439#1:2132,2\n442#1:2138,14\n442#1:2168,2\n443#1:2174,14\n443#1:2204,2\n444#1:2210,14\n444#1:2240,2\n447#1:2246,14\n447#1:2276,2\n448#1:2282,14\n448#1:2312,2\n449#1:2318,14\n449#1:2348,2\n450#1:2354,14\n450#1:2384,2\n451#1:2390,14\n451#1:2420,2\n452#1:2426,14\n452#1:2456,2\n455#1:2462,14\n455#1:2492,2\n456#1:2498,14\n456#1:2528,2\n457#1:2534,14\n457#1:2564,2\n458#1:2570,14\n458#1:2600,2\n459#1:2606,14\n459#1:2636,2\n460#1:2642,14\n460#1:2672,2\n461#1:2678,14\n461#1:2708,2\n464#1:2714,14\n464#1:2744,2\n465#1:2750,14\n465#1:2780,2\n466#1:2786,14\n466#1:2816,2\n469#1:2822,14\n469#1:2852,2\n470#1:2858,14\n470#1:2888,2\n471#1:2894,14\n471#1:2924,2\n472#1:2930,14\n472#1:2960,2\n473#1:2966,14\n473#1:2996,2\n474#1:3002,14\n474#1:3032,2\n475#1:3038,14\n475#1:3068,2\n476#1:3074,14\n476#1:3104,2\n477#1:3110,14\n477#1:3140,2\n478#1:3146,14\n478#1:3176,2\n479#1:3182,14\n479#1:3212,2\n480#1:3218,14\n480#1:3248,2\n481#1:3254,14\n481#1:3284,2\n482#1:3290,14\n482#1:3320,2\n483#1:3326,14\n483#1:3356,2\n484#1:3362,14\n484#1:3392,2\n485#1:3398,14\n485#1:3428,2\n486#1:3434,14\n486#1:3464,2\n487#1:3470,14\n487#1:3500,2\n488#1:3506,14\n488#1:3536,2\n489#1:3542,14\n489#1:3572,2\n490#1:3578,14\n490#1:3608,2\n491#1:3614,14\n491#1:3644,2\n492#1:3650,14\n492#1:3680,2\n493#1:3686,14\n493#1:3716,2\n494#1:3722,14\n494#1:3752,2\n495#1:3758,14\n495#1:3788,2\n496#1:3794,14\n496#1:3824,2\n497#1:3830,14\n497#1:3860,2\n498#1:3866,14\n498#1:3896,2\n501#1:3902,14\n501#1:3932,2\n502#1:3938,14\n502#1:3968,2\n503#1:3974,14\n503#1:4004,2\n504#1:4010,14\n504#1:4040,2\n505#1:4046,14\n505#1:4076,2\n506#1:4082,14\n506#1:4112,2\n507#1:4118,14\n507#1:4148,2\n508#1:4154,14\n508#1:4184,2\n509#1:4190,14\n509#1:4220,2\n510#1:4226,14\n510#1:4256,2\n511#1:4262,14\n511#1:4292,2\n512#1:4298,14\n512#1:4328,2\n517#1:4364,10\n517#1:4390,2\n518#1:4401,10\n518#1:4427,2\n519#1:4438,10\n519#1:4464,2\n520#1:4475,10\n520#1:4501,2\n521#1:4512,10\n521#1:4538,2\n522#1:4549,10\n522#1:4575,2\n523#1:4586,10\n523#1:4612,2\n524#1:4623,10\n524#1:4649,2\n527#1:4651,6\n527#1:4678,5\n528#1:4683,6\n528#1:4710,5\n535#1:4724,10\n535#1:4750,2\n536#1:4761,10\n536#1:4787,2\n537#1:4798,10\n537#1:4824,2\n538#1:4835,10\n538#1:4861,2\n539#1:4872,10\n539#1:4898,2\n540#1:4900,6\n540#1:4927,5\n541#1:4941,10\n541#1:4967,2\n542#1:4978,10\n542#1:5004,2\n543#1:5011,10\n543#1:5037,2\n191#1:588,6\n191#1:608\n194#1:620,6\n194#1:640\n206#1:652,6\n206#1:672\n310#1:684,6\n310#1:704\n334#1:716,6\n334#1:736\n335#1:748,6\n335#1:768\n340#1:795,6\n340#1:815\n341#1:827,6\n341#1:847\n342#1:859,6\n342#1:879\n347#1:940,6\n347#1:960\n353#1:976,6\n353#1:996\n354#1:1012,6\n354#1:1032\n355#1:1048,6\n355#1:1068\n356#1:1080,6\n356#1:1100\n362#1:1116,6\n362#1:1136\n363#1:1152,6\n363#1:1172\n366#1:1184,6\n366#1:1204\n380#1:1216,6\n380#1:1236\n399#1:1248,6\n399#1:1268\n404#1:1280,6\n404#1:1300\n407#1:1316,6\n407#1:1336\n410#1:1352,6\n410#1:1372\n413#1:1388,6\n413#1:1408\n420#1:1432\n420#1:1447\n421#1:1468\n421#1:1483\n422#1:1504\n422#1:1519\n423#1:1540\n423#1:1555\n424#1:1576\n424#1:1591\n425#1:1612\n425#1:1627\n426#1:1648\n426#1:1663\n427#1:1684\n427#1:1699\n428#1:1720\n428#1:1735\n429#1:1756\n429#1:1771\n430#1:1792\n430#1:1807\n431#1:1828\n431#1:1843\n432#1:1864\n432#1:1879\n433#1:1900\n433#1:1915\n434#1:1936\n434#1:1951\n435#1:1972\n435#1:1987\n436#1:2008\n436#1:2023\n437#1:2044\n437#1:2059\n438#1:2080\n438#1:2095\n439#1:2116\n439#1:2131\n442#1:2152\n442#1:2167\n443#1:2188\n443#1:2203\n444#1:2224\n444#1:2239\n447#1:2260\n447#1:2275\n448#1:2296\n448#1:2311\n449#1:2332\n449#1:2347\n450#1:2368\n450#1:2383\n451#1:2404\n451#1:2419\n452#1:2440\n452#1:2455\n455#1:2476\n455#1:2491\n456#1:2512\n456#1:2527\n457#1:2548\n457#1:2563\n458#1:2584\n458#1:2599\n459#1:2620\n459#1:2635\n460#1:2656\n460#1:2671\n461#1:2692\n461#1:2707\n464#1:2728\n464#1:2743\n465#1:2764\n465#1:2779\n466#1:2800\n466#1:2815\n469#1:2836\n469#1:2851\n470#1:2872\n470#1:2887\n471#1:2908\n471#1:2923\n472#1:2944\n472#1:2959\n473#1:2980\n473#1:2995\n474#1:3016\n474#1:3031\n475#1:3052\n475#1:3067\n476#1:3088\n476#1:3103\n477#1:3124\n477#1:3139\n478#1:3160\n478#1:3175\n479#1:3196\n479#1:3211\n480#1:3232\n480#1:3247\n481#1:3268\n481#1:3283\n482#1:3304\n482#1:3319\n483#1:3340\n483#1:3355\n484#1:3376\n484#1:3391\n485#1:3412\n485#1:3427\n486#1:3448\n486#1:3463\n487#1:3484\n487#1:3499\n488#1:3520\n488#1:3535\n489#1:3556\n489#1:3571\n490#1:3592\n490#1:3607\n491#1:3628\n491#1:3643\n492#1:3664\n492#1:3679\n493#1:3700\n493#1:3715\n494#1:3736\n494#1:3751\n495#1:3772\n495#1:3787\n496#1:3808\n496#1:3823\n497#1:3844\n497#1:3859\n498#1:3880\n498#1:3895\n501#1:3916\n501#1:3931\n502#1:3952\n502#1:3967\n503#1:3988\n503#1:4003\n504#1:4024\n504#1:4039\n505#1:4060\n505#1:4075\n506#1:4096\n506#1:4111\n507#1:4132\n507#1:4147\n508#1:4168\n508#1:4183\n509#1:4204\n509#1:4219\n510#1:4240\n510#1:4255\n511#1:4276\n511#1:4291\n512#1:4312\n512#1:4327\n517#1:4374\n517#1:4389\n518#1:4411\n518#1:4426\n519#1:4448\n519#1:4463\n520#1:4485\n520#1:4500\n521#1:4522\n521#1:4537\n522#1:4559\n522#1:4574\n523#1:4596\n523#1:4611\n524#1:4633\n524#1:4648\n527#1:4657,6\n527#1:4677\n528#1:4689,6\n528#1:4709\n535#1:4734\n535#1:4749\n536#1:4771\n536#1:4786\n537#1:4808\n537#1:4823\n538#1:4845\n538#1:4860\n539#1:4882\n539#1:4897\n540#1:4906,6\n540#1:4926\n541#1:4951\n541#1:4966\n542#1:4988\n542#1:5003\n543#1:5021\n543#1:5036\n191#1:594,14\n194#1:626,14\n206#1:658,14\n310#1:690,14\n334#1:722,14\n335#1:754,14\n340#1:801,14\n341#1:833,14\n342#1:865,14\n347#1:946,14\n353#1:982,14\n354#1:1018,14\n355#1:1054,14\n356#1:1086,14\n362#1:1122,14\n363#1:1158,14\n366#1:1190,14\n380#1:1222,14\n399#1:1254,14\n404#1:1286,14\n407#1:1322,14\n410#1:1358,14\n413#1:1394,14\n420#1:1433,14\n421#1:1469,14\n422#1:1505,14\n423#1:1541,14\n424#1:1577,14\n425#1:1613,14\n426#1:1649,14\n427#1:1685,14\n428#1:1721,14\n429#1:1757,14\n430#1:1793,14\n431#1:1829,14\n432#1:1865,14\n433#1:1901,14\n434#1:1937,14\n435#1:1973,14\n436#1:2009,14\n437#1:2045,14\n438#1:2081,14\n439#1:2117,14\n442#1:2153,14\n443#1:2189,14\n444#1:2225,14\n447#1:2261,14\n448#1:2297,14\n449#1:2333,14\n450#1:2369,14\n451#1:2405,14\n452#1:2441,14\n455#1:2477,14\n456#1:2513,14\n457#1:2549,14\n458#1:2585,14\n459#1:2621,14\n460#1:2657,14\n461#1:2693,14\n464#1:2729,14\n465#1:2765,14\n466#1:2801,14\n469#1:2837,14\n470#1:2873,14\n471#1:2909,14\n472#1:2945,14\n473#1:2981,14\n474#1:3017,14\n475#1:3053,14\n476#1:3089,14\n477#1:3125,14\n478#1:3161,14\n479#1:3197,14\n480#1:3233,14\n481#1:3269,14\n482#1:3305,14\n483#1:3341,14\n484#1:3377,14\n485#1:3413,14\n486#1:3449,14\n487#1:3485,14\n488#1:3521,14\n489#1:3557,14\n490#1:3593,14\n491#1:3629,14\n492#1:3665,14\n493#1:3701,14\n494#1:3737,14\n495#1:3773,14\n496#1:3809,14\n497#1:3845,14\n498#1:3881,14\n501#1:3917,14\n502#1:3953,14\n503#1:3989,14\n504#1:4025,14\n505#1:4061,14\n506#1:4097,14\n507#1:4133,14\n508#1:4169,14\n509#1:4205,14\n510#1:4241,14\n511#1:4277,14\n512#1:4313,14\n517#1:4375,14\n518#1:4412,14\n519#1:4449,14\n520#1:4486,14\n521#1:4523,14\n522#1:4560,14\n523#1:4597,14\n524#1:4634,14\n527#1:4663,14\n528#1:4695,14\n535#1:4735,14\n536#1:4772,14\n537#1:4809,14\n538#1:4846,14\n539#1:4883,14\n540#1:4912,14\n541#1:4952,14\n542#1:4989,14\n543#1:5022,14\n367#1:900,4\n353#1:966,4\n354#1:1002,4\n355#1:1038,4\n362#1:1106,4\n363#1:1142,4\n407#1:1306,4\n410#1:1342,4\n413#1:1378,4\n420#1:1414,4\n421#1:1450,4\n422#1:1486,4\n423#1:1522,4\n424#1:1558,4\n425#1:1594,4\n426#1:1630,4\n427#1:1666,4\n428#1:1702,4\n429#1:1738,4\n430#1:1774,4\n431#1:1810,4\n432#1:1846,4\n433#1:1882,4\n434#1:1918,4\n435#1:1954,4\n436#1:1990,4\n437#1:2026,4\n438#1:2062,4\n439#1:2098,4\n442#1:2134,4\n443#1:2170,4\n444#1:2206,4\n447#1:2242,4\n448#1:2278,4\n449#1:2314,4\n450#1:2350,4\n451#1:2386,4\n452#1:2422,4\n455#1:2458,4\n456#1:2494,4\n457#1:2530,4\n458#1:2566,4\n459#1:2602,4\n460#1:2638,4\n461#1:2674,4\n464#1:2710,4\n465#1:2746,4\n466#1:2782,4\n469#1:2818,4\n470#1:2854,4\n471#1:2890,4\n472#1:2926,4\n473#1:2962,4\n474#1:2998,4\n475#1:3034,4\n476#1:3070,4\n477#1:3106,4\n478#1:3142,4\n479#1:3178,4\n480#1:3214,4\n481#1:3250,4\n482#1:3286,4\n483#1:3322,4\n484#1:3358,4\n485#1:3394,4\n486#1:3430,4\n487#1:3466,4\n488#1:3502,4\n489#1:3538,4\n490#1:3574,4\n491#1:3610,4\n492#1:3646,4\n493#1:3682,4\n494#1:3718,4\n495#1:3754,4\n496#1:3790,4\n497#1:3826,4\n498#1:3862,4\n501#1:3898,4\n502#1:3934,4\n503#1:3970,4\n504#1:4006,4\n505#1:4042,4\n506#1:4078,4\n507#1:4114,4\n508#1:4150,4\n509#1:4186,4\n510#1:4222,4\n511#1:4258,4\n512#1:4294,4\n517#1:4355,4\n518#1:4392,4\n519#1:4429,4\n520#1:4466,4\n521#1:4503,4\n522#1:4540,4\n523#1:4577,4\n524#1:4614,4\n535#1:4715,4\n536#1:4752,4\n537#1:4789,4\n538#1:4826,4\n539#1:4863,4\n541#1:4932,4\n542#1:4969,4\n517#1:4359,5\n518#1:4396,5\n519#1:4433,5\n520#1:4470,5\n521#1:4507,5\n522#1:4544,5\n523#1:4581,5\n524#1:4618,5\n535#1:4719,5\n536#1:4756,5\n537#1:4793,5\n538#1:4830,5\n539#1:4867,5\n541#1:4936,5\n542#1:4973,5\n543#1:5006,5\n*E\n"})
public final class SharedModulesKt {
    private static final Module networkModule = ModuleDSLKt.module$default((boolean)false, SharedModulesKt::networkModule$lambda$0, (int)1, null);
    private static final Module databaseModule = ModuleDSLKt.module$default((boolean)false, SharedModulesKt::databaseModule$lambda$0, (int)1, null);
    private static final Module repositoryModule = ModuleDSLKt.module$default((boolean)false, SharedModulesKt::repositoryModule$lambda$0, (int)1, null);
    private static final Module useCaseModule = ModuleDSLKt.module$default((boolean)false, SharedModulesKt::useCaseModule$lambda$0, (int)1, null);
    private static final Module viewModelModule = ModuleDSLKt.module$default((boolean)false, SharedModulesKt::viewModelModule$lambda$0, (int)1, null);
    private static final List<Module> sharedModules;

    private static Module getNetworkModule() {
        return networkModule;
    }

    private static Module getDatabaseModule() {
        return databaseModule;
    }

    private static Module getRepositoryModule() {
        return repositoryModule;
    }

    private static Module getUseCaseModule() {
        return useCaseModule;
    }

    private static Module getViewModelModule() {
        return viewModelModule;
    }

    public static final List<Module> getSharedModules() {
        return sharedModules;
    }

    /*
     * WARNING - void declaration
     */
    private static final SessionRejections networkModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new SessionRejections();
    }

    /*
     * WARNING - void declaration
     */
    private static final DohRuntimeConfig networkModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Scope scope;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        Scope scope2 = $this$single;
        AppSettingsRepository settingsRepository = (AppSettingsRepository)scope2.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
        scope2 = scope;
        BuildersKt.launch$default((CoroutineScope)((CoroutineScope)scope2.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((AppSettingsRepository)var1_1, null){
            private int label;
            private /* synthetic */ AppSettingsRepository $settingsRepository;
            {
                void var2_2;
                void var1_1;
                this.$settingsRepository = var1_1;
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
                        if (this.$settingsRepository.observeSettings().collect((FlowCollector)networkModule.1.2.1.INSTANCE, (Continuation)this) != object) return Unit.INSTANCE;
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
        return DohRuntimeConfig.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        $this$Json.setLenient(true);
        jsonBuilder.setEncodeDefaults(false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit networkModule$lambda$0$2$1$0(Json $networkJson, ContentNegotiationConfig $this$install) {
        Json json;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$install, (String)"$this$install");
        JsonSupportKt.json$default((Configuration)((Configuration)var1_1), (Json)json, null, (int)2, null);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$1(HttpTimeoutConfig $this$install) {
        HttpTimeoutConfig httpTimeoutConfig;
        Intrinsics.checkNotNullParameter((Object)$this$install, (String)"$this$install");
        $this$install.setRequestTimeoutMillis(Long.valueOf(30000L));
        $this$install.setConnectTimeoutMillis(Long.valueOf(30000L));
        httpTimeoutConfig.setSocketTimeoutMillis(Long.valueOf(30000L));
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$2$1$2(DefaultRequest.DefaultRequestBuilder $this$defaultRequest) {
        DefaultRequest.DefaultRequestBuilder defaultRequestBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$defaultRequest, (String)"$this$defaultRequest");
        defaultRequestBuilder.getHeaders().append("Accept", "application/json");
        return Unit.INSTANCE;
    }

    private static final boolean networkModule$lambda$0$2$1$3$0(String header) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)header, (String)"header");
        return StringsKt.equals((String)header, (String)"Authorization", (boolean)true) || StringsKt.equals((String)header, (String)"Cookie", (boolean)true) || StringsKt.equals((String)string2, (String)"Set-Cookie", (boolean)true);
    }

    private static final Unit networkModule$lambda$0$2$1$3(LoggingConfig $this$install) {
        LoggingConfig loggingConfig;
        Intrinsics.checkNotNullParameter((Object)$this$install, (String)"$this$install");
        $this$install.setLogger((io.ktor.client.plugins.logging.Logger)new SafeNetworkLogger("KtorApi"));
        $this$install.setLevel(LogLevel.NONE);
        LoggingConfig.sanitizeHeader$default((LoggingConfig)loggingConfig, null, SharedModulesKt::networkModule$lambda$0$2$1$3$0, (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit networkModule$lambda$0$2$1$4(Json $networkJson, SessionRejections $sessionRejections, HttpCallValidatorConfig $this$HttpResponseValidator) {
        void var1_1;
        Json json;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$HttpResponseValidator, (String)"$this$HttpResponseValidator");
        var2_2.validateResponse((Function2)new Function2<HttpResponse, Continuation<? super Unit>, Object>(json, (SessionRejections)var1_1, null){
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private Object L$7;
            private Object L$8;
            private Object L$9;
            private Object L$10;
            private Object L$11;
            private Object L$12;
            private Object L$13;
            private InvalidTokenException L$14$5f790d9c;
            private boolean Z$0;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Json $networkJson;
            private /* synthetic */ SessionRejections $sessionRejections;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$networkJson = var1_1;
                this.$sessionRejections = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                block12: {
                    var2_2 = (HttpResponse)this.L$0;
                    var17_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            url = response.getCall().getRequest().getUrl().toString();
                            isOurApi = StringsKt.contains$default((CharSequence)url, (CharSequence)"kawaiianimes.app/api", (boolean)false, (int)2, null);
                            if (!isOurApi || HttpStatusCodeKt.isSuccess((HttpStatusCode)response.getStatus())) break block12;
                            this.L$0 = response;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)url);
                            this.Z$0 = isOurApi;
                            this.label = 1;
                            v0 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)((Continuation)this), (int)1, null);
                            if (v0 == var17_3) {
                                return var17_3;
                            }
                            ** GOTO lbl22
                        }
                        case 1: {
                            isOurApi = this.Z$0;
                            url = (String)this.L$1;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl22:
                            // 2 sources

                            body = (String)v0;
                            try {
                                var6_6 = JsonElementKt.getJsonObject((JsonElement)this.$networkJson.parseToJsonElement(body));
                            }
                            catch (Exception v1) {
                                var6_6 = null;
                            }
                            errorObject = var6_6;
                            msg = ApiErrorPolicyKt.extractApiErrorMessage((JsonElement)errorObject);
                            v2 = errorObject;
                            var9_8 = v2 != null ? (JsonElement)v2.get((Object)"errors") : null;
                            var8_9 = var9_8 instanceof JsonArray != false ? (JsonArray)var9_8 : null;
                            apiError = var8_9 != null && (var9_8 = (JsonElement)CollectionsKt.firstOrNull((List)((List)var8_9))) != null ? JsonElementKt.getJsonObject((JsonElement)var9_8) : null;
                            v3 = apiError;
                            v4 = apiError != null && (v3 = (JsonElement)v3.get((Object)"meta")) != null ? JsonElementKt.getJsonObject((JsonElement)v3) : (apiMeta = null);
                            v5 = errorObject != null && (var10_11 = (JsonElement)errorObject.get((Object)"cd")) != null && (var11_12 = JsonElementKt.getJsonPrimitive((JsonElement)var10_11)) != null && (var12_13 = JsonElementKt.getIntOrNull((JsonPrimitive)var11_12)) != null ? var12_13 : ((v6 = apiMeta) != null && (v6 = (JsonElement)v6.get((Object)"retry_after_seconds")) != null && (v6 = JsonElementKt.getJsonPrimitive((JsonElement)v6)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v6) : (bodyCooldownSeconds = null));
                            if (Intrinsics.areEqual((Object)response.getStatus(), (Object)HttpStatusCode.Companion.getTooManyRequests()) && (v7 = response.getHeaders().get("Retry-After")) != null && (v7 = StringsKt.toIntOrNull((String)v7)) != null) {
                                var13_14 = v7;
                                var14_15 = ((Number)v7).intValue();
                                v8 = var14_15 >= 0 ? var13_14 : null;
                            } else {
                                v8 = null;
                            }
                            headerCooldownSeconds = v8;
                            v9 = new Integer[2];
                            var12_13 = v9;
                            v9[0] = bodyCooldownSeconds;
                            var12_13[1] = headerCooldownSeconds;
                            cooldownSeconds = (Integer)CollectionsKt.maxOrNull((Iterable)CollectionsKt.listOfNotNull((Object[])var12_13));
                            dailyLimit = errorObject != null && (var13_14 = (JsonElement)errorObject.get((Object)"limit")) != null && (var14_16 = JsonElementKt.getJsonPrimitive((JsonElement)var13_14)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)var14_16) : null;
                            earnedToday = errorObject != null && (var14_17 = (JsonElement)errorObject.get((Object)"earned_today")) != null && (var15_19 = JsonElementKt.getJsonPrimitive((JsonElement)var14_17)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)var15_19) : null;
                            leftToday = errorObject != null && (var15_19 = (JsonElement)errorObject.get((Object)"left_today")) != null && (var16_20 = JsonElementKt.getJsonPrimitive((JsonElement)var15_19)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)var16_20) : null;
                            authorization = response.getCall().getRequest().getHeaders().get("Authorization");
                            if (!Intrinsics.areEqual((Object)response.getStatus(), (Object)HttpStatusCode.Companion.getUnauthorized()) || !ApiErrorPolicyKt.isBearerAuthenticatedRequest(authorization)) break;
                            error = new InvalidTokenException(ApiErrorPolicyKt.sanitizeApiErrorMessage(msg, response.getStatus().getValue()));
                            v10 = authorization;
                            if (v10 == null) {
                                body = "Required value was null.";
                                throw new IllegalArgumentException(body.toString());
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)response);
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                            this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                            this.L$3 = SpillingKt.nullOutSpilledVariable((Object)errorObject);
                            this.L$4 = SpillingKt.nullOutSpilledVariable((Object)msg);
                            this.L$5 = SpillingKt.nullOutSpilledVariable((Object)apiError);
                            this.L$6 = SpillingKt.nullOutSpilledVariable((Object)apiMeta);
                            this.L$7 = SpillingKt.nullOutSpilledVariable((Object)bodyCooldownSeconds);
                            this.L$8 = SpillingKt.nullOutSpilledVariable((Object)headerCooldownSeconds);
                            this.L$9 = SpillingKt.nullOutSpilledVariable((Object)cooldownSeconds);
                            this.L$10 = SpillingKt.nullOutSpilledVariable((Object)dailyLimit);
                            this.L$11 = SpillingKt.nullOutSpilledVariable((Object)earnedToday);
                            this.L$12 = SpillingKt.nullOutSpilledVariable((Object)leftToday);
                            this.L$13 = SpillingKt.nullOutSpilledVariable((Object)authorization);
                            this.L$14$5f790d9c = error;
                            this.Z$0 = isOurApi;
                            this.label = 2;
                            if (this.$sessionRejections.reject(StringsKt.trim((CharSequence)StringsKt.substringAfter$default((String)v10, (char)' ', null, (int)2, null)).toString(), error, (Continuation<? super Unit>)((Continuation)this)) == var17_3) {
                                return var17_3;
                            }
                            ** GOTO lbl109
                        }
                        case 2: {
                            error = this.L$14$5f790d9c;
                            (String)this.L$13;
                            (Integer)this.L$12;
                            (Integer)this.L$11;
                            (Integer)this.L$10;
                            (Integer)this.L$9;
                            (Integer)this.L$8;
                            (Integer)this.L$7;
                            (JsonObject)this.L$6;
                            (JsonObject)this.L$5;
                            (String)this.L$4;
                            (JsonObject)this.L$3;
                            (String)this.L$2;
                            (String)this.L$1;
                            ResultKt.throwOnFailure((Object)var1_1);
lbl109:
                            // 2 sources

                            throw error;
                        }
                    }
                    throw new ApiException(ApiErrorPolicyKt.sanitizeApiErrorMessage(msg, response.getStatus().getValue()), var2_2.getStatus().getValue(), cooldownSeconds, dailyLimit, earnedToday, leftToday, (v11 = apiError) != null && (v11 = (JsonElement)v11.get((Object)"code")) != null && (v11 = JsonElementKt.getJsonPrimitive((JsonElement)v11)) != null ? v11.getContent() : null, apiMeta);
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                networkModule.1.3.1.5.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(HttpResponse p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        });
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit networkModule$lambda$0$2$1(Json $networkJson, SessionRejections $sessionRejections, HttpClientConfig $this$createPlatformHttpClient) {
        void var1_1;
        Json json;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$createPlatformHttpClient, (String)"$this$createPlatformHttpClient");
        $this$createPlatformHttpClient.install((HttpClientPlugin)ContentNegotiationKt.getContentNegotiation(), arg_0 -> SharedModulesKt.networkModule$lambda$0$2$1$0($networkJson, arg_0));
        $this$createPlatformHttpClient.install((HttpClientPlugin)HttpTimeoutKt.getHttpTimeout(), SharedModulesKt::networkModule$lambda$0$2$1$1);
        DefaultRequestKt.defaultRequest((HttpClientConfig)$this$createPlatformHttpClient, SharedModulesKt::networkModule$lambda$0$2$1$2);
        $this$createPlatformHttpClient.install((HttpClientPlugin)LoggingKt.getLogging(), SharedModulesKt::networkModule$lambda$0$2$1$3);
        HttpCallValidatorKt.HttpResponseValidator((HttpClientConfig)var2_2, arg_0 -> SharedModulesKt.networkModule$lambda$0$2$1$4(json, (SessionRejections)var1_1, arg_0));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final HttpClient networkModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        Object object;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        Json networkJson = JsonKt.Json$default(null, SharedModulesKt::networkModule$lambda$0$2$0, (int)1, null);
        Object sessionRejections = (SessionRejections)$this$single.get(Reflection.getOrCreateKotlinClass(SessionRejections.class), null, null);
        return PlatformHttpClient_desktopKt.createPlatformHttpClient$default$f62f0e3(null, false, arg_0 -> SharedModulesKt.networkModule$lambda$0$2$1((Json)var1_1, (SessionRejections)object, arg_0), 3);
    }

    private static final Unit networkModule$lambda$0$3$0$0(HttpTimeoutConfig $this$install) {
        HttpTimeoutConfig httpTimeoutConfig;
        Intrinsics.checkNotNullParameter((Object)$this$install, (String)"$this$install");
        $this$install.setRequestTimeoutMillis(Long.valueOf(30000L));
        $this$install.setConnectTimeoutMillis(Long.valueOf(30000L));
        httpTimeoutConfig.setSocketTimeoutMillis(Long.valueOf(30000L));
        return Unit.INSTANCE;
    }

    private static final boolean networkModule$lambda$0$3$0$1$0(String header) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)header, (String)"header");
        return StringsKt.equals((String)header, (String)"Authorization", (boolean)true) || StringsKt.equals((String)header, (String)"Cookie", (boolean)true) || StringsKt.equals((String)string2, (String)"Set-Cookie", (boolean)true);
    }

    private static final Unit networkModule$lambda$0$3$0$1(LoggingConfig $this$install) {
        LoggingConfig loggingConfig;
        Intrinsics.checkNotNullParameter((Object)$this$install, (String)"$this$install");
        $this$install.setLogger((io.ktor.client.plugins.logging.Logger)new SafeNetworkLogger("KtorStreaming"));
        $this$install.setLevel(LogLevel.NONE);
        LoggingConfig.sanitizeHeader$default((LoggingConfig)loggingConfig, null, SharedModulesKt::networkModule$lambda$0$3$0$1$0, (int)1, null);
        return Unit.INSTANCE;
    }

    private static final Unit networkModule$lambda$0$3$0(HttpClientConfig $this$createPlatformHttpClient) {
        HttpClientConfig httpClientConfig;
        Intrinsics.checkNotNullParameter((Object)$this$createPlatformHttpClient, (String)"$this$createPlatformHttpClient");
        $this$createPlatformHttpClient.install((HttpClientPlugin)HttpTimeoutKt.getHttpTimeout(), SharedModulesKt::networkModule$lambda$0$3$0$0);
        httpClientConfig.install((HttpClientPlugin)LoggingKt.getLogging(), SharedModulesKt::networkModule$lambda$0$3$0$1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final StreamingHttpClient networkModule$lambda$0$3(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new StreamingHttpClient(PlatformHttpClient_desktopKt.createPlatformHttpClient(HttpClientPurpose.STREAMING_COMPATIBILITY, true, SharedModulesKt::networkModule$lambda$0$3$0));
    }

    private static final KawaiiApiService networkModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        scope2 = scope;
        return new KawaiiApiService((HttpClient)scope3.get(Reflection.getOrCreateKotlinClass(HttpClient.class), null, null), (CatalogRequestSecurity)scope2.get(Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class), null, null), null, 4);
    }

    /*
     * WARNING - void declaration
     */
    private static final ChristmasGiftGate networkModule$lambda$0$5(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new ChristmasGiftGate((Function1)new SuspendFunction(scope.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, null)){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(Continuation<? super ChristmasGiftResponse> $completion) {
                void var1_1;
                return ((KawaiiApiService)((CallableReference)this).receiver).christmasGift((Continuation<? super ChristmasGiftResponse>)var1_1);
            }
        }, null, 2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit networkModule$lambda$0(Module $this$module) {
        void var2_2;
        void var3_3;
        Module module;
        Module $this$iv;
        Kind kind$iv$iv$iv;
        void definition$iv$iv$iv;
        void scopeQualifier$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = $this$module;
        Function2 definition$iv$iv = SharedModulesKt::networkModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(SessionRejections.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::networkModule$lambda$0$1;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DohRuntimeConfig.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::networkModule$lambda$0$2;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(HttpClient.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::networkModule$lambda$0$3;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::networkModule$lambda$0$4;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = module;
        definition$iv$iv = SharedModulesKt::networkModule$lambda$0$5;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)var3_3, Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition(module2, (InstanceFactory)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final SqlDriver databaseModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        DriverFactory cfr_ignored_0 = (DriverFactory)scope.get(Reflection.getOrCreateKotlinClass(DriverFactory.class), null, null);
        return DriverFactory.createDriver();
    }

    /*
     * WARNING - void declaration
     */
    private static final KawaiiDatabase databaseModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return DatabaseFactoryKt.createKawaiiDatabase((SqlDriver)scope.get(Reflection.getOrCreateKotlinClass(SqlDriver.class), null, null));
    }

    private static final NotificationInbox databaseModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        scope2 = scope;
        return new NotificationInbox((KawaiiDatabase)scope3.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null), (DataStore<Preferences>)((DataStore)scope2.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null)));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit databaseModule$lambda$0(Module $this$module) {
        void var2_2;
        void var3_3;
        Module module;
        Module $this$iv;
        Kind kind$iv$iv$iv;
        void definition$iv$iv$iv;
        void scopeQualifier$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = $this$module;
        Function2 definition$iv$iv = SharedModulesKt::databaseModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(SqlDriver.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::databaseModule$lambda$0$1;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = module;
        definition$iv$iv = SharedModulesKt::databaseModule$lambda$0$2;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)var3_3, Reflection.getOrCreateKotlinClass(NotificationInbox.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition(module2, (InstanceFactory)var2_2);
        return Unit.INSTANCE;
    }

    private static final CatalogStartupCoordinator repositoryModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        Scope scope4 = $this$single;
        scope2 = scope4;
        scope2 = scope;
        return new CatalogStartupCoordinator((CatalogRequestSecurity)scope3.get(Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class), null, null), (ApplicationScope)scope4.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null), (NetworkMonitor)scope2.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), null, null), "https://apiv2.kawaiianimes.app/api");
    }

    private static final AuthRepository repositoryModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        Scope scope4 = $this$single;
        scope2 = scope4;
        Scope scope5 = $this$single;
        scope2 = scope5;
        Scope scope6 = $this$single;
        scope2 = scope6;
        Scope scope7 = $this$single;
        scope2 = scope7;
        scope2 = scope;
        return new AuthRepositoryImpl((KawaiiApiService)scope3.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, null), (DataStore)scope4.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null), (SecureTokenStore)scope5.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), null, null), (ApplicationScope)scope6.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null), null, (SessionRejections)scope7.get(Reflection.getOrCreateKotlinClass(SessionRejections.class), null, null), (RemoteProfileFrames)scope2.get(Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), null, null), 16);
    }

    /*
     * WARNING - void declaration
     */
    private static final ApplicationScope repositoryModule$lambda$0$7(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        $this$single = CoroutineExceptionHandler.Key;
        Scope exceptionHandler = new CoroutineExceptionHandler((CoroutineExceptionHandler.Key)$this$single){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final void handleException(CoroutineContext context, Throwable exception) {
                void var3_3;
                void var2_2;
                Throwable throwable = exception;
                Logger $this$iv = Logger.Companion.withTag("ApplicationScope");
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Error;
                if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                    void var1_1;
                    String string2 = Reflection.getOrCreateKotlinClass(var1_1.getClass()).getSimpleName();
                    if (string2 == null) {
                        string2 = "desconocido";
                    }
                    String cfr_ignored_0 = "Error no controlado: " + string2;
                }
            }
        };
        return new ApplicationScope(CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()).plus((CoroutineContext)scope)));
    }

    /*
     * WARNING - void declaration
     */
    private static final SessionManager repositoryModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Scope scope;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        Scope scope2 = $this$single;
        ApplicationScope scope3 = (ApplicationScope)scope2.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null);
        Scope scope4 = $this$single;
        SessionManager session = new SessionManager((AuthRepository)scope4.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), scope3);
        Scope scope5 = $this$single;
        RemoteProfileFrames frames = (RemoteProfileFrames)scope5.get(Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), null, null);
        NetworkMonitor network = (NetworkMonitor)scope.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), null, null);
        BuildersKt.launch$default((CoroutineScope)((CoroutineScope)var1_1), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(session, network, (RemoteProfileFrames)scope4, null){
            private int label;
            private /* synthetic */ SessionManager $session;
            private /* synthetic */ NetworkMonitor $network;
            private /* synthetic */ RemoteProfileFrames $frames;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$session = var1_1;
                this.$network = var2_2;
                this.$frames = var3_3;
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
                        if (FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.combine((Flow)((Flow)this.$session.getSessionState()), (Flow)((Flow)this.$network.getState()), (Function3)((Function3)new Function3<SessionState, NetworkState, Continuation<? super String>, Object>(null){
                            private int label;
                            private /* synthetic */ SessionState L$0$5f790d9c;
                            private /* synthetic */ NetworkState L$1$5f790d9c;
                            {
                                super(3, (Continuation)var1_1);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void state2;
                                Object object = this.L$0$5f790d9c;
                                NetworkState networkState = this.L$1$5f790d9c;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                SessionState.LoggedIn loggedIn = state2 instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)object : null;
                                User user = loggedIn != null ? loggedIn.getUser() : null;
                                Object object2 = user;
                                if (user != null && (object2 = ((User)object2).getAppearance()) != null && (object2 = ((ProfileAppearance)object2).getAvatarFrameId()) != null) {
                                    void var1_1;
                                    object = object2;
                                    Object it = object2;
                                    if (var1_1.isPremium() > 0 && RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it) && networkState.isAvailable()) {
                                        return object;
                                    }
                                    return null;
                                }
                                return null;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(SessionState p1, NetworkState p2, Continuation<? super String> p3) {
                                void var1_1;
                                SessionState sessionState;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0$5f790d9c = sessionState;
                                var2_2.L$1$5f790d9c = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        }))), (Function2)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this.$frames, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ RemoteProfileFrames $frames;
                            {
                                void var2_2;
                                void var1_1;
                                this.$frames = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                String string2 = (String)this.L$0;
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void id;
                                        ResultKt.throwOnFailure((Object)$result);
                                        if (id == null) return Unit.INSTANCE;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                        this.label = 1;
                                        if (this.$frames.loadOrNull$KawaiiAnimesKMP_composeApp((String)id, (Continuation<? super LocalProfileFrame>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                                repositoryModule.1.9.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(String p1, Continuation<? super Unit> p2) {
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
        return scope2;
    }

    private static final PremiumEntitlementManager repositoryModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        scope2 = scope;
        return new PremiumEntitlementManager((AuthRepository)scope3.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), (ApplicationScope)scope2.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null), null, 4);
    }

    private static final EpisodeAdGateManager repositoryModule$lambda$0$10(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        Scope scope4 = $this$single;
        scope2 = scope4;
        scope2 = scope;
        return new EpisodeAdGateManager((EpisodeRepository)scope3.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null), (AppSettingsRepository)scope4.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null), (ApplicationScope)scope2.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit repositoryModule$lambda$0(Module $this$module) {
        void var2_2;
        void var3_3;
        Module module;
        Module $this$iv$iv;
        Kind kind$iv$iv$iv$iv;
        Kind definition$iv$iv$iv$iv;
        Module $this$iv;
        Kind kind$iv$iv$iv;
        Module definition$iv$iv$iv;
        Kind scopeQualifier$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = $this$module;
        Function2 definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        definition$iv$iv$iv = $this$iv = $this$module;
        $this$iv = (Function2)new Function2<Scope, ParametersHolder, AnimeRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static AnimeRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$single;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (KawaiiApiService)it.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, null);
                KawaiiDatabase p0 = (KawaiiDatabase)scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null);
                return new AnimeRepositoryImpl((KawaiiDatabase)var1_1, (KawaiiApiService)object);
            }
        };
        Function2 definition$iv$iv$iv2 = $this$iv;
        Qualifier scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        scopeQualifier$iv$iv$iv = Kind.Singleton;
        Qualifier scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        List secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(AnimeRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(AnimeRepository.class));
        factory$iv$iv = $this$module;
        $this$iv$iv = factory$iv$iv;
        factory$iv$iv = (Function2)new Function2<Scope, ParametersHolder, EpisodeRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static EpisodeRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$single;
                $this$single = scope;
                $this$single = scope;
                Object p0 = (KawaiiDatabase)scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null);
                return new EpisodeRepositoryImpl((KawaiiDatabase)object);
            }
        };
        definition$iv$iv$iv2 = factory$iv$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(EpisodeRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(EpisodeRepository.class));
        factory$iv$iv = $this$module;
        $this$iv$iv = factory$iv$iv;
        factory$iv$iv = (Function2)new Function2<Scope, ParametersHolder, PlayerRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static PlayerRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$single;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                it = $this$new$iv;
                $this$new$iv = (PremiumEntitlementAuthorizer)it.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                it = (SessionManager)scope2.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                KawaiiDatabase p0 = (KawaiiDatabase)scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null);
                return new PlayerRepositoryImpl((KawaiiDatabase)var2_2, (SessionManager)var1_1, (PremiumEntitlementAuthorizer)object);
            }
        };
        definition$iv$iv$iv2 = factory$iv$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(PlayerRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(PlayerRepository.class));
        factory$iv$iv = $this$module;
        definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$4;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        definition$iv$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(AuthRepository.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        definition$iv$iv$iv = $this$iv = $this$module;
        $this$iv = (Function2)new Function2<Scope, ParametersHolder, SyncRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static SyncRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$single;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                it = $this$new$iv;
                $this$new$iv = (KawaiiDatabase)it.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null);
                it = (PlayerRepository)scope4.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                EpisodeRepository episodeRepository = (EpisodeRepository)scope3.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                AnimeRepository animeRepository = (AnimeRepository)scope2.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                KawaiiApiService p0 = (KawaiiApiService)scope.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, null);
                return new SyncRepositoryImpl(p0, animeRepository, episodeRepository, (PlayerRepository)var1_1, (KawaiiDatabase)object);
            }
        };
        definition$iv$iv$iv2 = $this$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        scopeQualifier$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SyncRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(SyncRepository.class));
        factory$iv$iv = $this$module;
        $this$iv$iv = factory$iv$iv;
        factory$iv$iv = (Function2)new Function2<Scope, ParametersHolder, AppSettingsRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static AppSettingsRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Scope scope;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope2 = $this$single;
                $this$single = scope2;
                $this$single = scope2;
                Scope p0 = (DataStore)scope2.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null);
                return new AppSettingsRepositoryImpl((DataStore<Preferences>)scope);
            }
        };
        definition$iv$iv$iv2 = factory$iv$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(AppSettingsRepository.class));
        factory$iv$iv = $this$module;
        definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$7;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        definition$iv$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$8;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(SessionManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$9;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(PremiumEntitlementManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class));
        $this$iv = $this$module;
        definition$iv$iv = SharedModulesKt::repositoryModule$lambda$0$10;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(EpisodeAdGateManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        definition$iv$iv$iv = $this$iv = $this$module;
        $this$iv = (Function2)new Function2<Scope, ParametersHolder, UserListsRepositoryImpl>(){

            /*
             * WARNING - void declaration
             */
            private static UserListsRepositoryImpl invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$single;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                it = $this$new$iv;
                $this$new$iv = (NetworkMonitor)it.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), null, null);
                it = (ApplicationScope)scope6.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null);
                AppSettingsRepository appSettingsRepository = (AppSettingsRepository)scope5.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                FirebaseService firebaseService = (FirebaseService)scope4.get(Reflection.getOrCreateKotlinClass(FirebaseService.class), null, null);
                SessionManager sessionManager = (SessionManager)scope3.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                KawaiiApiService kawaiiApiService = (KawaiiApiService)scope2.get(Reflection.getOrCreateKotlinClass(KawaiiApiService.class), null, null);
                KawaiiDatabase p0 = (KawaiiDatabase)scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null);
                return new UserListsRepositoryImpl(p0, (KawaiiApiService)p1, (SessionManager)p2, firebaseService, appSettingsRepository, (ApplicationScope)var1_1, (NetworkMonitor)object);
            }
        };
        definition$iv$iv$iv2 = $this$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        scopeQualifier$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UserListsRepositoryImpl.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null), (KClass)Reflection.getOrCreateKotlinClass(UserListsRepository.class));
        factory$iv$iv = $this$module;
        $this$iv$iv = factory$iv$iv;
        factory$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SavedAccountsManager>(){

            /*
             * WARNING - void declaration
             */
            private static SavedAccountsManager invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$single;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (SecureTokenStore)it.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), null, null);
                DataStore p0 = (DataStore)scope.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null);
                return new SavedAccountsManager((DataStore<Preferences>)var1_1, (SecureTokenStore)object);
            }
        };
        definition$iv$iv$iv2 = factory$iv$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SavedAccountsManager.class), null, (Function2)definition$iv$iv$iv$iv, kind$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition($this$iv$iv, (InstanceFactory)factory$iv$iv), null);
        factory$iv$iv = module;
        $this$iv$iv = factory$iv$iv;
        factory$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UpdateChecker>(){

            /*
             * WARNING - void declaration
             */
            private static UpdateChecker invoke$427abc74(Scope $this$single, ParametersHolder it) {
                Scope scope;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope2 = $this$single;
                $this$single = scope2;
                $this$single = scope2;
                Scope p0 = (HttpClient)scope2.get(Reflection.getOrCreateKotlinClass(HttpClient.class), null, null);
                return new UpdateChecker((HttpClient)scope);
            }
        };
        definition$iv$iv$iv2 = factory$iv$iv;
        scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv = Kind.Singleton;
        scopeQualifier$iv$iv$iv$iv = scopeQualifier$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UpdateChecker.class), null, (Function2)definition$iv$iv$iv$iv, (Kind)var3_3, secondaryTypes$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv = new SingleInstanceFactory(def$iv$iv$iv);
        $this$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv);
        if ($this$iv$iv.get_createdAtStart()) {
            $this$iv$iv.prepareForCreationAtStart(factory$iv$iv);
        }
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition((Module)var2_2, (InstanceFactory)module2), null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit useCaseModule$lambda$0(Module $this$module) {
        void var2_2;
        void var3_3;
        Module module;
        Module this_$iv$iv$iv;
        Kind kind$iv$iv$iv$iv$iv;
        void definition$iv$iv$iv$iv$iv;
        void scopeQualifier$iv$iv$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = $this$module;
        Function2 definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetAnimeByIdUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetAnimeByIdUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetAnimeByIdUseCase((AnimeRepository)object);
            }
        };
        Qualifier scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        FactoryInstanceFactory factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SearchAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SearchAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new SearchAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SearchAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetAnimesByGenreUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetAnimesByGenreUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetAnimesByGenreUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetAnimesByGenreUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new ObserveAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveRecommendationCandidatesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveRecommendationCandidatesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new ObserveRecommendationCandidatesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveRecommendationCandidatesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetRecentAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetRecentAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetRecentAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetNewAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetNewAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetNewAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetNewAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetMostViewedUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetMostViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetMostViewedUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetPopularAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetPopularAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetPopularAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetMoviesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetMoviesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetMoviesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetMoviesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetCalendarUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetCalendarUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetCalendarUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetCalendarUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetLatinoAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetLatinoAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetLatinoAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetCastellanoAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetCastellanoAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetCastellanoAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetRecommendationsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetRecommendationsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetRecommendationsUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetRecommendationsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SetViewsAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SetViewsAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new SetViewsAnimeUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SetViewsAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SearchAdvancedUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SearchAdvancedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new SearchAdvancedUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SearchAdvancedUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SearchWithFiltersUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SearchWithFiltersUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new SearchWithFiltersUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SearchWithFiltersUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetLanguagesForAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetLanguagesForAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetLanguagesForAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetLanguagesForAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetLanguagesForAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetLanguagesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetLanguagesForAnimeUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetLanguagesForAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetRelatedAnimesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetRelatedAnimesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AnimeRepository)scope.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                return new GetRelatedAnimesUseCase((AnimeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetEpisodesForAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetEpisodesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (EpisodeRepository)scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                return new GetEpisodesForAnimeUseCase((EpisodeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetRecentEpisodesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetRecentEpisodesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (EpisodeRepository)scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                return new GetRecentEpisodesUseCase((EpisodeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetRecentEpisodesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetEpisodeWithAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetEpisodeWithAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (EpisodeRepository)scope.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                return new GetEpisodeWithAnimeUseCase((EpisodeRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetEpisodeWithAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetPlayersForEpisodeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetPlayersForEpisodeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new GetPlayersForEpisodeUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetPlayersForEpisodeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetServersUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetServersUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new GetServersUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetServersUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, BuildPlayerUrlUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static BuildPlayerUrlUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new BuildPlayerUrlUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(BuildPlayerUrlUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetServersForPlayerUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetServersForPlayerUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new GetServersForPlayerUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetServersForPlayerUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetAvailableLanguagesByAnimeNumberUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetAvailableLanguagesByAnimeNumberUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new GetAvailableLanguagesByAnimeNumberUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetAvailableLanguagesByAnimeNumberUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetEpisodeLanguagesForAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetEpisodeLanguagesForAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (PlayerRepository)scope.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                return new GetEpisodeLanguagesForAnimeUseCase((PlayerRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, LoginUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static LoginUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new LoginUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(LoginUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, LogoutUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static LogoutUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new LogoutUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(LogoutUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, RegisterUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static RegisterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new RegisterUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(RegisterUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveAuthStateUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveAuthStateUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new ObserveAuthStateUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveAuthStateUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, RequestPasswordCodeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static RequestPasswordCodeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new RequestPasswordCodeUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(RequestPasswordCodeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, RestorePasswordUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static RestorePasswordUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new RestorePasswordUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(RestorePasswordUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UpdateProfileUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static UpdateProfileUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AuthRepository)scope.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                return new UpdateProfileUseCase((AuthRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UpdateProfileUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SyncCatalogUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SyncCatalogUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (SyncRepository)scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), null, null);
                return new SyncCatalogUseCase((SyncRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SyncCatalogUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, BulkSyncUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static BulkSyncUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (SyncRepository)scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), null, null);
                return new BulkSyncUseCase((SyncRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(BulkSyncUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveSyncStateUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveSyncStateUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (SyncRepository)scope.get(Reflection.getOrCreateKotlinClass(SyncRepository.class), null, null);
                return new ObserveSyncStateUseCase((SyncRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveSyncStateUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ToggleFavoriteUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ToggleFavoriteUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ToggleFavoriteUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ToggleFavoriteUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ToggleWatchingUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ToggleWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ToggleWatchingUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ToggleWatchingUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ToggleViewUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ToggleViewUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ToggleViewUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ToggleViewUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ToggleWatchLaterUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ToggleWatchLaterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ToggleWatchLaterUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ToggleWatchLaterUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UpdateProgressUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static UpdateProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new UpdateProgressUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UpdateProgressUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetKeepWatchingUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetKeepWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new GetKeepWatchingUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetKeepWatchingUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SyncUserListsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static SyncUserListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new SyncUserListsUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SyncUserListsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, RefreshUserListsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static RefreshUserListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new RefreshUserListsUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(RefreshUserListsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, HasAnyLocalListsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static HasAnyLocalListsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new HasAnyLocalListsUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(HasAnyLocalListsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, NeedsReverseSyncUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static NeedsReverseSyncUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new NeedsReverseSyncUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(NeedsReverseSyncUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, MigrateGuestDataUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static MigrateGuestDataUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new MigrateGuestDataUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(MigrateGuestDataUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UploadLocalProgressUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static UploadLocalProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new UploadLocalProgressUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UploadLocalProgressUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, DeleteEpisodeProgressUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static DeleteEpisodeProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new DeleteEpisodeProgressUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(DeleteEpisodeProgressUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, DeleteAnimeProgressUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static DeleteAnimeProgressUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new DeleteAnimeProgressUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(DeleteAnimeProgressUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveFavoritesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveFavoritesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ObserveFavoritesUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveFavoritesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveWatchingUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ObserveWatchingUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveWatchingUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveViewsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveViewsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ObserveViewsUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveViewsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, IsFavoriteUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static IsFavoriteUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new IsFavoriteUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(IsFavoriteUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, IsViewUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static IsViewUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new IsViewUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(IsViewUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, IsWatchingUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static IsWatchingUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new IsWatchingUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(IsWatchingUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, IsWatchLaterUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static IsWatchLaterUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new IsWatchLaterUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(IsWatchLaterUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveSearchHistoryUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ObserveSearchHistoryUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, AddToSearchHistoryUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static AddToSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new AddToSearchHistoryUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(AddToSearchHistoryUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, RemoveFromSearchHistoryUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static RemoveFromSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new RemoveFromSearchHistoryUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(RemoveFromSearchHistoryUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ClearSearchHistoryUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ClearSearchHistoryUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ClearSearchHistoryUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ClearSearchHistoryUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveViewedEpisodesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveViewedEpisodesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new ObserveViewedEpisodesUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, MarkEpisodeViewedUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static MarkEpisodeViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new MarkEpisodeViewedUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UnmarkEpisodeViewedUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static UnmarkEpisodeViewedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (UserListsRepository)scope.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                return new UnmarkEpisodeViewedUseCase((UserListsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveAppSettingsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveAppSettingsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AppSettingsRepository)scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                return new ObserveAppSettingsUseCase((AppSettingsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveAppSettingsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, UpdateAutoPlayUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static UpdateAutoPlayUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (AppSettingsRepository)scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                return new UpdateAutoPlayUseCase((AppSettingsRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(UpdateAutoPlayUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveAllDownloadsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveAllDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new ObserveAllDownloadsUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveAllDownloadsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveDownloadsByAnimeUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveDownloadsByAnimeUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new ObserveDownloadsByAnimeUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveDownloadsByAnimeUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveActiveDownloadsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveActiveDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new ObserveActiveDownloadsUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveActiveDownloadsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ObserveCompletedDownloadsUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ObserveCompletedDownloadsUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new ObserveCompletedDownloadsUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ObserveCompletedDownloadsUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, CanDownloadMoreUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static CanDownloadMoreUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new CanDownloadMoreUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(CanDownloadMoreUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, IsEpisodeDownloadedUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static IsEpisodeDownloadedUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new IsEpisodeDownloadedUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(IsEpisodeDownloadedUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GetTotalDownloadedBytesUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static GetTotalDownloadedBytesUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new GetTotalDownloadedBytesUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GetTotalDownloadedBytesUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, StartDownloadUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static StartDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$factory;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (PremiumEntitlementAuthorizer)it.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                DownloadRepository p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new StartDownloadUseCase((DownloadRepository)var1_1, (PremiumEntitlementAuthorizer)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(StartDownloadUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, QueueDownloadUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static QueueDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$factory;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (PremiumEntitlementAuthorizer)it.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                DownloadRepository p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new QueueDownloadUseCase((DownloadRepository)var1_1, (PremiumEntitlementAuthorizer)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, PauseDownloadUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static PauseDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new PauseDownloadUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(PauseDownloadUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = $this$module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ResumeDownloadUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static ResumeDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$factory;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (PremiumEntitlementAuthorizer)it.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                DownloadRepository p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new ResumeDownloadUseCase((DownloadRepository)var1_1, (PremiumEntitlementAuthorizer)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ResumeDownloadUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv), null);
        this_$iv$iv$iv = module;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, DeleteDownloadUseCase>(){

            /*
             * WARNING - void declaration
             */
            private static DeleteDownloadUseCase invoke$427abc74(Scope $this$factory, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$factory, (String)"$this$factory");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$factory;
                $this$factory = scope;
                $this$factory = scope;
                Object p0 = (DownloadRepository)scope.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                return new DeleteDownloadUseCase((DownloadRepository)object);
            }
        };
        scopeQualifier$iv$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv = new BeanDefinition((Qualifier)var3_3, Reflection.getOrCreateKotlinClass(DeleteDownloadUseCase.class), null, (Function2)definition$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(module2, (InstanceFactory)var2_2), null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final StreamCache viewModelModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new StreamCache();
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean viewModelModule$lambda$0$9$0(SessionManager $sessionManager, PremiumEntitlementAuthorizer $premiumEntitlement) {
        void var1_1;
        return $sessionManager.isLoggedIn() && var1_1.hasValidEntitlement();
    }

    /*
     * WARNING - void declaration
     */
    private static final StreamExtractor viewModelModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Scope scope;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        Scope scope2 = $this$single;
        SessionManager sessionManager = (SessionManager)scope2.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
        Scope scope3 = $this$single;
        PremiumEntitlementAuthorizer premiumEntitlement = (PremiumEntitlementAuthorizer)scope3.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
        scope3 = scope;
        return new StreamExtractorService(((StreamingHttpClient)scope3.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), null, null)).getClient(), (Function0<Boolean>)((Function0)() -> SharedModulesKt.viewModelModule$lambda$0$9$0((SessionManager)var1_1, (PremiumEntitlementAuthorizer)scope2)));
    }

    private static final CacheSettingsObserver viewModelModule$lambda$0$15(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        scope2 = scope;
        return new CacheSettingsObserver((AppSettingsRepository)scope3.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null), (AppCacheManager)scope2.get(Reflection.getOrCreateKotlinClass(AppCacheManager.class), null, null));
    }

    private static final Unit viewModelModule$lambda$0$16(CacheSettingsObserver it) {
        block0: {
            CacheSettingsObserver cacheSettingsObserver = it;
            if (cacheSettingsObserver == null) break block0;
            cacheSettingsObserver.close();
        }
        return Unit.INSTANCE;
    }

    private static final PointsViewModel viewModelModule$lambda$0$19(Scope $this$viewModel, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$viewModel;
        scope2 = scope3;
        Scope scope4 = $this$viewModel;
        scope2 = scope4;
        Scope scope5 = $this$viewModel;
        scope2 = scope5;
        scope2 = scope;
        return new PointsViewModel((AuthRepository)scope3.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), (SessionManager)scope4.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null), (ApplicationScope)scope5.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null), (NetworkMonitor)scope2.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), null, null), null, null, 48);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit viewModelModule$lambda$0(Module $this$module) {
        Module module;
        Module this_$iv$iv$iv;
        void definition$iv$iv$iv$iv$iv;
        void scopeQualifier$iv$iv$iv$iv;
        Function2 this_$iv$iv;
        Module $this$iv;
        Kind kind$iv$iv$iv;
        void definition$iv$iv$iv;
        void scopeQualifier$iv$iv$iv;
        Module this_$iv$iv$iv$iv;
        Kind kind$iv$iv$iv$iv$iv$iv;
        Kind definition$iv$iv$iv$iv$iv$iv;
        void scopeQualifier$iv$iv$iv$iv$iv$iv;
        void definition$iv$iv$iv$iv;
        void this_$iv$iv$iv2;
        void $this$viewModel_u24default$iv$iv;
        Module module2;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module3 = module2 = $this$module;
        Function2 definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, HomeViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static HomeViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p17;
                void p16;
                void p15;
                void p14;
                void p13;
                void p12;
                void p11;
                void p10;
                void p9;
                void p8;
                void p7;
                void p6;
                void p5;
                void p4;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                Scope scope8 = $this$new$iv;
                it = scope8;
                Scope scope9 = $this$new$iv;
                it = scope9;
                Scope scope10 = $this$new$iv;
                it = scope10;
                Scope scope11 = $this$new$iv;
                it = scope11;
                Scope scope12 = $this$new$iv;
                it = scope12;
                Scope scope13 = $this$new$iv;
                it = scope13;
                Scope scope14 = $this$new$iv;
                it = scope14;
                Scope scope15 = $this$new$iv;
                it = scope15;
                Scope scope16 = $this$new$iv;
                it = scope16;
                Scope scope17 = $this$new$iv;
                it = scope17;
                Scope scope18 = $this$new$iv;
                it = scope18;
                Scope scope19 = $this$new$iv;
                it = scope19;
                Scope scope20 = $this$new$iv;
                it = scope20;
                Scope scope21 = $this$new$iv;
                it = scope21;
                it = $this$new$iv;
                $this$new$iv = (ObserveSyncStateUseCase)it.get(Reflection.getOrCreateKotlinClass(ObserveSyncStateUseCase.class), null, null);
                it = (SyncCatalogUseCase)scope21.get(Reflection.getOrCreateKotlinClass(SyncCatalogUseCase.class), null, null);
                DeleteAnimeProgressUseCase deleteAnimeProgressUseCase = (DeleteAnimeProgressUseCase)scope20.get(Reflection.getOrCreateKotlinClass(DeleteAnimeProgressUseCase.class), null, null);
                MigrateGuestDataUseCase migrateGuestDataUseCase = (MigrateGuestDataUseCase)scope19.get(Reflection.getOrCreateKotlinClass(MigrateGuestDataUseCase.class), null, null);
                NeedsReverseSyncUseCase needsReverseSyncUseCase = (NeedsReverseSyncUseCase)scope18.get(Reflection.getOrCreateKotlinClass(NeedsReverseSyncUseCase.class), null, null);
                HasAnyLocalListsUseCase hasAnyLocalListsUseCase = (HasAnyLocalListsUseCase)scope17.get(Reflection.getOrCreateKotlinClass(HasAnyLocalListsUseCase.class), null, null);
                RefreshUserListsUseCase refreshUserListsUseCase = (RefreshUserListsUseCase)scope16.get(Reflection.getOrCreateKotlinClass(RefreshUserListsUseCase.class), null, null);
                SyncUserListsUseCase syncUserListsUseCase = (SyncUserListsUseCase)scope15.get(Reflection.getOrCreateKotlinClass(SyncUserListsUseCase.class), null, null);
                SessionManager sessionManager = (SessionManager)scope14.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                GetMostViewedUseCase getMostViewedUseCase = (GetMostViewedUseCase)scope13.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), null, null);
                GetPopularAnimesUseCase getPopularAnimesUseCase = (GetPopularAnimesUseCase)scope12.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), null, null);
                ObserveSearchHistoryUseCase observeSearchHistoryUseCase = (ObserveSearchHistoryUseCase)scope11.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), null, null);
                ObserveViewsUseCase observeViewsUseCase = (ObserveViewsUseCase)scope10.get(Reflection.getOrCreateKotlinClass(ObserveViewsUseCase.class), null, null);
                ObserveWatchingUseCase observeWatchingUseCase = (ObserveWatchingUseCase)scope9.get(Reflection.getOrCreateKotlinClass(ObserveWatchingUseCase.class), null, null);
                ObserveFavoritesUseCase observeFavoritesUseCase = (ObserveFavoritesUseCase)scope8.get(Reflection.getOrCreateKotlinClass(ObserveFavoritesUseCase.class), null, null);
                GetRelatedAnimesUseCase getRelatedAnimesUseCase = (GetRelatedAnimesUseCase)scope7.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), null, null);
                ObserveRecommendationCandidatesUseCase observeRecommendationCandidatesUseCase = (ObserveRecommendationCandidatesUseCase)scope6.get(Reflection.getOrCreateKotlinClass(ObserveRecommendationCandidatesUseCase.class), null, null);
                GetCastellanoAnimesUseCase getCastellanoAnimesUseCase = (GetCastellanoAnimesUseCase)scope5.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), null, null);
                GetLatinoAnimesUseCase getLatinoAnimesUseCase = (GetLatinoAnimesUseCase)scope4.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), null, null);
                GetRecentAnimesUseCase getRecentAnimesUseCase = (GetRecentAnimesUseCase)scope3.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), null, null);
                GetRecentEpisodesUseCase getRecentEpisodesUseCase = (GetRecentEpisodesUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetRecentEpisodesUseCase.class), null, null);
                GetKeepWatchingUseCase p0 = (GetKeepWatchingUseCase)scope.get(Reflection.getOrCreateKotlinClass(GetKeepWatchingUseCase.class), null, null);
                return new HomeViewModel(p0, (GetRecentEpisodesUseCase)p1, (GetRecentAnimesUseCase)p2, (GetLatinoAnimesUseCase)p3, (GetCastellanoAnimesUseCase)p4, (ObserveRecommendationCandidatesUseCase)p5, (GetRelatedAnimesUseCase)p6, (ObserveFavoritesUseCase)p7, (ObserveWatchingUseCase)p8, (ObserveViewsUseCase)p9, (ObserveSearchHistoryUseCase)p10, (GetPopularAnimesUseCase)p11, (GetMostViewedUseCase)p12, (SessionManager)p13, (SyncUserListsUseCase)p14, (RefreshUserListsUseCase)p15, (HasAnyLocalListsUseCase)p16, (NeedsReverseSyncUseCase)p17, migrateGuestDataUseCase, deleteAnimeProgressUseCase, (SyncCatalogUseCase)var1_1, (ObserveSyncStateUseCase)object);
            }
        };
        void var3_3 = $this$viewModel_u24default$iv$iv;
        Function2 definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        Function2 function2 = definition$iv$iv$iv2;
        Qualifier scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(HomeViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        FactoryInstanceFactory factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, AnimeDetailViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static AnimeDetailViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p15;
                void p14;
                void p13;
                void p12;
                void p11;
                void p10;
                void p9;
                void p8;
                void p7;
                void p6;
                void p5;
                void p4;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                Scope scope8 = $this$new$iv;
                it = scope8;
                Scope scope9 = $this$new$iv;
                it = scope9;
                Scope scope10 = $this$new$iv;
                it = scope10;
                Scope scope11 = $this$new$iv;
                it = scope11;
                Scope scope12 = $this$new$iv;
                it = scope12;
                Scope scope13 = $this$new$iv;
                it = scope13;
                Scope scope14 = $this$new$iv;
                it = scope14;
                Scope scope15 = $this$new$iv;
                it = scope15;
                Scope scope16 = $this$new$iv;
                it = scope16;
                Scope scope17 = $this$new$iv;
                it = scope17;
                Scope scope18 = $this$new$iv;
                it = scope18;
                Scope scope19 = $this$new$iv;
                it = scope19;
                it = $this$new$iv;
                $this$new$iv = (UnmarkEpisodeViewedUseCase)it.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), null, null);
                it = (MarkEpisodeViewedUseCase)scope19.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), null, null);
                ObserveViewedEpisodesUseCase observeViewedEpisodesUseCase = (ObserveViewedEpisodesUseCase)scope18.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), null, null);
                IsWatchLaterUseCase isWatchLaterUseCase = (IsWatchLaterUseCase)scope17.get(Reflection.getOrCreateKotlinClass(IsWatchLaterUseCase.class), null, null);
                IsViewUseCase isViewUseCase = (IsViewUseCase)scope16.get(Reflection.getOrCreateKotlinClass(IsViewUseCase.class), null, null);
                IsWatchingUseCase isWatchingUseCase = (IsWatchingUseCase)scope15.get(Reflection.getOrCreateKotlinClass(IsWatchingUseCase.class), null, null);
                IsFavoriteUseCase isFavoriteUseCase = (IsFavoriteUseCase)scope14.get(Reflection.getOrCreateKotlinClass(IsFavoriteUseCase.class), null, null);
                ToggleWatchLaterUseCase toggleWatchLaterUseCase = (ToggleWatchLaterUseCase)scope13.get(Reflection.getOrCreateKotlinClass(ToggleWatchLaterUseCase.class), null, null);
                ToggleViewUseCase toggleViewUseCase = (ToggleViewUseCase)scope12.get(Reflection.getOrCreateKotlinClass(ToggleViewUseCase.class), null, null);
                ToggleWatchingUseCase toggleWatchingUseCase = (ToggleWatchingUseCase)scope11.get(Reflection.getOrCreateKotlinClass(ToggleWatchingUseCase.class), null, null);
                ToggleFavoriteUseCase toggleFavoriteUseCase = (ToggleFavoriteUseCase)scope10.get(Reflection.getOrCreateKotlinClass(ToggleFavoriteUseCase.class), null, null);
                UserListsRepository userListsRepository = (UserListsRepository)scope9.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                SessionManager sessionManager = (SessionManager)scope8.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguagesForAnimeUseCase = (GetEpisodeLanguagesForAnimeUseCase)scope7.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), null, null);
                GetEpisodesForAnimeUseCase getEpisodesForAnimeUseCase = (GetEpisodesForAnimeUseCase)scope6.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), null, null);
                GetRelatedAnimesUseCase getRelatedAnimesUseCase = (GetRelatedAnimesUseCase)scope5.get(Reflection.getOrCreateKotlinClass(GetRelatedAnimesUseCase.class), null, null);
                GetRecommendationsUseCase getRecommendationsUseCase = (GetRecommendationsUseCase)scope4.get(Reflection.getOrCreateKotlinClass(GetRecommendationsUseCase.class), null, null);
                GetLanguagesForAnimeUseCase getLanguagesForAnimeUseCase = (GetLanguagesForAnimeUseCase)scope3.get(Reflection.getOrCreateKotlinClass(GetLanguagesForAnimeUseCase.class), null, null);
                GetAnimeByIdUseCase getAnimeByIdUseCase = (GetAnimeByIdUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), null, null);
                AnimeDetailKey p0 = (AnimeDetailKey)scope.get(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), null, null);
                return new AnimeDetailViewModel(p0, (GetAnimeByIdUseCase)p1, (GetLanguagesForAnimeUseCase)p2, (GetRecommendationsUseCase)p3, (GetRelatedAnimesUseCase)p4, (GetEpisodesForAnimeUseCase)p5, (GetEpisodeLanguagesForAnimeUseCase)p6, (SessionManager)p7, (UserListsRepository)p8, (ToggleFavoriteUseCase)p9, (ToggleWatchingUseCase)p10, (ToggleViewUseCase)p11, (ToggleWatchLaterUseCase)p12, (IsFavoriteUseCase)p13, (IsWatchingUseCase)p14, (IsViewUseCase)p15, isWatchLaterUseCase, observeViewedEpisodesUseCase, (MarkEpisodeViewedUseCase)var1_1, (UnmarkEpisodeViewedUseCase)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(AnimeDetailViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ExploreViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static ExploreViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                it = $this$new$iv;
                $this$new$iv = (GetRecentAnimesUseCase)it.get(Reflection.getOrCreateKotlinClass(GetRecentAnimesUseCase.class), null, null);
                it = (GetCastellanoAnimesUseCase)scope7.get(Reflection.getOrCreateKotlinClass(GetCastellanoAnimesUseCase.class), null, null);
                GetLatinoAnimesUseCase getLatinoAnimesUseCase = (GetLatinoAnimesUseCase)scope6.get(Reflection.getOrCreateKotlinClass(GetLatinoAnimesUseCase.class), null, null);
                GetMoviesUseCase getMoviesUseCase = (GetMoviesUseCase)scope5.get(Reflection.getOrCreateKotlinClass(GetMoviesUseCase.class), null, null);
                GetPopularAnimesUseCase getPopularAnimesUseCase = (GetPopularAnimesUseCase)scope4.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), null, null);
                GetMostViewedUseCase getMostViewedUseCase = (GetMostViewedUseCase)scope3.get(Reflection.getOrCreateKotlinClass(GetMostViewedUseCase.class), null, null);
                GetNewAnimesUseCase getNewAnimesUseCase = (GetNewAnimesUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetNewAnimesUseCase.class), null, null);
                String p0 = (String)scope.get(Reflection.getOrCreateKotlinClass(String.class), null, null);
                return new ExploreViewModel(p0, (GetNewAnimesUseCase)p1, (GetMostViewedUseCase)p2, (GetPopularAnimesUseCase)p3, getMoviesUseCase, getLatinoAnimesUseCase, (GetCastellanoAnimesUseCase)var1_1, (GetRecentAnimesUseCase)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ExploreViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, CalendarViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static CalendarViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                it = $this$new$iv;
                $this$new$iv = (UserListsRepository)it.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                it = (EpisodeRepository)scope2.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                GetCalendarUseCase p0 = (GetCalendarUseCase)scope.get(Reflection.getOrCreateKotlinClass(GetCalendarUseCase.class), null, null);
                return new CalendarViewModel((GetCalendarUseCase)var2_2, (EpisodeRepository)var1_1, (UserListsRepository)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(CalendarViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, DebugSyncViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static DebugSyncViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
                Scope scope = $this$viewModel;
                $this$viewModel = scope;
                $this$viewModel = scope;
                Object p0 = (BulkSyncUseCase)scope.get(Reflection.getOrCreateKotlinClass(BulkSyncUseCase.class), null, null);
                return new DebugSyncViewModel((BulkSyncUseCase)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SearchViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static SearchViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                it = $this$new$iv;
                $this$new$iv = (ClearSearchHistoryUseCase)it.get(Reflection.getOrCreateKotlinClass(ClearSearchHistoryUseCase.class), null, null);
                it = (RemoveFromSearchHistoryUseCase)scope5.get(Reflection.getOrCreateKotlinClass(RemoveFromSearchHistoryUseCase.class), null, null);
                AddToSearchHistoryUseCase addToSearchHistoryUseCase = (AddToSearchHistoryUseCase)scope4.get(Reflection.getOrCreateKotlinClass(AddToSearchHistoryUseCase.class), null, null);
                ObserveSearchHistoryUseCase observeSearchHistoryUseCase = (ObserveSearchHistoryUseCase)scope3.get(Reflection.getOrCreateKotlinClass(ObserveSearchHistoryUseCase.class), null, null);
                GetPopularAnimesUseCase getPopularAnimesUseCase = (GetPopularAnimesUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetPopularAnimesUseCase.class), null, null);
                SearchWithFiltersUseCase p0 = (SearchWithFiltersUseCase)scope.get(Reflection.getOrCreateKotlinClass(SearchWithFiltersUseCase.class), null, null);
                return new SearchViewModel(p0, (GetPopularAnimesUseCase)p1, observeSearchHistoryUseCase, addToSearchHistoryUseCase, (RemoveFromSearchHistoryUseCase)var1_1, (ClearSearchHistoryUseCase)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SearchViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, EpisodesViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static EpisodesViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p6;
                void p5;
                void p4;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                Scope scope8 = $this$new$iv;
                it = scope8;
                Scope scope9 = $this$new$iv;
                it = scope9;
                Scope scope10 = $this$new$iv;
                it = scope10;
                it = $this$new$iv;
                $this$new$iv = (PremiumEntitlementAuthorizer)it.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                it = (DownloadRepository)scope10.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                QueueDownloadUseCase queueDownloadUseCase = (QueueDownloadUseCase)scope9.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), null, null);
                UserListsRepository userListsRepository = (UserListsRepository)scope8.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                UnmarkEpisodeViewedUseCase unmarkEpisodeViewedUseCase = (UnmarkEpisodeViewedUseCase)scope7.get(Reflection.getOrCreateKotlinClass(UnmarkEpisodeViewedUseCase.class), null, null);
                MarkEpisodeViewedUseCase markEpisodeViewedUseCase = (MarkEpisodeViewedUseCase)scope6.get(Reflection.getOrCreateKotlinClass(MarkEpisodeViewedUseCase.class), null, null);
                ObserveViewedEpisodesUseCase observeViewedEpisodesUseCase = (ObserveViewedEpisodesUseCase)scope5.get(Reflection.getOrCreateKotlinClass(ObserveViewedEpisodesUseCase.class), null, null);
                GetEpisodeLanguagesForAnimeUseCase getEpisodeLanguagesForAnimeUseCase = (GetEpisodeLanguagesForAnimeUseCase)scope4.get(Reflection.getOrCreateKotlinClass(GetEpisodeLanguagesForAnimeUseCase.class), null, null);
                GetAnimeByIdUseCase getAnimeByIdUseCase = (GetAnimeByIdUseCase)scope3.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), null, null);
                GetEpisodesForAnimeUseCase getEpisodesForAnimeUseCase = (GetEpisodesForAnimeUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetEpisodesForAnimeUseCase.class), null, null);
                EpisodesKey p0 = (EpisodesKey)scope.get(Reflection.getOrCreateKotlinClass(EpisodesKey.class), null, null);
                return new EpisodesViewModel(p0, (GetEpisodesForAnimeUseCase)p1, (GetAnimeByIdUseCase)p2, (GetEpisodeLanguagesForAnimeUseCase)p3, (ObserveViewedEpisodesUseCase)p4, (MarkEpisodeViewedUseCase)p5, (UnmarkEpisodeViewedUseCase)p6, userListsRepository, queueDownloadUseCase, (DownloadRepository)var1_1, (PremiumEntitlementAuthorizer)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, LanguageSelectionViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static LanguageSelectionViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p9;
                void p8;
                void p7;
                void p6;
                void p5;
                void p4;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                Scope scope8 = $this$new$iv;
                it = scope8;
                Scope scope9 = $this$new$iv;
                it = scope9;
                Scope scope10 = $this$new$iv;
                it = scope10;
                Scope scope11 = $this$new$iv;
                it = scope11;
                Scope scope12 = $this$new$iv;
                it = scope12;
                Scope scope13 = $this$new$iv;
                it = scope13;
                it = $this$new$iv;
                $this$new$iv = (ChristmasGiftGate)it.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), null, null);
                it = (ApplicationScope)scope13.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null);
                AppSettingsRepository appSettingsRepository = (AppSettingsRepository)scope12.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                PremiumEntitlementAuthorizer premiumEntitlementAuthorizer = (PremiumEntitlementAuthorizer)scope11.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                AuthRepository authRepository = (AuthRepository)scope10.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                DownloadRepository downloadRepository = (DownloadRepository)scope9.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                EpisodeRepository episodeRepository = (EpisodeRepository)scope8.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                SessionManager sessionManager = (SessionManager)scope7.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                QueueDownloadUseCase queueDownloadUseCase = (QueueDownloadUseCase)scope6.get(Reflection.getOrCreateKotlinClass(QueueDownloadUseCase.class), null, null);
                IsEpisodeDownloadedUseCase isEpisodeDownloadedUseCase = (IsEpisodeDownloadedUseCase)scope5.get(Reflection.getOrCreateKotlinClass(IsEpisodeDownloadedUseCase.class), null, null);
                CanDownloadMoreUseCase canDownloadMoreUseCase = (CanDownloadMoreUseCase)scope4.get(Reflection.getOrCreateKotlinClass(CanDownloadMoreUseCase.class), null, null);
                GetAvailableLanguagesByAnimeNumberUseCase getAvailableLanguagesByAnimeNumberUseCase = (GetAvailableLanguagesByAnimeNumberUseCase)scope3.get(Reflection.getOrCreateKotlinClass(GetAvailableLanguagesByAnimeNumberUseCase.class), null, null);
                GetAnimeByIdUseCase getAnimeByIdUseCase = (GetAnimeByIdUseCase)scope2.get(Reflection.getOrCreateKotlinClass(GetAnimeByIdUseCase.class), null, null);
                LanguageSelectionKey p0 = (LanguageSelectionKey)scope.get(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), null, null);
                return new LanguageSelectionViewModel(p0, (GetAnimeByIdUseCase)p1, (GetAvailableLanguagesByAnimeNumberUseCase)p2, (CanDownloadMoreUseCase)p3, (IsEpisodeDownloadedUseCase)p4, (QueueDownloadUseCase)p5, (SessionManager)p6, (EpisodeRepository)p7, (DownloadRepository)p8, (AuthRepository)p9, premiumEntitlementAuthorizer, appSettingsRepository, (ApplicationScope)var1_1, (ChristmasGiftGate)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(LanguageSelectionViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        Function2 definition$iv$iv2 = SharedModulesKt::viewModelModule$lambda$0$8;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(StreamCache.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv2 = SharedModulesKt::viewModelModule$lambda$0$9;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(StreamExtractor.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        factory$iv = $this$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, PlayerViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static PlayerViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p13;
                void p12;
                void p11;
                void p10;
                void p9;
                void p8;
                void p7;
                void p6;
                void p5;
                void p4;
                void p3;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                Scope scope7 = $this$new$iv;
                it = scope7;
                Scope scope8 = $this$new$iv;
                it = scope8;
                Scope scope9 = $this$new$iv;
                it = scope9;
                Scope scope10 = $this$new$iv;
                it = scope10;
                Scope scope11 = $this$new$iv;
                it = scope11;
                Scope scope12 = $this$new$iv;
                it = scope12;
                Scope scope13 = $this$new$iv;
                it = scope13;
                Scope scope14 = $this$new$iv;
                it = scope14;
                Scope scope15 = $this$new$iv;
                it = scope15;
                Scope scope16 = $this$new$iv;
                it = scope16;
                Scope scope17 = $this$new$iv;
                it = scope17;
                it = $this$new$iv;
                $this$new$iv = (ChristmasGiftGate)it.get(Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), null, null);
                it = (StreamCache)scope17.get(Reflection.getOrCreateKotlinClass(StreamCache.class), null, null);
                NetworkMonitor networkMonitor = (NetworkMonitor)scope16.get(Reflection.getOrCreateKotlinClass(NetworkMonitor.class), null, null);
                ApplicationScope applicationScope = (ApplicationScope)scope15.get(Reflection.getOrCreateKotlinClass(ApplicationScope.class), null, null);
                EpisodeAdGateManager episodeAdGateManager = (EpisodeAdGateManager)scope14.get(Reflection.getOrCreateKotlinClass(EpisodeAdGateManager.class), null, null);
                AuthRepository authRepository = (AuthRepository)scope13.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                PremiumEntitlementAuthorizer premiumEntitlementAuthorizer = (PremiumEntitlementAuthorizer)scope12.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                SessionManager sessionManager = (SessionManager)scope11.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                AdManager adManager = (AdManager)scope10.get(Reflection.getOrCreateKotlinClass(AdManager.class), null, null);
                PlatformPlayer platformPlayer = (PlatformPlayer)scope9.get(Reflection.getOrCreateKotlinClass(PlatformPlayer.class), null, null);
                StreamExtractor streamExtractor = (StreamExtractor)scope8.get(Reflection.getOrCreateKotlinClass(StreamExtractor.class), null, null);
                DownloadRepository downloadRepository = (DownloadRepository)scope7.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                AppSettingsRepository appSettingsRepository = (AppSettingsRepository)scope6.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                UserListsRepository userListsRepository = (UserListsRepository)scope5.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                EpisodeRepository episodeRepository = (EpisodeRepository)scope4.get(Reflection.getOrCreateKotlinClass(EpisodeRepository.class), null, null);
                AnimeRepository animeRepository = (AnimeRepository)scope3.get(Reflection.getOrCreateKotlinClass(AnimeRepository.class), null, null);
                PlayerRepository playerRepository = (PlayerRepository)scope2.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null);
                PlayerKey p0 = (PlayerKey)scope.get(Reflection.getOrCreateKotlinClass(PlayerKey.class), null, null);
                return new PlayerViewModel(p0, (PlayerRepository)p1, (AnimeRepository)p2, (EpisodeRepository)p3, (UserListsRepository)p4, (AppSettingsRepository)p5, (DownloadRepository)p6, (StreamExtractor)p7, (PlatformPlayer)p8, (AdManager)p9, (SessionManager)p10, (PremiumEntitlementAuthorizer)p11, (AuthRepository)p12, (EpisodeAdGateManager)p13, applicationScope, networkMonitor, (StreamCache)var1_1, (ChristmasGiftGate)object);
            }
        };
        scopeQualifier$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(PlayerViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, AuthViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static AuthViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                it = $this$new$iv;
                $this$new$iv = (AuthRepository)it.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                it = (SavedAccountsManager)scope6.get(Reflection.getOrCreateKotlinClass(SavedAccountsManager.class), null, null);
                SessionManager sessionManager = (SessionManager)scope5.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                RestorePasswordUseCase restorePasswordUseCase = (RestorePasswordUseCase)scope4.get(Reflection.getOrCreateKotlinClass(RestorePasswordUseCase.class), null, null);
                RequestPasswordCodeUseCase requestPasswordCodeUseCase = (RequestPasswordCodeUseCase)scope3.get(Reflection.getOrCreateKotlinClass(RequestPasswordCodeUseCase.class), null, null);
                RegisterUseCase registerUseCase = (RegisterUseCase)scope2.get(Reflection.getOrCreateKotlinClass(RegisterUseCase.class), null, null);
                LoginUseCase p0 = (LoginUseCase)scope.get(Reflection.getOrCreateKotlinClass(LoginUseCase.class), null, null);
                return new AuthViewModel(p0, (RegisterUseCase)p1, (RequestPasswordCodeUseCase)p2, restorePasswordUseCase, sessionManager, (SavedAccountsManager)var1_1, (AuthRepository)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(AuthViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ProfileViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static ProfileViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void var3_3;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                it = $this$new$iv;
                $this$new$iv = (AuthRepository)it.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null);
                it = (UpdateProfileUseCase)scope3.get(Reflection.getOrCreateKotlinClass(UpdateProfileUseCase.class), null, null);
                UserListsRepository userListsRepository = (UserListsRepository)scope2.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                SessionManager p0 = (SessionManager)scope.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                return new ProfileViewModel((SessionManager)var3_3, userListsRepository, (UpdateProfileUseCase)var1_1, (AuthRepository)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ProfileViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, ProfileListViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static ProfileListViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (UserListsRepository)it.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                ProfileListKey p0 = (ProfileListKey)scope.get(Reflection.getOrCreateKotlinClass(ProfileListKey.class), null, null);
                return new ProfileListViewModel((ProfileListKey)var1_1, (UserListsRepository)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(ProfileListViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, DownloadsViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static DownloadsViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                void p2;
                void p1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                Scope scope5 = $this$new$iv;
                it = scope5;
                Scope scope6 = $this$new$iv;
                it = scope6;
                it = $this$new$iv;
                $this$new$iv = (UserListsRepository)it.get(Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null);
                it = (SessionManager)scope6.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                DownloadRepository downloadRepository = (DownloadRepository)scope5.get(Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null);
                DeleteDownloadUseCase deleteDownloadUseCase = (DeleteDownloadUseCase)scope4.get(Reflection.getOrCreateKotlinClass(DeleteDownloadUseCase.class), null, null);
                ResumeDownloadUseCase resumeDownloadUseCase = (ResumeDownloadUseCase)scope3.get(Reflection.getOrCreateKotlinClass(ResumeDownloadUseCase.class), null, null);
                PauseDownloadUseCase pauseDownloadUseCase = (PauseDownloadUseCase)scope2.get(Reflection.getOrCreateKotlinClass(PauseDownloadUseCase.class), null, null);
                ObserveAllDownloadsUseCase p0 = (ObserveAllDownloadsUseCase)scope.get(Reflection.getOrCreateKotlinClass(ObserveAllDownloadsUseCase.class), null, null);
                return new DownloadsViewModel(p0, (PauseDownloadUseCase)p1, (ResumeDownloadUseCase)p2, deleteDownloadUseCase, downloadRepository, (SessionManager)var1_1, (UserListsRepository)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        definition$iv$iv2 = SharedModulesKt::viewModelModule$lambda$0$15;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(CacheSettingsObserver.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        $this$iv.prepareForCreationAtStart(factory$iv);
        DefinitionBindingKt.onClose((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), SharedModulesKt::viewModelModule$lambda$0$16);
        $this$iv = $this$module;
        factory$iv = $this$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, SettingsViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static SettingsViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                Scope scope2 = $this$new$iv;
                it = scope2;
                Scope scope3 = $this$new$iv;
                it = scope3;
                Scope scope4 = $this$new$iv;
                it = scope4;
                it = $this$new$iv;
                $this$new$iv = (AppCacheManager)it.get(Reflection.getOrCreateKotlinClass(AppCacheManager.class), null, null);
                it = (AdManager)scope4.get(Reflection.getOrCreateKotlinClass(AdManager.class), null, null);
                PremiumEntitlementAuthorizer premiumEntitlementAuthorizer = (PremiumEntitlementAuthorizer)scope3.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null);
                SessionManager sessionManager = (SessionManager)scope2.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null);
                AppSettingsRepository p0 = (AppSettingsRepository)scope.get(Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null);
                return new SettingsViewModel(p0, sessionManager, premiumEntitlementAuthorizer, (AdManager)var1_1, (AppCacheManager)object);
            }
        };
        scopeQualifier$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(SettingsViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        this_$iv$iv$iv$iv = factory$iv$iv$iv$iv;
        definition$iv$iv = (Function2)new Function2<Scope, ParametersHolder, GenresViewModel>(){

            /*
             * WARNING - void declaration
             */
            private static GenresViewModel invoke(Scope $this$viewModel, ParametersHolder it) {
                Object object;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Scope scope = $this$viewModel;
                Object $this$new$iv = scope;
                it = scope;
                it = $this$new$iv;
                $this$new$iv = (GetAnimesByGenreUseCase)it.get(Reflection.getOrCreateKotlinClass(GetAnimesByGenreUseCase.class), null, null);
                GenreResultsKey p0 = (GenreResultsKey)scope.get(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), null, null);
                return new GenresViewModel((GenreResultsKey)var1_1, (GetAnimesByGenreUseCase)object);
            }
        };
        definition$iv$iv$iv$iv$iv$iv = $this$viewModel_u24default$iv$iv;
        definition$iv$iv$iv2 = definition$iv$iv;
        $this$viewModel_u24default$iv$iv = this_$iv$iv$iv2;
        secondaryTypes$iv$iv$iv$iv$iv$iv = definition$iv$iv$iv2;
        scopeQualifier$iv$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        this_$iv$iv$iv2 = definition$iv$iv$iv$iv;
        definition$iv$iv$iv2 = Kind.Factory;
        secondaryTypes$iv$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(GenresViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv$iv, kind$iv$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv$iv, null, 64, null);
        factory$iv$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv$iv);
        this_$iv$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv$iv);
        OptionDSLKt.onOptions((KoinDefinition)new KoinDefinition(this_$iv$iv$iv$iv, (InstanceFactory)factory$iv$iv$iv$iv), null);
        factory$iv$iv$iv$iv = $this$module;
        Module definition$iv = SharedModulesKt::viewModelModule$lambda$0$19;
        definition$iv$iv2 = definition$iv;
        definition$iv = this_$iv$iv;
        this_$iv$iv = definition$iv$iv2;
        Qualifier scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        definition$iv$iv$iv$iv$iv$iv = Kind.Factory;
        void scopeQualifier$iv$iv$iv$iv$iv = scopeQualifier$iv$iv$iv$iv;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv$iv$iv, Reflection.getOrCreateKotlinClass(PointsViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv, (Kind)var3_3, (List)module3, null, 64, null);
        FactoryInstanceFactory factory$iv$iv$iv = new FactoryInstanceFactory((BeanDefinition)module2);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        new KoinDefinition(module, (InstanceFactory)factory$iv$iv$iv);
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new Module[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = networkModule;
        objectArray2[1] = databaseModule;
        objectArray2[2] = repositoryModule;
        objectArray2[3] = useCaseModule;
        objectArray2[4] = viewModelModule;
        objectArray2[5] = AppNavigationGraphKt.getAppNavigationModule();
        objectArray2[6] = PlatformModule_desktopKt.getPlatformModule();
        sharedModules = CollectionsKt.listOf((Object[])objectArray2);
    }
}

