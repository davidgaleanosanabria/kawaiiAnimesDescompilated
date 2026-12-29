/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Transacter
 *  app.cash.sqldelight.Transacter$DefaultImpls
 *  app.cash.sqldelight.TransactionWithoutReturn
 *  app.cash.sqldelight.coroutines.FlowQuery
 *  app.cash.sqldelight.db.QueryResult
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
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.coroutines.jvm.internal.SuspendFunction
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlin.time.Clock$System
 *  kotlin.time.Duration
 *  kotlin.time.TimeSource$Monotonic
 *  kotlin.time.TimeSource$Monotonic$ValueTimeMark
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import app.cash.sqldelight.db.QueryResult;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.firebase.FirebaseTopics;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseMigrationSource;
import com.darkdeveloper.kawaiianimes.data.local.PlatformMigrationRescue;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListDeltaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncListItem;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncPayload;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncProgress;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.data.repository.ProgressRetryGate;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeFavoritesWithAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeFollowedAnimeIds$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeKeepWatching$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeProgressForAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeSearchHistory$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeViewsWithAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeWatchLaterWithAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeWatchedDownloadIds$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeWatchingWithAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$special$;
import com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery;
import com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDeliveryKt;
import com.darkdeveloper.kawaiianimes.data.repository.WatchProgressSyncKt;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.db.AppMigrationQueries;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.SelectFavoritesForSync;
import com.darkdeveloper.kawaiianimes.db.SelectFavoritesWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectKeepWatchingWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectSearchedAnimes;
import com.darkdeveloper.kawaiianimes.db.SelectViewsForSync;
import com.darkdeveloper.kawaiianimes.db.SelectViewsWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectWatchLaterForSync;
import com.darkdeveloper.kawaiianimes.db.SelectWatchLaterWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectWatchingForSync;
import com.darkdeveloper.kawaiianimes.db.SelectWatchingWithAnime;
import com.darkdeveloper.kawaiianimes.db.UserDataQueries;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Clock;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00f8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00ab\u00012\u00020\u0001:\u0002\u00ab\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)H\u0082@\u00a2\u0006\u0002\u0010*J\u0014\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&01H\u0016J\u0014\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&01H\u0016J\u0014\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&01H\u0016J\u0014\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&01H\u0016J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0701H\u0016J\u0014\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090701H\u0016J\u0014\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0&01H\u0016J\u0014\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0&01H\u0016J\u0014\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0&01H\u0016J\u0014\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0&01H\u0016J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0016\u0010B\u001a\u00020@2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0016\u0010C\u001a\u00020@2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0016\u0010D\u001a\u00020@2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bH\u0010*J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bJ\u0010*J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bL\u0010*J\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bN\u0010*J\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bP\u0010*J\u001e\u0010Q\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bR\u0010*J\u001e\u0010S\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bT\u0010*J\u001e\u0010U\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0004\bV\u0010*J\u00a1\u0001\u0010W\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)21\u0010X\u001a-\b\u0001\u0012\u0013\u0012\u001109\u00a2\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\n\u0012\b\u0012\u0004\u0012\u0002090]\u0012\u0006\u0012\u0004\u0018\u00010^0Y2F\u0010_\u001aB\b\u0001\u0012\u0013\u0012\u00110)\u00a2\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b((\u0012\u0013\u0012\u001109\u00a2\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(a\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0]\u0012\u0006\u0012\u0004\u0018\u00010^0`2\u0006\u0010b\u001a\u000209H\u0082@\u00a2\u0006\u0004\bc\u0010dJ\u008c\u0001\u0010e\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)21\u0010X\u001a-\b\u0001\u0012\u0013\u0012\u001109\u00a2\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0]\u0012\u0006\u0012\u0004\u0018\u00010^0Y21\u0010f\u001a-\b\u0001\u0012\u0013\u0012\u00110)\u00a2\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b((\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0]\u0012\u0006\u0012\u0004\u0018\u00010^0Y2\u0006\u0010b\u001a\u000209H\u0082@\u00a2\u0006\u0004\bg\u0010hJ\b\u0010i\u001a\u00020jH\u0002J\u000e\u0010k\u001a\u00020@H\u0096@\u00a2\u0006\u0002\u0010lJ\u000e\u0010m\u001a\u00020@H\u0096@\u00a2\u0006\u0002\u0010lJ\u0016\u0010n\u001a\b\u0012\u0004\u0012\u00020G0FH\u0096@\u00a2\u0006\u0004\bo\u0010lJ\u0016\u0010p\u001a\b\u0012\u0004\u0012\u00020G0FH\u0082@\u00a2\u0006\u0004\bq\u0010lJ\u0016\u0010r\u001a\b\u0012\u0004\u0012\u00020G0FH\u0096@\u00a2\u0006\u0004\bs\u0010lJ\u0016\u0010t\u001a\b\u0012\u0004\u0012\u00020G0FH\u0082@\u00a2\u0006\u0004\bu\u0010lJ\u001e\u0010v\u001a\u00020G2\u0006\u0010w\u001a\u00020x2\u0006\u0010(\u001a\u00020)H\u0082@\u00a2\u0006\u0002\u0010yJ\u000e\u0010z\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010lJ\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020G0FH\u0096@\u00a2\u0006\u0004\b|\u0010lJ\u001f\u0010}\u001a\u00020G2\u0006\u0010~\u001a\u00020\u007f2\u0006\u0010(\u001a\u00020)H\u0082@\u00a2\u0006\u0003\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020G2\u0006\u0010(\u001a\u00020)H\u0002J/\u0010\u0082\u0001\u001a\u00020G2\u0006\u0010(\u001a\u00020)2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020)0&2\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020)0&H\u0002J\u0016\u0010\u0085\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010&01H\u0016J\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010'2\u0007\u0010\u0088\u0001\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0019\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'012\u0006\u0010A\u001a\u00020)H\u0016J\"\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020G0F2\u0007\u0010\u008b\u0001\u001a\u00020'H\u0096@\u00a2\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\"\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020G0F2\u0007\u0010\u008b\u0001\u001a\u00020'H\u0096@\u00a2\u0006\u0006\b\u008f\u0001\u0010\u008d\u0001J\u0019\u0010\u0090\u0001\u001a\u00020'2\u0007\u0010\u008b\u0001\u001a\u00020'H\u0082@\u00a2\u0006\u0003\u0010\u008d\u0001J\t\u0010\u0091\u0001\u001a\u000209H\u0002J%\u0010\u0092\u0001\u001a\u00020G2\u0007\u0010\u008b\u0001\u001a\u00020'2\u0007\u0010\u0093\u0001\u001a\u0002092\b\b\u0002\u0010(\u001a\u00020)H\u0002J!\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020G0F2\u0007\u0010\u0088\u0001\u001a\u00020)H\u0096@\u00a2\u0006\u0005\b\u0095\u0001\u0010*J \u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0005\b\u0097\u0001\u0010*J\u001f\u0010\u0098\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0099\u00010&012\u0007\u0010\u009a\u0001\u001a\u00020)H\u0016J\u0017\u0010\u009b\u0001\u001a\u00020G2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0017\u0010\u009c\u0001\u001a\u00020G2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u000f\u0010\u009d\u0001\u001a\u00020GH\u0096@\u00a2\u0006\u0002\u0010lJ\u001d\u0010\u009e\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&012\u0006\u0010A\u001a\u00020)H\u0016J\u0018\u0010\u009f\u0001\u001a\u00020@2\u0007\u0010\u0088\u0001\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J!\u0010\u00a0\u0001\u001a\u00020G2\u0007\u0010\u0088\u0001\u001a\u00020)2\u0006\u0010A\u001a\u00020)H\u0096@\u00a2\u0006\u0003\u0010\u00a1\u0001J\u0018\u0010\u00a2\u0001\u001a\u00020G2\u0007\u0010\u0088\u0001\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0018\u0010\u00a3\u0001\u001a\b\u0012\u0004\u0012\u0002090FH\u0096@\u00a2\u0006\u0005\b\u00a4\u0001\u0010lJ\u0018\u0010\u00a5\u0001\u001a\b\u0012\u0004\u0012\u0002090FH\u0096@\u00a2\u0006\u0005\b\u00a6\u0001\u0010lJ\u0018\u0010\u00a7\u0001\u001a\b\u0012\u0004\u0012\u00020G0FH\u0096@\u00a2\u0006\u0005\b\u00a8\u0001\u0010lJ\r\u0010\u00a9\u0001\u001a\u000209*\u000209H\u0002J\r\u0010\u00aa\u0001\u001a\u000209*\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010$R\u000e\u0010+\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020)8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020)01X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u00ad\u0001\u0012\t\b\u00ae\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u00ac\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "firebaseService", "Lcom/darkdeveloper/kawaiianimes/domain/service/FirebaseService;", "appSettings", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "networkMonitor", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/service/FirebaseService;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;)V", "log", "Lco/touchlab/kermit/Logger;", "queries", "Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "getQueries", "()Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "migrationQueries", "Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "getMigrationQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "topicSyncMutex", "Lkotlinx/coroutines/sync/Mutex;", "librarySyncMutex", "progressUploadMutex", "progressRetryGate", "Lcom/darkdeveloper/kawaiianimes/data/repository/ProgressRetryGate;", "progressRetryClock", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "J", "pendingProgress", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "uid", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "progressDelivery", "Lcom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery;", "userId", "getUserId", "()I", "userIdFlow", "Lkotlinx/coroutines/flow/Flow;", "observeFavorites", "observeWatching", "observeViews", "observeWatchLater", "observeFollowedAnimeIds", "", "observeWatchedDownloadIds", "", "observeFavoritesWithAnime", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "observeWatchingWithAnime", "observeViewsWithAnime", "observeWatchLaterWithAnime", "isFavorite", "", "animeId", "isWatching", "isView", "isWatchLater", "addFavorite", "Lkotlin/Result;", "", "addFavorite-gIAlu-s", "removeFavorite", "removeFavorite-gIAlu-s", "addWatching", "addWatching-gIAlu-s", "removeWatching", "removeWatching-gIAlu-s", "addView", "addView-gIAlu-s", "removeView", "removeView-gIAlu-s", "addWatchLater", "addWatchLater-gIAlu-s", "removeWatchLater", "removeWatchLater-gIAlu-s", "serverFirstAdd", "apiCall", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "token", "Lkotlin/coroutines/Continuation;", "", "localInsert", "Lkotlin/Function3;", "ua", "listName", "serverFirstAdd-yxL6bBk", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverFirstRemove", "localDelete", "serverFirstRemove-yxL6bBk", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireListSession", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState$LoggedIn;", "hasAnyLocalLists", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsReverseSync", "syncAllLists", "syncAllLists-IoAF18A", "syncAllListsLocked", "syncAllListsLocked-IoAF18A", "refreshAllLists", "refreshAllLists-IoAF18A", "refreshAllListsLocked", "refreshAllListsLocked-IoAF18A", "applyFullLists", "data", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateGuestData", "uploadLocalProgress", "uploadLocalProgress-IoAF18A", "applyDelta", "delta", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleTopicReconciliation", "scheduleTopicChanges", "added", "removed", "observeKeepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "getProgressForEpisode", "episodeId", "observeProgressForAnime", "updateProgress", "progress", "updateProgress-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgressLocally", "updateProgressLocally-gIAlu-s", "validateProgressIdentity", "provisionalProgressDate", "upsertProgressLocally", "updatedAt", "deleteEpisodeProgress", "deleteEpisodeProgress-gIAlu-s", "deleteAnimeProgress", "deleteAnimeProgress-gIAlu-s", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "limit", "addToSearchHistory", "removeFromSearchHistory", "clearSearchHistory", "observeViewedEpisodes", "isEpisodeViewed", "markEpisodeViewed", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unmarkEpisodeViewed", "getMigrationRescueJson", "getMigrationRescueJson-IoAF18A", "getSyncDiagnosticLog", "getSyncDiagnosticLog-IoAF18A", "clearMigrationRescue", "clearMigrationRescue-IoAF18A", "toValidDate", "confirmedDate", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nUserListsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Json.kt\nkotlinx/serialization/json/Json\n+ 7 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 8 Logger.kt\nco/touchlab/kermit/Logger\n+ 9 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 10 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1196:1\n49#2:1197\n51#2:1201\n49#2:1481\n51#2:1485\n45#3:1198\n49#3:1200\n45#3:1482\n49#3:1484\n105#4:1199\n105#4:1483\n1#5:1202\n222#6:1203\n189#7:1204\n189#7:1205\n189#7:1206\n189#7:1207\n189#7:1208\n189#7:1209\n189#7:1210\n189#7:1211\n189#7:1212\n189#7:1213\n189#7:1479\n189#7:1480\n189#7:1486\n71#8,2:1214\n73#8:1225\n133#8,2:1226\n135#8:1237\n71#8,2:1238\n73#8:1249\n71#8,2:1250\n73#8:1261\n133#8,2:1262\n135#8:1273\n71#8,2:1274\n73#8:1285\n164#8,2:1296\n166#8:1307\n164#8,2:1308\n166#8:1319\n102#8,2:1330\n104#8:1341\n133#8,2:1342\n135#8:1353\n71#8,2:1354\n73#8:1365\n102#8,2:1389\n104#8:1400\n71#8,2:1401\n73#8:1412\n133#8,2:1413\n135#8:1424\n71#8,2:1425\n73#8:1436\n164#8,2:1437\n166#8:1448\n31#9,9:1216\n31#9,9:1228\n31#9,9:1240\n31#9,9:1252\n31#9,9:1264\n31#9,9:1276\n31#9,9:1298\n31#9,9:1310\n31#9,9:1332\n31#9,9:1344\n31#9,9:1356\n31#9,9:1391\n31#9,9:1403\n31#9,9:1415\n31#9,9:1427\n31#9,9:1439\n117#10,10:1286\n117#10,10:1320\n117#10,10:1457\n1745#11:1366\n1820#11,3:1367\n1745#11:1370\n1820#11,3:1371\n1745#11:1374\n1820#11,3:1375\n1745#11:1378\n1820#11,3:1379\n777#11:1382\n873#11,2:1383\n1745#11:1385\n1820#11,3:1386\n1745#11:1449\n1820#11,3:1450\n1745#11:1453\n1820#11,3:1454\n1745#11:1467\n1820#11,3:1468\n1745#11:1471\n1820#11,3:1472\n1745#11:1475\n1820#11,3:1476\n2199#11,2:1487\n2199#11,2:1489\n2199#11,2:1491\n2199#11,2:1493\n2199#11,2:1495\n2199#11,2:1497\n2199#11,2:1499\n2199#11,2:1501\n2199#11,2:1503\n2199#11,2:1505\n2199#11,2:1507\n2199#11,2:1509\n2199#11,2:1511\n2199#11,2:1513\n*S KotlinDebug\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl\n*L\n157#1:1197\n157#1:1201\n1114#1:1481\n1114#1:1485\n157#1:1198\n157#1:1200\n1114#1:1482\n1114#1:1484\n157#1:1199\n1114#1:1483\n84#1:1203\n171#1:1204\n178#1:1205\n185#1:1206\n192#1:1207\n199#1:1208\n208#1:1209\n219#1:1210\n239#1:1211\n259#1:1212\n279#1:1213\n965#1:1479\n1009#1:1480\n1147#1:1486\n411#1:1214,2\n411#1:1225\n414#1:1226,2\n414#1:1237\n420#1:1238,2\n420#1:1249\n435#1:1250,2\n435#1:1261\n437#1:1262,2\n437#1:1273\n443#1:1274,2\n443#1:1285\n502#1:1296,2\n502#1:1307\n505#1:1308,2\n505#1:1319\n514#1:1330,2\n514#1:1341\n522#1:1342,2\n522#1:1353\n528#1:1354,2\n528#1:1365\n675#1:1389,2\n675#1:1400\n676#1:1401,2\n676#1:1412\n683#1:1413,2\n683#1:1424\n684#1:1425,2\n684#1:1436\n686#1:1437,2\n686#1:1448\n411#1:1216,9\n414#1:1228,9\n420#1:1240,9\n435#1:1252,9\n437#1:1264,9\n443#1:1276,9\n502#1:1298,9\n505#1:1310,9\n514#1:1332,9\n522#1:1344,9\n528#1:1356,9\n675#1:1391,9\n676#1:1403,9\n683#1:1415,9\n684#1:1427,9\n686#1:1439,9\n465#1:1286,10\n510#1:1320,10\n846#1:1457,10\n609#1:1366\n609#1:1367,3\n610#1:1370\n610#1:1371,3\n611#1:1374\n611#1:1375,3\n612#1:1378\n612#1:1379,3\n613#1:1382\n613#1:1383,2\n613#1:1385\n613#1:1386,3\n693#1:1449\n693#1:1450,3\n694#1:1453\n694#1:1454,3\n866#1:1467\n866#1:1468,3\n867#1:1471\n867#1:1472,3\n895#1:1475\n895#1:1476,3\n700#1:1487,2\n701#1:1489,2\n702#1:1491,2\n703#1:1493,2\n707#1:1495,2\n870#1:1497,2\n871#1:1499,2\n874#1:1501,2\n875#1:1503,2\n878#1:1505,2\n879#1:1507,2\n882#1:1509,2\n883#1:1511,2\n887#1:1513,2\n*E\n"})
public final class UserListsRepositoryImpl
implements UserListsRepository {
    private static Companion Companion;
    private final KawaiiDatabase database;
    private final KawaiiApiService apiService;
    private final SessionManager sessionManager;
    private final FirebaseService firebaseService;
    private final AppSettingsRepository appSettings;
    private final ApplicationScope applicationScope;
    private final NetworkMonitor networkMonitor;
    private final Logger log;
    private final Mutex topicSyncMutex;
    private final Mutex librarySyncMutex;
    private final Mutex progressUploadMutex;
    private final ProgressRetryGate progressRetryGate;
    private final long progressRetryClock;
    private final WatchProgressDelivery progressDelivery;
    private final Flow<Integer> userIdFlow;
    @JvmField
    private static int $stable;
    private static final Json backupJson;

    /*
     * WARNING - void declaration
     */
    public UserListsRepositoryImpl(KawaiiDatabase database, KawaiiApiService apiService, SessionManager sessionManager, FirebaseService firebaseService, AppSettingsRepository appSettings, ApplicationScope applicationScope, NetworkMonitor networkMonitor) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        Intrinsics.checkNotNullParameter((Object)apiService, (String)"apiService");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)firebaseService, (String)"firebaseService");
        Intrinsics.checkNotNullParameter((Object)appSettings, (String)"appSettings");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)networkMonitor, (String)"networkMonitor");
        this.database = database;
        this.apiService = var2_2;
        this.sessionManager = var3_3;
        this.firebaseService = firebaseService;
        this.appSettings = appSettings;
        this.applicationScope = applicationScope;
        this.networkMonitor = networkMonitor;
        this.log = Logger.Companion.withTag("UserLists");
        this.topicSyncMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.librarySyncMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.progressUploadMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.progressRetryGate = new ProgressRetryGate();
        this.progressRetryClock = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
        this.progressDelivery = new WatchProgressDelivery((Function2<? super Integer, ? super Continuation<? super List<WatchProgress>>, ? extends Object>)((Function2)new SuspendFunction(this){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int p0, Continuation<? super List<WatchProgress>> $completion) {
                void var2_2;
                void var1_1;
                return UserListsRepositoryImpl.access$pendingProgress((UserListsRepositoryImpl)((CallableReference)this).receiver, (int)var1_1, (Continuation)var2_2);
            }
        }), (Function3<? super Integer, ? super List<WatchProgress>, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, List<? extends WatchProgress>, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ int I$0;
            private /* synthetic */ Object L$0;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                int n = this.I$0;
                List list = (List)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void uid;
                        void var1_1;
                        String string2;
                        void items2;
                        ResultKt.throwOnFailure((Object)$result);
                        AppSettingsRepository appSettingsRepository = UserListsRepositoryImpl.access$getAppSettings$p(this.this$0);
                        if (items2.isEmpty()) {
                            string2 = null;
                        } else {
                            $result = UserListsRepositoryImpl.access$getBackupJson$cp();
                            void value$iv = items2;
                            void v2 = var1_1;
                            v2.getSerializersModule();
                            string2 = v2.encodeToString((SerializationStrategy)new ArrayListSerializer(WatchProgress.Companion.serializer()), (Object)value$iv);
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)list);
                        this.I$0 = n;
                        this.label = 1;
                        if (appSettingsRepository.setPendingWatchProgress((int)uid, string2, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
            private Object invoke(int p1, List<WatchProgress> p2, Continuation<? super Unit> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.I$0 = var1_1;
                var3_3.L$0 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }), (Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super WatchProgress>, ? extends Object>)((Function3)new Function3<Integer, WatchProgress, Continuation<? super WatchProgress>, Object>(this, null){
            private int I$1;
            private Object L$1;
            private Object L$2;
            private WatchProgress L$3$5f790d9c;
            private int label;
            private /* synthetic */ int I$0;
            private /* synthetic */ Object L$0;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_4 = this.I$0;
                var3_6 = (WatchProgress)this.L$0;
                var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)pending);
                        this.I$0 = uid;
                        this.label = 1;
                        v0 = UserListsRepositoryImpl.access$validateProgressIdentity(this.this$0, (WatchProgress)pending, (Continuation)this);
                        if (v0 == var7_7) {
                            return var7_7;
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl17:
                        // 2 sources

                        progress = (WatchProgress)v0;
                        if (UserListsRepositoryImpl.access$getUserId(this.this$0) != uid) {
                            throw new CancellationException("La cuenta cambi\u00f3 durante la sincronizaci\u00f3n");
                        }
                        $result = UserListsRepositoryImpl.access$getSessionManager$p(this.this$0).getSessionState().getValue();
                        v1 = $result instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)$result : null;
                        if (v1 == null) {
                            throw new CancellationException("No hay sesi\u00f3n");
                        }
                        session = v1;
                        if (v1.getUser().getId() != uid) {
                            throw new CancellationException("La cuenta cambi\u00f3");
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)pending);
                        this.L$1 = progress;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)session);
                        this.I$0 = uid;
                        this.label = 2;
                        v2 = TimeoutKt.withTimeout((long)15000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super WatchProgress>, Object>(this.this$0, session, progress, null){
                            private int label;
                            private /* synthetic */ UserListsRepositoryImpl this$0;
                            private /* synthetic */ SessionState.LoggedIn $session;
                            private /* synthetic */ WatchProgress $progress;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$session = var2_2;
                                this.$progress = var3_3;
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
                                        Object object2 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).updateProgress(this.$session.getToken(), this.$progress.getEpisodeId(), this.$progress.getAnimeId(), this.$progress.getEpisodeNumber(), RangesKt.coerceAtLeast((long)this.$progress.getPositionMs(), (long)0L), this.$progress.getDurationMs(), this.$progress.getCompleted(), this.$progress.getUpdatedAt(), (Continuation<? super WatchProgress>)((Continuation)this));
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
                            private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        if (v2 == var7_7) {
                            return var7_7;
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        session = (SessionState.LoggedIn)this.L$2;
                        progress = (WatchProgress)this.L$1;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl41:
                        // 2 sources

                        confirmed = (WatchProgress)v2;
                        if (UserListsRepositoryImpl.access$getUserId(this.this$0) != uid) {
                            throw new CancellationException("La cuenta cambi\u00f3 durante la confirmaci\u00f3n");
                        }
                        if (!confirmed.getCompleted()) ** GOTO lbl-1000
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)pending);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)progress);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)session);
                        this.L$3$5f790d9c = confirmed;
                        this.I$0 = uid;
                        this.label = 3;
                        v3 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, progress, (int)uid, null){
                            private int label;
                            private /* synthetic */ UserListsRepositoryImpl this$0;
                            private /* synthetic */ WatchProgress $progress;
                            private /* synthetic */ int $uid;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$progress = var2_2;
                                this.$uid = var3_3;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return UserListsRepositoryImpl.access$getQueries(this.this$0).shouldAutoCompleteAnime(this.$progress.getEpisodeId(), this.$uid, this.$progress.getAnimeId()).executeAsOne();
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
                        }), (Continuation)((Continuation)this));
                        if (v3 == var7_7) {
                            return var7_7;
                        }
                        ** GOTO lbl61
                    }
                    case 3: {
                        confirmed = this.L$3$5f790d9c;
                        session = (SessionState.LoggedIn)this.L$2;
                        progress = (WatchProgress)this.L$1;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl61:
                        // 2 sources

                        if (((Boolean)v3).booleanValue()) {
                            v4 = 1;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v4 = needsConfirmation = 0;
                        }
                        if (v4 == 0 || UserListsRepositoryImpl.access$getUserId(this.this$0) != uid || !((NetworkState)UserListsRepositoryImpl.access$getNetworkMonitor$p(this.this$0).getState().getValue()).isAvailable()) ** GOTO lbl100
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var3_6);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)progress);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)session);
                        this.L$3$5f790d9c = confirmed;
                        this.I$0 = uid;
                        this.I$1 = needsConfirmation;
                        this.label = 4;
                        if (TimeoutKt.withTimeout((long)15000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ UserListsRepositoryImpl this$0;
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
                                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        v0 = this.this$0.refreshAllLists-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                                        if (v0 == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl13
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = ((Result)var1_1).unbox-impl();
lbl13:
                                        // 2 sources

                                        var1_1 = v0;
                                        ResultKt.throwOnFailure((Object)v0);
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
                        }), (Continuation)((Continuation)this)) == var7_7) {
                            return var7_7;
                        }
                    }
                    case 4: {
                        confirmed = this.L$3$5f790d9c;
                        (SessionState.LoggedIn)this.L$2;
                        (WatchProgress)this.L$1;
                        try {
                            ResultKt.throwOnFailure((Object)needsConfirmation);
                        }
                        catch (Exception v5) {
                            e = v5;
                            if (v5 instanceof CancellationException && !(e instanceof TimeoutCancellationException)) {
                                throw e;
                            }
                            uid = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                            (Throwable)e;
                            $this$iv.getTag();
                            e = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            var1_3.getConfig().getMinSeverity().compareTo((Enum)var2_5);
                        }
lbl100:
                        // 4 sources

                        return confirmed;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int p1, WatchProgress p2, Continuation<? super WatchProgress> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.I$0 = var1_1;
                var3_3.L$0 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }), (Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, WatchProgress, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ int I$0;
            private /* synthetic */ Object L$0;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                int n = this.I$0;
                WatchProgress watchProgress = (WatchProgress)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void uid;
                        void progress;
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)watchProgress);
                        this.I$0 = n;
                        this.label = 1;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (WatchProgress)progress, (int)uid, null){
                            private int label;
                            private /* synthetic */ UserListsRepositoryImpl this$0;
                            private /* synthetic */ WatchProgress $progress;
                            private /* synthetic */ int $uid;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$progress = var2_2;
                                this.$uid = var3_3;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                UserListsRepositoryImpl.access$upsertProgressLocally(this.this$0, this.$progress, this.$progress.getUpdatedAt(), this.$uid);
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
            private Object invoke(int p1, WatchProgress p2, Continuation<? super Unit> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.I$0 = var1_1;
                var3_3.L$0 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
        this.networkMonitor.startMonitoring();
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        if (FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.combine((Flow)((Flow)this.this$0.networkMonitor.getState()), (Flow)((Flow)this.this$0.sessionManager.getSessionState()), (Function3)((Function3)new Function3<NetworkState, SessionState, Continuation<? super Pair<? extends Boolean, ? extends Integer>>, Object>(null){
                            private int label;
                            private /* synthetic */ NetworkState L$0$5f790d9c;
                            private /* synthetic */ SessionState L$1$5f790d9c;
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void session;
                                Object object;
                                void var1_1;
                                NetworkState networkState = this.L$0$5f790d9c;
                                SessionState sessionState = this.L$1$5f790d9c;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return TuplesKt.to((Object)Boxing.boxBoolean((boolean)networkState.isAvailable()), (Object)Boxing.boxInt((int)((object = session instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)sessionState : null) != null && (object = ((SessionState.LoggedIn)object).getUser()) != null ? ((User)object).getId() : 0)));
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(NetworkState p1, SessionState p2, Continuation<? super Pair<Boolean, Integer>> p3) {
                                void var1_1;
                                NetworkState networkState;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0$5f790d9c = networkState;
                                var2_2.L$1$5f790d9c = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        }))), (Function2)((Function2)new Function2<Pair<? extends Boolean, ? extends Integer>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private boolean Z$0;
                            private int I$0;
                            private int I$1;
                            private long J$0;
                            private long J$1;
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ UserListsRepositoryImpl this$0;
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
                                block10: {
                                    var2_2 = (Pair)this.L$0;
                                    var10_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            online = (Boolean)<destruct>.component1();
                                            uid = ((Number)<destruct>.component2()).intValue();
                                            if (!online || uid <= 0) break;
                                            failures = 0;
lbl10:
                                            // 3 sources

                                            while (true) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)<destruct>);
                                                this.Z$0 = online;
                                                this.I$0 = uid;
                                                this.I$1 = failures;
                                                this.label = 1;
                                                v0 = UserListsRepositoryImpl.access$pendingProgress(this.this$0, uid, (Continuation)this);
                                                if (v0 == var10_3) {
                                                    return var10_3;
                                                }
                                                ** GOTO lbl26
                                                break;
                                            }
                                        }
                                        case 1: {
                                            failures = this.I$1;
                                            uid = this.I$0;
                                            online = this.Z$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = $result;
lbl26:
                                            // 2 sources

                                            if (!(((Collection)v0).isEmpty() == false)) break;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)<destruct>);
                                            this.Z$0 = online;
                                            this.I$0 = uid;
                                            this.I$1 = failures;
                                            this.label = 2;
                                            v1 = this.this$0.uploadLocalProgress-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                                            if (v1 == var10_3) {
                                                return var10_3;
                                            }
                                            ** GOTO lbl42
                                        }
                                        case 2: {
                                            failures = this.I$1;
                                            uid = this.I$0;
                                            online = this.Z$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = ((Result)$result).unbox-impl();
lbl42:
                                            // 2 sources

                                            result = v1;
                                            failures = Result.isSuccess-impl((Object)v1) != false ? 0 : RangesKt.coerceAtMost((int)(failures + 1), (int)5);
                                            var7_9 = result;
                                            var8_11 = this.this$0;
                                            if (Result.exceptionOrNull-impl((Object)var7_9) != null) {
                                                $this$iv = UserListsRepositoryImpl.access$getLog$p(var8_11);
                                                $this$iv.getTag();
                                                $this$iv = (BaseLogger)$this$iv;
                                                severity$iv$iv = Severity.Warn;
                                                var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                            }
                                            Result.box-impl((Object)var7_9);
                                            break block10;
                                        }
                                    }
                                    failures = 0;
                                }
                                delayMs = WatchProgressDeliveryKt.progressRetryDelayMillis(failures);
                                jitter = failures == 0 ? 0L : Random.Default.nextLong(0L, delayMs / 5L + 1L);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)<destruct>);
                                this.Z$0 = online;
                                this.I$0 = uid;
                                this.I$1 = failures;
                                this.J$0 = delayMs;
                                this.J$1 = jitter;
                                this.label = 3;
                                if (DelayKt.delay((long)RangesKt.coerceAtMost((long)(delayMs + jitter), (long)300000L), (Continuation)((Continuation)this)) != var10_3) ** GOTO lbl10
                                return var10_3;
                                {
                                    case 3: {
                                        failures = this.I$1;
                                        uid = this.I$0;
                                        online = this.Z$0;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        ** continue;
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Pair<Boolean, Integer> p1, Continuation<? super Unit> p2) {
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
        Flow $this$unsafeTransform$iv$iv = (Flow)this.sessionManager.getSessionState();
        this.userIdFlow = FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Integer>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof special$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$map$1 this$0;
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
                                if (!($completion instanceof special$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ special$$inlined$map$1$2 this$0;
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
                                        it = (SessionState)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        v0 = it instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)it : null;
                                        if (var7_7.emit((Object)Boxing.boxInt((int)(v0 != null && (v0 = v0.getUser()) != null ? v0.getId() : 0)), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl37
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl37:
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
        }));
    }

    private final UserDataQueries getQueries() {
        return this.database.getUserDataQueries();
    }

    private final AppMigrationQueries getMigrationQueries() {
        return this.database.getAppMigrationQueries();
    }

    /*
     * Unable to fully structure code
     */
    private final Object pendingProgress(int uid, Continuation<? super List<WatchProgress>> $completion) {
        if (!($completion instanceof pendingProgress.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return UserListsRepositoryImpl.access$pendingProgress(this.this$0, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = uid;
                $continuation.label = 1;
                v0 = this.appSettings.getPendingWatchProgress(uid, (Continuation<? super String>)$continuation);
                if (v0 == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_4.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                v1 = (String)v0;
                if (v1 != null) {
                    it = v1;
                    $result = UserListsRepositoryImpl.backupJson;
                    v2 = var2_3;
                    v2.getSerializersModule();
                    v3 = (List)v2.decodeFromString((DeserializationStrategy)new ArrayListSerializer(WatchProgress.Companion.serializer()), (String)var1_2);
                } else {
                    v3 = v4 = null;
                }
                if (v3 == null) {
                    v4 = CollectionsKt.emptyList();
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final int getUserId() {
        User user = this.sessionManager.getCurrentUser();
        if (user != null) {
            return user.getId();
        }
        return 0;
    }

    @Override
    public final Flow<List<Integer>> observeFavorites() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectFavorites(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<Integer>> observeWatching() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatching(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<Integer>> observeViews() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectViews(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<Integer>> observeWatchLater() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatchLater(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<Set<Integer>> observeFollowedAnimeIds() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.distinctUntilChanged((Flow)FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super Set<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Flow flow;
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        if (uid == 0) {
                            flow = FlowKt.flowOf((Object)SetsKt.emptySet());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectFollowedAnimeIds(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = FlowKt.onStart((Flow)((Flow)new Flow<Set<? extends Integer>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof observeFollowedAnimeIds$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ observeFollowedAnimeIds$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof observeFollowedAnimeIds$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ observeFollowedAnimeIds$lambda$0$$inlined$map$1$2 this$0;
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
                                                            var8_8 = (List)value;
                                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                            $continuation.label = 1;
                                                            if (var7_7.emit((Object)CollectionsKt.toSet((Iterable)var8_8), (Continuation)$continuation) == var4_4) {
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
                            }), (Function2)((Function2)new Function2<FlowCollector<? super Set<? extends Integer>>, Continuation<? super Unit>, Object>(null){
                                private int label;
                                private /* synthetic */ Object L$0;
                                {
                                    super(2, (Continuation)var1_1);
                                    void var1_1;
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
                                            void $this$onStart;
                                            ResultKt.throwOnFailure((Object)$result);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                                            this.label = 1;
                                            if ($this$onStart.emit((Object)SetsKt.emptySet(), (Continuation)this) != object) return Unit.INSTANCE;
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
                                    observeFollowedAnimeIds.1.2 var2_2;
                                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                                    v0.L$0 = var1_1;
                                    return (Continuation)var2_2;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(FlowCollector<? super Set<Integer>> p1, Continuation<? super Unit> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }));
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)flow, (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        })));
    }

    @Override
    public final Flow<Set<String>> observeWatchedDownloadIds() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.distinctUntilChanged((Flow)FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super Set<? extends String>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Flow flow;
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        if (uid <= 0) {
                            flow = FlowKt.flowOf((Object)SetsKt.emptySet());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getDatabase$p(this.this$0).getDownloadedEpisodeQueries().selectWatchedDownloadIds(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = FlowKt.onStart((Flow)((Flow)new Flow<Set<? extends String>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof observeWatchedDownloadIds$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ observeWatchedDownloadIds$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof observeWatchedDownloadIds$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ observeWatchedDownloadIds$lambda$0$$inlined$map$1$2 this$0;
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
                                                            var8_8 = (List)value;
                                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                            $continuation.label = 1;
                                                            if (var7_7.emit((Object)CollectionsKt.toSet((Iterable)var8_8), (Continuation)$continuation) == var4_4) {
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
                            }), (Function2)((Function2)new Function2<FlowCollector<? super Set<? extends String>>, Continuation<? super Unit>, Object>(null){
                                private int label;
                                private /* synthetic */ Object L$0;
                                {
                                    super(2, (Continuation)var1_1);
                                    void var1_1;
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
                                            void $this$onStart;
                                            ResultKt.throwOnFailure((Object)$result);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                                            this.label = 1;
                                            if ($this$onStart.emit((Object)SetsKt.emptySet(), (Continuation)this) != object) return Unit.INSTANCE;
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
                                    observeWatchedDownloadIds.1.2 var2_2;
                                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                                    v0.L$0 = var1_1;
                                    return (Continuation)var2_2;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(FlowCollector<? super Set<String>> p1, Continuation<? super Unit> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }));
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)flow, (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        })));
    }

    @Override
    public final Flow<List<ProfileAnimeItem>> observeFavoritesWithAnime() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends ProfileAnimeItem>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectFavoritesWithAnime(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<List<? extends ProfileAnimeItem>>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeFavoritesWithAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeFavoritesWithAnime$lambda$0$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeFavoritesWithAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeFavoritesWithAnime$lambda$0$$inlined$map$1$2 this$0;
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
                                                        var8_8 = (List)value;
                                                        $this$map$iv = var8_8;
                                                        var9_9 = $this$map$iv;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                            item$iv$iv /* !! */  = (SelectFavoritesWithAnime)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(new ProfileAnimeItem(it.getAnime_id(), it.getAnime_name(), it.getAnime_name_alternative(), it.getAnime_poster(), it.getUpdated_at(), AnimeType.Companion.fromString(it.getAnime_type()), (int)it.getEpisode_count()));
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl46
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl46:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<ProfileAnimeItem>> observeWatchingWithAnime() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends ProfileAnimeItem>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatchingWithAnime(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<List<? extends ProfileAnimeItem>>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeWatchingWithAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeWatchingWithAnime$lambda$0$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeWatchingWithAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeWatchingWithAnime$lambda$0$$inlined$map$1$2 this$0;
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
                                                        var8_8 = (List)value;
                                                        $this$map$iv = var8_8;
                                                        var9_9 = $this$map$iv;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                            item$iv$iv /* !! */  = (SelectWatchingWithAnime)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(new ProfileAnimeItem(it.getAnime_id(), it.getAnime_name(), it.getAnime_name_alternative(), it.getAnime_poster(), it.getUpdated_at(), AnimeType.Companion.fromString(it.getAnime_type()), (int)it.getEpisode_count()));
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl46
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl46:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<ProfileAnimeItem>> observeViewsWithAnime() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends ProfileAnimeItem>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectViewsWithAnime(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<List<? extends ProfileAnimeItem>>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeViewsWithAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeViewsWithAnime$lambda$0$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeViewsWithAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeViewsWithAnime$lambda$0$$inlined$map$1$2 this$0;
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
                                                        var8_8 = (List)value;
                                                        $this$map$iv = var8_8;
                                                        var9_9 = $this$map$iv;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                            item$iv$iv /* !! */  = (SelectViewsWithAnime)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(new ProfileAnimeItem(it.getAnime_id(), it.getAnime_name(), it.getAnime_name_alternative(), it.getAnime_poster(), it.getUpdated_at(), AnimeType.Companion.fromString(it.getAnime_type()), (int)it.getEpisode_count()));
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl46
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl46:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<List<ProfileAnimeItem>> observeWatchLaterWithAnime() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends ProfileAnimeItem>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatchLaterWithAnime(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<List<? extends ProfileAnimeItem>>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeWatchLaterWithAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeWatchLaterWithAnime$lambda$0$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeWatchLaterWithAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeWatchLaterWithAnime$lambda$0$$inlined$map$1$2 this$0;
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
                                                        var8_8 = (List)value;
                                                        $this$map$iv = var8_8;
                                                        var9_9 = $this$map$iv;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                            item$iv$iv /* !! */  = (SelectWatchLaterWithAnime)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(new ProfileAnimeItem(it.getAnime_id(), it.getAnime_name(), it.getAnime_name_alternative(), it.getAnime_poster(), it.getUpdated_at(), AnimeType.Companion.fromString(it.getAnime_type()), (int)it.getEpisode_count()));
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl46
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl46:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object isFavorite(int animeId, Continuation<? super Boolean> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).isFavorite(this.$animeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne()).longValue() > 0L ? 1 : 0) != 0);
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
        }), (Continuation)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object isWatching(int animeId, Continuation<? super Boolean> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).isWatching(this.$animeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne()).longValue() > 0L ? 1 : 0) != 0);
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
        }), (Continuation)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object isView(int animeId, Continuation<? super Boolean> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).isView(this.$animeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne()).longValue() > 0L ? 1 : 0) != 0);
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
        }), (Continuation)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object isWatchLater(int animeId, Continuation<? super Boolean> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).isWatchLater(this.$animeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne()).longValue() > 0L ? 1 : 0) != 0);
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
        }), (Continuation)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object addFavorite-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof addFavorite.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.addFavorite-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstAdd-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super String>, ? extends Object>)((Function2)new Function2<String, Continuation<? super String>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                Object object2 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).addFavorite$3a0a37ce((String)token, this.$animeId, (Continuation<? super String>)((Continuation)this));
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
                        void var1_1;
                        addFavorite.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(String p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$animeId = var2_2;
                        super(3, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        String string2 = (String)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).insertFavorite(this.$animeId, n, string2);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, String p2, Continuation<? super Unit> p3) {
                        void var2_2;
                        void var1_1;
                        var var3_3;
                        var3_3 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = var1_1;
                        var3_3.L$0 = var2_2;
                        return var3_3.invokeSuspend(Unit.INSTANCE);
                    }
                }), "favorito", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object removeFavorite-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof removeFavorite.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.removeFavorite-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstRemove-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.this$0).removeFavorite$3a0a37ce((String)token, this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                        removeFavorite.2 var2_2;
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
                }), (Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<Integer, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).deleteFavorite(this.$animeId, n);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        removeFavorite.3 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = ((Number)var1_1).intValue();
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create((int)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), "favorito", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object addWatching-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof addWatching.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.addWatching-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstAdd-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super String>, ? extends Object>)((Function2)new Function2<String, Continuation<? super String>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                Object object2 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).addWatching$3a0a37ce((String)token, this.$animeId, (Continuation<? super String>)((Continuation)this));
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
                        void var1_1;
                        addWatching.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(String p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$animeId = var2_2;
                        super(3, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void uid;
                        void var1_1;
                        int n = this.I$0;
                        String string2 = (String)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).insertWatching(this.$animeId, (int)uid, string2);
                        UserListsRepositoryImpl.access$scheduleTopicChanges(this.this$0, n, CollectionsKt.listOf((Object)Boxing.boxInt((int)this.$animeId)), CollectionsKt.emptyList());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, String p2, Continuation<? super Unit> p3) {
                        void var2_2;
                        void var1_1;
                        var var3_3;
                        var3_3 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = var1_1;
                        var3_3.L$0 = var2_2;
                        return var3_3.invokeSuspend(Unit.INSTANCE);
                    }
                }), "watching", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object removeWatching-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof removeWatching.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.removeWatching-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstRemove-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.this$0).removeWatching$3a0a37ce((String)token, this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                        removeWatching.2 var2_2;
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
                }), (Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<Integer, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void uid;
                        void var1_1;
                        int n = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).deleteWatching(this.$animeId, (int)uid);
                        UserListsRepositoryImpl.access$scheduleTopicChanges(this.this$0, n, CollectionsKt.emptyList(), CollectionsKt.listOf((Object)Boxing.boxInt((int)this.$animeId)));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        removeWatching.3 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = ((Number)var1_1).intValue();
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create((int)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), "watching", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object addView-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof addView.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.addView-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstAdd-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super String>, ? extends Object>)((Function2)new Function2<String, Continuation<? super String>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                Object object2 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).addView$3a0a37ce((String)token, this.$animeId, (Continuation<? super String>)((Continuation)this));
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
                        void var1_1;
                        addView.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(String p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$animeId = var2_2;
                        super(3, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        String string2 = (String)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).insertView(this.$animeId, n, string2);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, String p2, Continuation<? super Unit> p3) {
                        void var2_2;
                        void var1_1;
                        var var3_3;
                        var3_3 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = var1_1;
                        var3_3.L$0 = var2_2;
                        return var3_3.invokeSuspend(Unit.INSTANCE);
                    }
                }), "vista", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object removeView-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof removeView.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.removeView-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstRemove-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.this$0).removeView$3a0a37ce((String)token, this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                        removeView.2 var2_2;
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
                }), (Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<Integer, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).deleteView(this.$animeId, n);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        removeView.3 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = ((Number)var1_1).intValue();
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create((int)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), "vista", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object addWatchLater-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof addWatchLater.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.addWatchLater-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstAdd-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super String>, ? extends Object>)((Function2)new Function2<String, Continuation<? super String>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                Object object2 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).addWatchlater$3a0a37ce((String)token, this.$animeId, (Continuation<? super String>)((Continuation)this));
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
                        void var1_1;
                        addWatchLater.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(String p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function3)new Function3<Integer, String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$animeId = var2_2;
                        super(3, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        String string2 = (String)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).insertWatchLater(this.$animeId, n, string2);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, String p2, Continuation<? super Unit> p3) {
                        void var2_2;
                        void var1_1;
                        var var3_3;
                        var3_3 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = var1_1;
                        var3_3.L$0 = var2_2;
                        return var3_3.invokeSuspend(Unit.INSTANCE);
                    }
                }), "watchlater", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object removeWatchLater-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof removeWatchLater.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.removeWatchLater-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                v0 = this.serverFirstRemove-yxL6bBk(animeId, (Function2<? super String, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        String string2 = (String)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void token;
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                this.label = 1;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.this$0).removeWatchlater$3a0a37ce((String)token, this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                        removeWatchLater.2 var2_2;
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
                }), (Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<Integer, Continuation<? super Unit>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ int I$0;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        int n = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).deleteWatchLater(this.$animeId, n);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        removeWatchLater.3 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.I$0 = ((Number)var1_1).intValue();
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(int p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create((int)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), "watchlater", (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object serverFirstAdd-yxL6bBk(int animeId, Function2<? super String, ? super Continuation<? super String>, ? extends Object> apiCall, Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> localInsert, String listName, Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof serverFirstAdd.1)) ** GOTO lbl-1000
        var10_7 = $completion /* !! */ ;
        if ((var10_7.label & -2147483648) != 0) {
            var10_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                UserListsRepositoryImpl L$3$5f790d9c;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = UserListsRepositoryImpl.access$serverFirstAdd-yxL6bBk(this.this$0, 0, null, null, null, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var11_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$serverFirstAdd_yxL6bBk_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                session = $this$serverFirstAdd_yxL6bBk_u24lambda_u240.requireListSession();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(apiCall);
                $continuation.L$1 = localInsert;
                $continuation.L$2 = listName;
                $continuation.L$3$5f790d9c = $this$serverFirstAdd_yxL6bBk_u24lambda_u240;
                $continuation.L$4 = session;
                $continuation.I$0 = animeId;
                $continuation.label = 1;
                v0 = apiCall.invoke((Object)session.getToken(), (Object)$continuation);
                ** if (v0 != var11_9) goto lbl28
lbl27:
                // 1 sources

                return var11_9;
lbl28:
                // 1 sources

                ** GOTO lbl40
            }
            case 1: {
                animeId = $continuation.I$0;
                session = (SessionState.LoggedIn)$continuation.L$4;
                $this$serverFirstAdd_yxL6bBk_u24lambda_u240 = $continuation.L$3$5f790d9c;
                listName = (String)$continuation.L$2;
                localInsert = (Function3)$continuation.L$1;
                apiCall = (Function2)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                confirmed = (String)v0;
                $this$iv = $this$serverFirstAdd_yxL6bBk_u24lambda_u240.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "\ud83d\udce4 Add " + listName + " [" + animeId + "] \u2014 Servidor OK";
                }
                {
                    catch (InvalidTokenException e) {
                        $this$iv = $this$serverFirstAdd_yxL6bBk_u24lambda_u240.log;
                        $this$iv.getTag();
                        severity$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\ud83d\udd12 Add " + listName + " [" + animeId + "] \u2014 Token inv\u00e1lido (401)";
                        }
                        if ($this$serverFirstAdd_yxL6bBk_u24lambda_u240.getUserId() == session.getUser().getId()) {
                            $this$serverFirstAdd_yxL6bBk_u24lambda_u240.sessionManager.forceLogout(LogoutReason.SESSION_EXPIRED);
                        }
                        throw e;
                    }
                }
                ua = confirmed;
                if ($this$serverFirstAdd_yxL6bBk_u24lambda_u240.getUserId() != session.getUser().getId()) {
                    throw new CancellationException("La cuenta cambi\u00f3 durante el guardado");
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)severity$iv$iv);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$2 = listName;
                $continuation.L$3$5f790d9c = $this$serverFirstAdd_yxL6bBk_u24lambda_u240;
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)ua);
                $continuation.I$0 = animeId;
                $continuation.label = 2;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object>)localInsert, session, ua, null){
                    private int label;
                    private /* synthetic */ Function3<Integer, String, Continuation<? super Unit>, Object> $localInsert;
                    private /* synthetic */ SessionState.LoggedIn $session;
                    private /* synthetic */ String $ua;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$localInsert = var1_1;
                        this.$session = var2_2;
                        this.$ua = var3_3;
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
                                if (this.$localInsert.invoke((Object)Boxing.boxInt((int)this.$session.getUser().getId()), (Object)this.$ua, (Object)((Object)this)) != object) return Unit.INSTANCE;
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
                }), (Continuation)$continuation) == var11_9) {
                    return var11_9;
                }
                ** GOTO lbl90
            }
            case 2: {
                animeId = $continuation.I$0;
                (String)$continuation.L$5;
                (SessionState.LoggedIn)$continuation.L$4;
                $this$serverFirstAdd_yxL6bBk_u24lambda_u240 = $continuation.L$3$5f790d9c;
                listName = (String)$continuation.L$2;
                (Function3)$continuation.L$1;
                (Function2)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)ua);
lbl90:
                    // 2 sources

                    $this$iv = $this$serverFirstAdd_yxL6bBk_u24lambda_u240.log;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (var2_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "\ud83d\udcbe Add " + listName + " [" + (int)var1_1 + "] \u2014 Local OK";
                    }
                    var5_6 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var5_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var5_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object serverFirstRemove-yxL6bBk(int animeId, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> apiCall, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> localDelete, String listName, Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof serverFirstRemove.1)) ** GOTO lbl-1000
        var9_7 = $completion /* !! */ ;
        if ((var9_7.label & -2147483648) != 0) {
            var9_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                UserListsRepositoryImpl L$3$5f790d9c;
                Object L$4;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = UserListsRepositoryImpl.access$serverFirstRemove-yxL6bBk(this.this$0, 0, null, null, null, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var10_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$serverFirstRemove_yxL6bBk_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                session = $this$serverFirstRemove_yxL6bBk_u24lambda_u240.requireListSession();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(apiCall);
                $continuation.L$1 = localDelete;
                $continuation.L$2 = listName;
                $continuation.L$3$5f790d9c = $this$serverFirstRemove_yxL6bBk_u24lambda_u240;
                $continuation.L$4 = session;
                $continuation.I$0 = animeId;
                $continuation.label = 1;
                if (apiCall.invoke((Object)session.getToken(), (Object)$continuation) == var10_10) {
                    return var10_10;
                }
                ** GOTO lbl38
            }
            case 1: {
                animeId = $continuation.I$0;
                session = (SessionState.LoggedIn)$continuation.L$4;
                $this$serverFirstRemove_yxL6bBk_u24lambda_u240 = $continuation.L$3$5f790d9c;
                listName = (String)$continuation.L$2;
                localDelete = (Function2)$continuation.L$1;
                apiCall = (Function2)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl38:
                // 2 sources

                $this$iv = $this$serverFirstRemove_yxL6bBk_u24lambda_u240.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "\ud83d\udce4 Remove " + listName + " [" + animeId + "] \u2014 Servidor OK";
                }
                {
                    catch (InvalidTokenException e) {
                        $this$iv = $this$serverFirstRemove_yxL6bBk_u24lambda_u240.log;
                        $this$iv.getTag();
                        severity$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_3) <= 0) {
                            "\ud83d\udd12 Remove " + listName + " [" + animeId + "] \u2014 Token inv\u00e1lido (401)";
                        }
                        if ($this$serverFirstRemove_yxL6bBk_u24lambda_u240.getUserId() == session.getUser().getId()) {
                            $this$serverFirstRemove_yxL6bBk_u24lambda_u240.sessionManager.forceLogout(LogoutReason.SESSION_EXPIRED);
                        }
                        throw e;
                    }
                }
                if ($this$serverFirstRemove_yxL6bBk_u24lambda_u240.getUserId() != session.getUser().getId()) {
                    throw new CancellationException("La cuenta cambi\u00f3 durante el guardado");
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$2 = listName;
                $continuation.L$3$5f790d9c = $this$serverFirstRemove_yxL6bBk_u24lambda_u240;
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.I$0 = animeId;
                $continuation.label = 2;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object>)localDelete, session, null){
                    private int label;
                    private /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $localDelete;
                    private /* synthetic */ SessionState.LoggedIn $session;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$localDelete = var1_1;
                        this.$session = var2_2;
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
                                if (this.$localDelete.invoke((Object)Boxing.boxInt((int)this.$session.getUser().getId()), (Object)((Object)this)) != object) return Unit.INSTANCE;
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
                }), (Continuation)$continuation) == var10_10) {
                    return var10_10;
                }
                ** GOTO lbl83
            }
            case 2: {
                animeId = $continuation.I$0;
                (SessionState.LoggedIn)$continuation.L$4;
                $this$serverFirstRemove_yxL6bBk_u24lambda_u240 = $continuation.L$3$5f790d9c;
                listName = (String)$continuation.L$2;
                (Function2)$continuation.L$1;
                (Function2)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)e);
lbl83:
                    // 2 sources

                    $this$iv = $this$serverFirstRemove_yxL6bBk_u24lambda_u240.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "\ud83d\udcbe Remove " + listName + " [" + (int)var1_1 + "] \u2014 Local OK";
                    }
                    var5_6 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var5_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var5_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final SessionState.LoggedIn requireListSession() {
        Object object = this.sessionManager.getSessionState().getValue();
        SessionState.LoggedIn loggedIn = object instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)object : null;
        if (loggedIn == null) {
            throw new IllegalStateException("Inicia sesi\u00f3n para modificar tus listas".toString());
        }
        return loggedIn;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object hasAnyLocalLists(Continuation<? super Boolean> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).hasAnyLocalLists(UserListsRepositoryImpl.access$getUserId(this.this$0), UserListsRepositoryImpl.access$getUserId(this.this$0), UserListsRepositoryImpl.access$getUserId(this.this$0), UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne()).longValue() > 0L ? 1 : 0) != 0);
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
        }), (Continuation)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object needsReverseSync(Continuation<? super Boolean> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, null){
            private Object L$0;
            private DatabaseMigrationSource L$1$5f790d9c;
            private Object L$2;
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var3_3 = source = (String)UserListsRepositoryImpl.access$getMigrationQueries(this.this$0).getMigrationSource().executeAsOneOrNull();
                        var2_4 = DatabaseMigrationSource.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.L$1$5f790d9c = var2_4;
                        this.L$2 = var3_3;
                        this.label = 1;
                        v0 = UserListsRepositoryImpl.access$getAppSettings$p(this.this$0).hasCompletedReverseSync(UserListsRepositoryImpl.access$getUserId(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        var3_3 = (String)this.L$2;
                        (String)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        v0 = var1_1;
lbl22:
                        // 2 sources

                        var1_1 = v0;
                        return Boxing.boxBoolean((boolean)DatabaseMigrationSource.requiresReverseSync(var3_3, (Boolean)var1_1));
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
        }), (Continuation)var1_1);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object syncAllLists-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof syncAllLists.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.syncAllLists-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.librarySyncMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl21
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl21:
                // 3 sources

                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                v0 = this.syncAllListsLocked-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
                ** if (v0 != var4_5) goto lbl26
lbl25:
                // 1 sources

                return var4_5;
lbl26:
                // 1 sources

                ** GOTO lbl32
            }
            case 2: {
                $this$withLock_u24default$iv = var3_2.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = ((Result)var2_3).unbox-impl();
lbl32:
                    // 2 sources

                    var2_3 = v0;
                }
                catch (Throwable var2_4) {
                    var1_1.unlock(null);
                    throw var2_4;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object syncAllListsLocked-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[SWITCH], 11[CASE]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object refreshAllLists-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof refreshAllLists.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.refreshAllLists-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.librarySyncMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl21
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl21:
                // 3 sources

                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                v0 = this.refreshAllListsLocked-IoAF18A((Continuation<? super Result<Unit>>)$continuation);
                ** if (v0 != var4_5) goto lbl26
lbl25:
                // 1 sources

                return var4_5;
lbl26:
                // 1 sources

                ** GOTO lbl32
            }
            case 2: {
                $this$withLock_u24default$iv = var3_2.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = ((Result)var2_3).unbox-impl();
lbl32:
                    // 2 sources

                    var2_3 = v0;
                }
                catch (Throwable var2_4) {
                    var1_1.unlock(null);
                    throw var2_4;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object refreshAllListsLocked-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [51[CASE], 29[SWITCH]], but top level block is 22[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object applyFullLists(UserDataDto data, int uid, Continuation<? super Unit> $completion) {
        if (!($completion instanceof applyFullLists.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                UserDataDto L$0$5f790d9c;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return UserListsRepositoryImpl.access$applyFullLists(this.this$0, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .L$0$5f790d9c = data;
                $continuation /* !! */ .I$0 = uid;
                $continuation /* !! */ .label = 1;
                v0 = this.pendingProgress(uid, (Continuation<? super List<WatchProgress>>)$continuation /* !! */ );
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                uid = $continuation /* !! */ .I$0;
                data = $continuation /* !! */ .L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                pending = (List)v0;
                $this$map$iv = pending;
                $continuation /* !! */  = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    item$iv$iv = $this$mapTo$iv$iv.next();
                    var7_7 = (WatchProgress)item$iv$iv;
                    var8_8 = destination$iv$iv /* !! */ ;
                    var8_8.add(Boxing.boxInt((int)it.getAnimeId()));
                }
                pendingAnimes = CollectionsKt.toSet((Iterable)((List)destination$iv$iv /* !! */ ));
                $this$map$iv = pending;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                var6_6 = $this$mapTo$iv$iv.iterator();
                while (var6_6.hasNext()) {
                    item$iv$iv = var6_6.next();
                    $this$mapTo$iv$iv = (WatchProgress)item$iv$iv;
                    var8_8 = destination$iv$iv;
                    var8_8.add(Boxing.boxInt((int)it.getEpisodeId()));
                }
                pendingEpisodes = CollectionsKt.toSet((Iterable)((List)var3_3));
                Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, applyFullLists$lambda$2(com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl int com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataDto java.util.Set java.util.Set app.cash.sqldelight.TransactionWithoutReturn ), (Lapp/cash/sqldelight/TransactionWithoutReturn;)Lkotlin/Unit;)((UserListsRepositoryImpl)this, (int)uid, (UserDataDto)var1_1, (Set)pendingAnimes, (Set)pendingEpisodes), (int)1, null);
                this.scheduleTopicReconciliation((int)var2_2);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object migrateGuestData(Continuation<? super Integer> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Integer>, Object>(this, null){
            private int I$0;
            private int I$1;
            private int I$2;
            private int I$3;
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private Object L$7;
            private Object L$8;
            private boolean Z$0;
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block34: {
                    block33: {
                        var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                uid = UserListsRepositoryImpl.access$getUserId(this.this$0);
                                if (uid <= 0) {
                                    return Boxing.boxInt((int)0);
                                }
                                total = (int)((Number)UserListsRepositoryImpl.access$getQueries(this.this$0).countGuestData().executeAsOne()).longValue();
                                if (total <= 0) break block34;
                                now = TimeProviderKt.getUtcNow();
                                this.L$0 = now;
                                this.I$0 = uid;
                                this.I$1 = total;
                                this.label = 1;
                                v0 = this.this$0.needsReverseSync((Continuation<? super Boolean>)((Continuation)this));
                                if (v0 == var23_2) {
                                    return var23_2;
                                }
                                ** GOTO lbl25
                            }
                            case 1: {
                                total = this.I$1;
                                uid = this.I$0;
                                now = (String)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl25:
                                // 2 sources

                                if (!(reverseSyncPending = ((Boolean)v0).booleanValue())) ** GOTO lbl36
                                Transacter.DefaultImpls.transaction$default((Transacter)((Transacter)UserListsRepositoryImpl.access$getQueries(this.this$0)), (boolean)false, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0(com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl int java.lang.String app.cash.sqldelight.TransactionWithoutReturn ), (Lapp/cash/sqldelight/TransactionWithoutReturn;)Lkotlin/Unit;)((UserListsRepositoryImpl)this.this$0, (int)uid, (String)now), (int)1, null);
                                $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                var10_9 = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Info;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "\ud83d\udd04 migrateGuestData: " + total + " items migrados \u2014 upload delegado a reverse sync";
                                }
                                break block34;
lbl36:
                                // 1 sources

                                guestFavorites = UserListsRepositoryImpl.access$getQueries(this.this$0).selectFavoritesForSync(0).executeAsList();
                                guestViews = UserListsRepositoryImpl.access$getQueries(this.this$0).selectViewsForSync(0).executeAsList();
                                guestWatching = UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatchingForSync(0).executeAsList();
                                guestWatchLater = UserListsRepositoryImpl.access$getQueries(this.this$0).selectWatchLaterForSync(0).executeAsList();
                                guestProgress = UserListsRepositoryImpl.access$getQueries(this.this$0).getLatestProgressForSync(0).executeAsList();
                                Transacter.DefaultImpls.transaction$default((Transacter)((Transacter)UserListsRepositoryImpl.access$getQueries(this.this$0)), (boolean)false, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$2(com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl int java.lang.String app.cash.sqldelight.TransactionWithoutReturn ), (Lapp/cash/sqldelight/TransactionWithoutReturn;)Lkotlin/Unit;)((UserListsRepositoryImpl)this.this$0, (int)uid, (String)now), (int)1, null);
                                $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                $result = (BaseLogger)$this$iv;
                                severity$iv$iv /* !! */  = Severity.Info;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ ) <= 0) {
                                    "\ud83d\udd04 migrateGuestData: " + total + " items migrados (user_id=0 \u2192 uid=" + uid + ")";
                                }
                                token = UserListsRepositoryImpl.access$getSessionManager$p(this.this$0).getToken();
                                hasDataToUpload = ((Collection)guestFavorites).isEmpty() == false != false || ((Collection)guestViews).isEmpty() == false != false || ((Collection)guestWatching).isEmpty() == false != false || ((Collection)guestWatchLater).isEmpty() == false != false || ((Collection)guestProgress).isEmpty() == false != false ? 1 : 0;
                                uploadSuccess = 0;
                                if (token == null || hasDataToUpload == 0) break;
                                $this$map$iv = guestFavorites;
                                severity$iv$iv /* !! */  = $this$map$iv;
                                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                for (E item$iv$iv : $this$mapTo$iv$iv) {
                                    var18_26 = (SelectFavoritesForSync)item$iv$iv;
                                    var19_27 = destination$iv$iv /* !! */ ;
                                    var19_27.add(new ReverseSyncListItem(it.getAnime_id(), now));
                                }
                                $this$map$iv = guestViews;
                                var19_27 = (List)destination$iv$iv /* !! */ ;
                                $this$mapTo$iv$iv = $this$map$iv;
                                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                for (E item$iv$iv : $this$mapTo$iv$iv) {
                                    it = (SelectViewsForSync)item$iv$iv;
                                    var20_28 = destination$iv$iv /* !! */ ;
                                    var20_28.add(new ReverseSyncListItem(it.getAnime_id(), now));
                                }
                                $this$map$iv = guestWatching;
                                var20_28 = (List)destination$iv$iv /* !! */ ;
                                $this$mapTo$iv$iv = $this$map$iv;
                                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                for (E item$iv$iv : $this$mapTo$iv$iv) {
                                    it = (SelectWatchingForSync)item$iv$iv;
                                    var21_29 = destination$iv$iv /* !! */ ;
                                    var21_29.add(new ReverseSyncListItem(it.getAnime_id(), now));
                                }
                                var21_29 = (List)destination$iv$iv /* !! */ ;
                                $this$mapTo$iv$iv = $this$map$iv = (Iterable)guestWatchLater;
                                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                for (E item$iv$iv : $this$mapTo$iv$iv) {
                                    it = (SelectWatchLaterForSync)item$iv$iv;
                                    var22_30 = destination$iv$iv /* !! */ ;
                                    var22_30.add(new ReverseSyncListItem(it.getAnime_id(), now));
                                }
                                var22_30 = (List)destination$iv$iv /* !! */ ;
                                $this$map$iv = guestProgress;
                                $this$mapTo$iv$iv = $this$filter$iv;
                                destination$iv$iv /* !! */  = new ArrayList<E>();
                                var16_22 = $this$filterTo$iv$iv.iterator();
                                while (var16_22.hasNext()) {
                                    element$iv$iv /* !! */  = var16_22.next();
                                    it = (WatchProgressEntity)element$iv$iv /* !! */ ;
                                    if (!(it.getDuration_ms() > 0L)) continue;
                                    destination$iv$iv /* !! */ .add(element$iv$iv /* !! */ );
                                }
                                var16_22 = (List)destination$iv$iv /* !! */ ;
                                $this$filter$iv = (Iterable)var16_22;
                                $this$filterTo$iv$iv = this.this$0;
                                destination$iv$iv /* !! */  = $this$map$iv;
                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                element$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
                                while (element$iv$iv /* !! */ .hasNext()) {
                                    item$iv$iv = element$iv$iv /* !! */ .next();
                                    $this$mapTo$iv$iv = (WatchProgressEntity)item$iv$iv;
                                    var16_22 = destination$iv$iv;
                                    var16_22.add(new ReverseSyncProgress(p.getEpisode_id(), p.getAnime_id(), p.getEpisode_number(), RangesKt.coerceAtLeast((long)p.getPosition_ms(), (long)0L), p.getDuration_ms(), p.getCompleted(), UserListsRepositoryImpl.access$toValidDate((UserListsRepositoryImpl)$this$filterTo$iv$iv, p.getUpdated_at())));
                                }
                                destination$iv$iv = var16_22 = (List)destination$iv$iv;
                                $this$filterTo$iv$iv = var22_30;
                                p = var21_29;
                                var16_22 = var20_28;
                                element$iv$iv /* !! */  = var19_27;
                                payload = new ReverseSyncPayload((List<ReverseSyncListItem>)element$iv$iv /* !! */ , (List<ReverseSyncListItem>)var16_22, (List<ReverseSyncListItem>)p, (List<ReverseSyncListItem>)$this$filterTo$iv$iv, (List<ReverseSyncProgress>)destination$iv$iv);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)now);
                                this.L$1 = guestFavorites;
                                this.L$2 = guestViews;
                                this.L$3 = guestWatching;
                                this.L$4 = guestWatchLater;
                                this.L$5 = guestProgress;
                                this.L$6 = token;
                                this.L$7 = SpillingKt.nullOutSpilledVariable((Object)payload);
                                this.I$0 = uid;
                                this.I$1 = total;
                                this.Z$0 = reverseSyncPending;
                                this.I$2 = hasDataToUpload;
                                this.I$3 = 0;
                                this.label = 2;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.this$0).restoreFromApp(token, payload, (Continuation<? super Unit>)((Continuation)this)) == var23_2) {
                                    return var23_2;
                                }
                                ** GOTO lbl157
                            }
                            case 2: {
                                uploadSuccess = this.I$3;
                                hasDataToUpload = this.I$2;
                                reverseSyncPending = this.Z$0;
                                total = this.I$1;
                                uid = this.I$0;
                                payload = (ReverseSyncPayload)this.L$7;
                                token = (String)this.L$6;
                                guestProgress = (List)this.L$5;
                                guestWatchLater = (List)this.L$4;
                                guestWatching = (List)this.L$3;
                                guestViews = (List)this.L$2;
                                guestFavorites = (List)this.L$1;
                                now = (String)this.L$0;
                                ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl157:
                                // 2 sources

                                if (UserListsRepositoryImpl.access$getUserId(this.this$0) != uid) {
                                    throw new CancellationException("La cuenta cambi\u00f3 durante la reclamaci\u00f3n");
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)now);
                                this.L$1 = guestFavorites;
                                this.L$2 = guestViews;
                                this.L$3 = guestWatching;
                                this.L$4 = guestWatchLater;
                                this.L$5 = guestProgress;
                                this.L$6 = token;
                                this.L$7 = SpillingKt.nullOutSpilledVariable((Object)payload);
                                this.I$0 = uid;
                                this.I$1 = total;
                                this.Z$0 = reverseSyncPending;
                                this.I$2 = hasDataToUpload;
                                this.I$3 = uploadSuccess;
                                this.label = 3;
                                v1 = UserListsRepositoryImpl.access$getApiService$p(this.this$0).getAllLists(token, (Continuation<? super UserDataDto>)((Continuation)this));
                                ** if (v1 != var23_2) goto lbl176
lbl175:
                                // 1 sources

                                return var23_2;
lbl176:
                                // 1 sources

                                ** GOTO lbl194
                            }
                            case 3: {
                                uploadSuccess = this.I$3;
                                hasDataToUpload = this.I$2;
                                reverseSyncPending = this.Z$0;
                                total = this.I$1;
                                uid = this.I$0;
                                payload = (ReverseSyncPayload)this.L$7;
                                token = (String)this.L$6;
                                guestProgress = (List)this.L$5;
                                guestWatchLater = (List)this.L$4;
                                guestWatching = (List)this.L$3;
                                guestViews = (List)this.L$2;
                                guestFavorites = (List)this.L$1;
                                now = (String)this.L$0;
                                ResultKt.throwOnFailure((Object)destination$iv$iv);
                                v1 = destination$iv$iv;
lbl194:
                                // 2 sources

                                confirmed = (UserDataDto)v1;
                                if (UserListsRepositoryImpl.access$getUserId(this.this$0) != uid) {
                                    throw new CancellationException("La cuenta cambi\u00f3 durante la confirmaci\u00f3n");
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)now);
                                this.L$1 = guestFavorites;
                                this.L$2 = guestViews;
                                this.L$3 = guestWatching;
                                this.L$4 = guestWatchLater;
                                this.L$5 = guestProgress;
                                this.L$6 = token;
                                this.L$7 = SpillingKt.nullOutSpilledVariable((Object)payload);
                                this.L$8 = SpillingKt.nullOutSpilledVariable((Object)confirmed);
                                this.I$0 = var2_3;
                                this.I$1 = total;
                                this.Z$0 = reverseSyncPending;
                                this.I$2 = hasDataToUpload;
                                this.I$3 = uploadSuccess;
                                this.label = 4;
                                if (UserListsRepositoryImpl.access$applyFullLists(this.this$0, confirmed, uid, (Continuation)this) == var23_2) {
                                    return var23_2;
                                }
                                ** GOTO lbl235
                            }
                            case 4: {
                                uploadSuccess = this.I$3;
                                total = this.I$1;
                                (UserDataDto)this.L$8;
                                (ReverseSyncPayload)this.L$7;
                                token = (String)this.L$6;
                                guestProgress = (List)this.L$5;
                                guestWatchLater = (List)this.L$4;
                                guestWatching = (List)this.L$3;
                                guestViews = (List)this.L$2;
                                guestFavorites = (List)this.L$1;
                                (String)this.L$0;
                                try {
                                    ResultKt.throwOnFailure((Object)confirmed);
lbl235:
                                    // 2 sources

                                    uploadSuccess = 1;
                                    $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    var16_22 = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Info;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "\ud83d\udce4 migrateGuestData: subido al servidor (F:" + guestFavorites.size() + ", V:" + guestViews.size() + ", W:" + guestWatching.size() + ", WL:" + guestWatchLater.size() + ", P:" + guestProgress.size() + ")";
                                    }
                                    break block33;
                                }
                                catch (InvalidTokenException e) {
                                    $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    $this$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Warn;
                                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                    UserListsRepositoryImpl.access$getSessionManager$p(this.this$0).forceLogout(LogoutReason.SESSION_EXPIRED);
                                    throw e;
                                }
                                catch (Exception e) {
                                    this_$iv$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                                    (Throwable)e;
                                    $this$iv.getTag();
                                    $this$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Warn;
                                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                    break block33;
                                }
                            }
                        }
                        if (token != null) {
                            uploadSuccess = 1;
                        }
                    }
                    if (uploadSuccess != 0) {
                        Transacter.DefaultImpls.transaction$default((Transacter)((Transacter)UserListsRepositoryImpl.access$getQueries(this.this$0)), (boolean)false, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$13(com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl app.cash.sqldelight.TransactionWithoutReturn ), (Lapp/cash/sqldelight/TransactionWithoutReturn;)Lkotlin/Unit;)((UserListsRepositoryImpl)this.this$0), (int)1, null);
                        $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        p = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    } else if (token == null) {
                        $this$iv = UserListsRepositoryImpl.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        this_$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
                    }
                }
                return Boxing.boxInt((int)var3_4);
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
            private Object invoke(CoroutineScope p1, Continuation<? super Integer> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }

            /*
             * WARNING - void declaration
             */
            private static final Unit invokeSuspend$lambda$0(UserListsRepositoryImpl this$0, int $uid, String $now, TransactionWithoutReturn $this$transaction) {
                UserListsRepositoryImpl userListsRepositoryImpl;
                void var2_2;
                void var1_1;
                UserListsRepositoryImpl.access$getQueries(this$0).migrateFavorites($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateWatching($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateViews($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateWatchLater($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateProgress($uid);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateViewedEpisodes((int)var1_1, (String)var2_2);
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestFavorite();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestWatching();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestView();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestWatchLater();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestProgress();
                UserListsRepositoryImpl.access$getQueries(userListsRepositoryImpl).deleteGuestViewed();
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            private static final Unit invokeSuspend$lambda$2(UserListsRepositoryImpl this$0, int $uid, String $now, TransactionWithoutReturn $this$transaction) {
                void var2_2;
                void var1_1;
                UserListsRepositoryImpl userListsRepositoryImpl;
                UserListsRepositoryImpl.access$getQueries(this$0).migrateFavorites($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateWatching($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateViews($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateWatchLater($uid, $now);
                UserListsRepositoryImpl.access$getQueries(this$0).migrateProgress($uid);
                UserListsRepositoryImpl.access$getQueries(userListsRepositoryImpl).migrateViewedEpisodes((int)var1_1, (String)var2_2);
                return Unit.INSTANCE;
            }

            private static final Unit invokeSuspend$lambda$13(UserListsRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
                UserListsRepositoryImpl userListsRepositoryImpl;
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestFavorite();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestWatching();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestView();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestWatchLater();
                UserListsRepositoryImpl.access$getQueries(this$0).deleteGuestProgress();
                UserListsRepositoryImpl.access$getQueries(userListsRepositoryImpl).deleteGuestViewed();
                return Unit.INSTANCE;
            }
        }), (Continuation)var1_1);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object uploadLocalProgress-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof uploadLocalProgress.1)) ** GOTO lbl-1000
        var8_4 = $completion /* !! */ ;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                UserListsRepositoryImpl L$0$5f790d9c;
                Mutex L$1$5f790d9c;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.uploadLocalProgress-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$uploadLocalProgress_IoAF18A_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                var2_7 = $this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressUploadMutex;
                $completion$iv = $continuation;
                $continuation.L$0$5f790d9c = $this$uploadLocalProgress_IoAF18A_u24lambda_u240;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$completion$iv);
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$completion$iv) == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl32
            }
            case 1: {
                $completion$iv = $continuation.L$2;
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                $this$uploadLocalProgress_IoAF18A_u24lambda_u240 = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl32:
                // 3 sources

                network = (NetworkState)$this$uploadLocalProgress_IoAF18A_u24lambda_u240.networkMonitor.getState().getValue();
                if (network.isDetermined() && !network.isAvailable()) ** GOTO lbl95
                uid = $this$uploadLocalProgress_IoAF18A_u24lambda_u240.getUserId();
                v0 = $this$uploadLocalProgress_IoAF18A_u24lambda_u240.sessionManager.getToken();
                if (v0 == null) ** GOTO lbl95
                token = v0;
                $continuation.L$0$5f790d9c = $this$uploadLocalProgress_IoAF18A_u24lambda_u240;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$completion$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)network);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.I$0 = uid;
                $continuation.label = 2;
                v1 = $this$uploadLocalProgress_IoAF18A_u24lambda_u240.pendingProgress(uid, (Continuation<? super List<WatchProgress>>)$continuation);
                ** if (v1 != var9_6) goto lbl48
lbl47:
                // 1 sources

                return var9_6;
lbl48:
                // 1 sources

                ** GOTO lbl59
            }
            case 2: {
                uid = $continuation.I$0;
                token = (String)$continuation.L$4;
                network = (NetworkState)$continuation.L$3;
                $completion$iv = $continuation.L$2;
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                $this$uploadLocalProgress_IoAF18A_u24lambda_u240 = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl59:
                // 2 sources

                if (((List)v1).isEmpty() || !$this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryGate.tryStart(uid, Duration.getInWholeMilliseconds-impl((long)TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc((long)$this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryClock)))) ** GOTO lbl95
                $continuation.L$0$5f790d9c = $this$uploadLocalProgress_IoAF18A_u24lambda_u240;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$completion$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)network);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.I$0 = uid;
                $continuation.label = 3;
                if ($this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressDelivery.flush(uid, (Continuation<? super Unit>)$continuation) == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl85
            }
            case 3: {
                uid = $continuation.I$0;
                (String)$continuation.L$4;
                (NetworkState)$continuation.L$3;
                $continuation.L$2;
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                $this$uploadLocalProgress_IoAF18A_u24lambda_u240 = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl85:
                    // 2 sources

                    $this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryGate.succeeded(uid, Duration.getInWholeMilliseconds-impl((long)TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc((long)$this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryClock)));
                    ** GOTO lbl95
                    {
                        catch (Exception e) {
                            $this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryGate.failed(uid, Duration.getInWholeMilliseconds-impl((long)TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc((long)$this$uploadLocalProgress_IoAF18A_u24lambda_u240.progressRetryClock)));
                            if (e instanceof InvalidTokenException) {
                                var1_1.sessionManager.forceLogout(LogoutReason.SESSION_EXPIRED);
                            }
                            throw var3_9;
                        }
                    }
                    {
                        catch (Throwable var1_2) {
                            var2_7.unlock(null);
                            throw var1_2;
                        }
                    }
lbl95:
                    // 4 sources

                    $this$withLock_u24default$iv.unlock(null);
                    var1_1 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_3) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_3));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object applyDelta(SyncListsDeltaDto delta, int uid, Continuation<? super Unit> $completion) {
        if (!($completion instanceof applyDelta.1)) ** GOTO lbl-1000
        var4_5 = $completion;
        if ((var4_5.label & -2147483648) != 0) {
            var4_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                SyncListsDeltaDto L$0$5f790d9c;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return UserListsRepositoryImpl.access$applyDelta(this.this$0, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .L$0$5f790d9c = delta;
                $continuation /* !! */ .I$0 = uid;
                $continuation /* !! */ .label = 1;
                v0 = this.pendingProgress(uid, (Continuation<? super List<WatchProgress>>)$continuation /* !! */ );
                if (v0 == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                uid = $continuation /* !! */ .I$0;
                delta = $continuation /* !! */ .L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                pending = (List)v0;
                $this$map$iv = pending;
                $continuation /* !! */  = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    item$iv$iv = $this$mapTo$iv$iv.next();
                    var7_9 = (WatchProgress)item$iv$iv;
                    var8_10 = destination$iv$iv /* !! */ ;
                    var8_10.add(Boxing.boxInt((int)it.getAnimeId()));
                }
                pendingAnimes /* !! */  = CollectionsKt.toSet((Iterable)((List)destination$iv$iv /* !! */ ));
                $this$map$iv = pending;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                var6_7 = $this$mapTo$iv$iv.iterator();
                while (var6_7.hasNext()) {
                    item$iv$iv = var6_7.next();
                    $this$mapTo$iv$iv = (WatchProgress)item$iv$iv;
                    var8_10 = destination$iv$iv;
                    var8_10.add(Boxing.boxInt((int)it.getEpisodeId()));
                }
                pendingEpisodes = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, applyDelta$lambda$2(com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl int java.util.Set java.util.Set app.cash.sqldelight.TransactionWithoutReturn ), (Lapp/cash/sqldelight/TransactionWithoutReturn;)Lkotlin/Unit;)((SyncListsDeltaDto)delta, (UserListsRepositoryImpl)this, (int)uid, (Set)pendingAnimes /* !! */ , (Set)pendingEpisodes), (int)1, null);
                v1 = delta.getWatching();
                if (v1 != null) {
                    d = v1;
                    pendingAnimes /* !! */  = d.getAdded();
                    var6_8 = uid;
                    var7_9 = this;
                    delta = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    var1_1 = var1_1.iterator();
                    while (var1_1.hasNext()) {
                        item$iv$iv /* !! */  = var1_1.next();
                        item$iv$iv /* !! */  = (ListItemDto)item$iv$iv /* !! */ ;
                        var4_5 = destination$iv$iv;
                        var4_5.add(Boxing.boxInt((int)var3_4.getId()));
                    }
                    var4_5 = (List)var2_3;
                    super.scheduleTopicChanges(var6_8, (List<Integer>)var4_5, d.getRemoved());
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void scheduleTopicReconciliation(int uid) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private Mutex L$0$5f790d9c;
            private UserListsRepositoryImpl L$1$5f790d9c;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private int I$0;
            private boolean Z$0;
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            private /* synthetic */ int $uid;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$uid = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CASE], 7[SWITCH]], but top level block is 3[TRYBLOCK]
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
     */
    private final void scheduleTopicChanges(int uid, List<Integer> added, List<Integer> removed) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (added.isEmpty() && removed.isEmpty()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (List<Integer>)var2_2, (List<Integer>)var3_3, (int)var1_1, null){
            private Mutex L$1$5f790d9c;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private Object L$7;
            private int I$0;
            private int I$1;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            private /* synthetic */ List<Integer> $added;
            private /* synthetic */ List<Integer> $removed;
            private /* synthetic */ int $uid;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$added = var2_2;
                this.$removed = var3_3;
                this.$uid = $uid;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final Object invokeSuspend(Object $result) {
                block21: {
                    var2_5 = (CoroutineScope)this.L$0;
                    var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            var3_7 = UserListsRepositoryImpl.access$getTopicSyncMutex$p(this.this$0);
                            var4_8 = this.$added;
                            var5_9 = this.$removed;
                            var6_10 = this.this$0;
                            var7_11 = this.$uid;
                            this.L$0 = $this$launch;
                            this.L$1$5f790d9c = $this$withLock_u24default$iv;
                            this.L$2 = var4_8;
                            this.L$3 = var5_9;
                            this.L$4 = var6_10;
                            this.I$0 = var7_11;
                            this.label = 1;
                            if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var12_6) {
                                return var12_6;
                            }
                            ** GOTO lbl29
                        }
                        case 1: {
                            var7_11 = this.I$0;
                            var6_10 = (UserListsRepositoryImpl)this.L$4;
                            var5_9 = (List)this.L$3;
                            var4_8 = (List)this.L$2;
                            $this$withLock_u24default$iv = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure((Object)$result);
lbl29:
                            // 3 sources

                            $this$forEach$iv = CollectionsKt.distinct((Iterable)var4_8);
                            var8_12 = $this$forEach$iv.iterator();
                            break block21;
                        }
                        case 2: {
                            animeId = this.I$1;
                            var7_11 = this.I$0;
                            (CoroutineScope)this.L$7;
                            var8_12 = (Iterator<T>)this.L$5;
                            $this$forEach$iv = (Iterable)this.L$4;
                            var6_10 = (UserListsRepositoryImpl)this.L$3;
                            var5_9 = (List)this.L$2;
                            $this$withLock_u24default$iv = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure((Object)element$iv);
lbl46:
                            // 3 sources

                            while (true) {
                                $this$invokeSuspend_u24lambda_u240_u240_u240 = Result.constructor-impl((Object)Unit.INSTANCE);
                                ** GOTO lbl100
                                break;
                            }
                        }
                        case 3: {
                            animeId = this.I$1;
                            var7_11 = this.I$0;
                            (CoroutineScope)this.L$6;
                            var8_12 = (Iterator)this.L$4;
                            $this$forEach$iv = (Iterable)this.L$3;
                            var6_10 = (UserListsRepositoryImpl)this.L$2;
                            $this$withLock_u24default$iv = this.L$1$5f790d9c;
                            try {
                                ResultKt.throwOnFailure((Object)element$iv);
lbl62:
                                // 3 sources

                                while (true) {
                                    $this$invokeSuspend_u24lambda_u240_u241_u240 = Result.constructor-impl((Object)Unit.INSTANCE);
                                    ** GOTO lbl145
                                    break;
                                }
                            }
                            catch (Throwable var1_4) {
                                var3_7.unlock(null);
                                throw var1_4;
                            }
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                while (var8_12.hasNext()) {
                    element$iv = var8_12.next();
                    animeId = ((Number)element$iv).intValue();
                    var10_14 = $this$launch;
                    try {
                        $this$invokeSuspend_u24lambda_u240_u240_u240 = var10_14;
                        if (((Number)UserListsRepositoryImpl.access$getQueries(var6_10).isWatching(animeId, var7_11).executeAsOne()).longValue() <= 0L) ** GOTO lbl46
                        v0 = UserListsRepositoryImpl.access$getFirebaseService$p(var6_10);
                        v1 = FirebaseTopics.anime(animeId);
                        Boxing.boxInt((int)var7_11);
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = $this$withLock_u24default$iv;
                        this.L$2 = var5_9;
                        this.L$3 = var6_10;
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$forEach$iv);
                        this.L$5 = var8_12;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(element$iv);
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u240_u240_u240);
                        this.I$0 = var7_11;
                        this.I$1 = animeId;
                        this.label = 2;
                        if (v0.subscribeToTopic$7089f908$6ba04fe9(v1) == var12_6) ** break;
                        ** continue;
                        return var12_6;
                    }
                    catch (Throwable element$iv) {
                        $this$invokeSuspend_u24lambda_u240_u240_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)element$iv));
                    }
lbl100:
                    // 2 sources

                    v2 = Result.exceptionOrNull-impl((Object)$this$invokeSuspend_u24lambda_u240_u240_u240);
                    if (v2 == null) continue;
                    $this$invokeSuspend_u24lambda_u240_u240_u240 = v2;
                    error = v2;
                    $this$iv = UserListsRepositoryImpl.access$getLog$p(var6_10);
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
                    "No se pudo suscribir anime_" + animeId + ": " + error.getMessage();
                }
                $this$forEach$iv = CollectionsKt.distinct((Iterable)var5_9);
                var8_12 = $this$forEach$iv.iterator();
                while (var8_12.hasNext()) {
                    element$iv = var8_12.next();
                    animeId = ((Number)element$iv).intValue();
                    this_$iv$iv = $this$launch;
                    try {
                        $this$invokeSuspend_u24lambda_u240_u241_u240 = this_$iv$iv;
                        if (((Number)UserListsRepositoryImpl.access$getQueries(var6_10).isWatching(animeId, var7_11).executeAsOne()).longValue() != 0L) ** GOTO lbl62
                        v3 = UserListsRepositoryImpl.access$getFirebaseService$p(var6_10);
                        v4 = FirebaseTopics.anime(animeId);
                        Boxing.boxInt((int)var7_11);
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = $this$withLock_u24default$iv;
                        this.L$2 = var6_10;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$forEach$iv);
                        this.L$4 = var8_12;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(element$iv);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u240_u241_u240);
                        this.L$7 = null;
                        this.I$0 = var7_11;
                        this.I$1 = animeId;
                        this.label = 3;
                        if (v3.unsubscribeFromTopic$7089f908$6ba04fe9(v4) == var12_6) ** break;
                        ** continue;
                        return var12_6;
                    }
                    catch (Throwable element$iv) {
                        $this$invokeSuspend_u24lambda_u240_u241_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)element$iv));
                    }
lbl145:
                    // 2 sources

                    v5 = Result.exceptionOrNull-impl((Object)$this$invokeSuspend_u24lambda_u240_u241_u240);
                    if (v5 == null) continue;
                    $this$invokeSuspend_u24lambda_u240_u241_u240 = v5;
                    error = v5;
                    $this$iv = UserListsRepositoryImpl.access$getLog$p(var6_10);
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
                    "No se pudo desuscribir anime_" + animeId + ": " + var1_1.getMessage();
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                scheduleTopicChanges.1 var2_2;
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

    @Override
    public final Flow<List<KeepWatchingItem>> observeKeepWatching() {
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends KeepWatchingItem>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectKeepWatchingWithAnime(uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<List<? extends KeepWatchingItem>>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeKeepWatching$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeKeepWatching$lambda$0$$inlined$map$1 this$0;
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
                                                if (!($completion instanceof observeKeepWatching$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        private /* synthetic */ observeKeepWatching$lambda$0$$inlined$map$1$2 this$0;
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
                                                        var8_8 = (List)value;
                                                        $this$map$iv = var8_8;
                                                        var9_9 = $this$map$iv;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                            item$iv$iv /* !! */  = (SelectKeepWatchingWithAnime)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(new KeepWatchingItem(new WatchProgress(row.getEpisode_id(), row.getAnime_id(), row.getEpisode_number(), row.getPosition_ms(), row.getDuration_ms(), row.getCompleted(), row.getUpdated_at()), row.getAnime_name(), row.getAnime_poster(), row.getAnime_banner(), row.getNext_episode_number()));
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl45
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl45:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getProgressForEpisode(int episodeId, Continuation<? super WatchProgress> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super WatchProgress>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                $result = (WatchProgressEntity)UserListsRepositoryImpl.access$getQueries(this.this$0).selectProgressByEpisode(this.$episodeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOneOrNull();
                if ($result != null) {
                    void var1_1;
                    void e;
                    return new WatchProgress(e.getEpisode_id(), e.getAnime_id(), e.getEpisode_number(), e.getPosition_ms(), e.getDuration_ms(), e.getCompleted(), var1_1.getUpdated_at());
                }
                return null;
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
            private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<WatchProgress> observeProgressForAnime(int animeId) {
        void var1_1;
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super WatchProgress>, Integer, Continuation<? super Unit>, Object>(null, this, (int)var1_1){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            private /* synthetic */ int $animeId$inlined;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                this.$animeId$inlined = n;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        Flow $this$unsafeTransform$iv$iv = uid = FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectProgressByAnime(this.$animeId$inlined, uid));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)((Flow)new Flow<WatchProgress>($this$unsafeTransform$iv$iv){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeProgressForAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeProgressForAnime$lambda$0$$inlined$map$1 this$0;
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
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof observeProgressForAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                        FlowCollector L$4$5f790d9c;
                                                        private int I$0;
                                                        private /* synthetic */ observeProgressForAnime$lambda$0$$inlined$map$1$2 this$0;
                                                        Object L$5;
                                                        Object L$6;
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
                                                $result = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        var5_5 = $continuation;
                                                        var6_6 = value;
                                                        var8_8 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        $result = (Continuation)$continuation;
                                                        query = (Query)value;
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.L$4$5f790d9c = var8_8;
                                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)query);
                                                        $continuation.label = 1;
                                                        v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super WatchProgress>, Object>((Query<WatchProgressEntity>)query, null){
                                                            private int label;
                                                            private /* synthetic */ Query<WatchProgressEntity> $query;
                                                            {
                                                                void var2_2;
                                                                void var1_1;
                                                                this.$query = var1_1;
                                                                super(2, (Continuation)var2_2);
                                                            }

                                                            /*
                                                             * WARNING - void declaration
                                                             */
                                                            public final Object invokeSuspend(Object $result) {
                                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                ResultKt.throwOnFailure((Object)$result);
                                                                WatchProgressEntity watchProgressEntity = (WatchProgressEntity)this.$query.executeAsOneOrNull();
                                                                if (watchProgressEntity != null) {
                                                                    void var1_1;
                                                                    WatchProgressEntity e = watchProgressEntity;
                                                                    return new WatchProgress(e.getEpisode_id(), e.getAnime_id(), e.getEpisode_number(), e.getPosition_ms(), e.getDuration_ms(), e.getCompleted(), var1_1.getUpdated_at());
                                                                }
                                                                return null;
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
                                                            private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> p2) {
                                                                void var2_2;
                                                                void var1_1;
                                                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                                            }
                                                        }), (Continuation)$continuation);
                                                        if (v0 == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl41
                                                    }
                                                    case 1: {
                                                        (Query)$continuation.L$6;
                                                        (Continuation)$continuation.L$5;
                                                        var8_8 = $continuation.L$4$5f790d9c;
                                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                                        value = $continuation.L$2;
                                                        $completion = $continuation.L$1;
                                                        value = $continuation.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
                                                        v0 = var2_2;
lbl41:
                                                        // 2 sources

                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.L$4$5f790d9c = null;
                                                        $continuation.L$5 = null;
                                                        $continuation.L$6 = null;
                                                        $continuation.label = 2;
                                                        if (var8_8.emit(v0, (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl62
                                                    }
                                                    case 2: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl62:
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
                        }), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object updateProgress-gIAlu-s(WatchProgress progress, Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof updateProgress.1)) ** GOTO lbl-1000
        var8_4 = $completion /* !! */ ;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.updateProgress-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$updateProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                uid = $this$updateProgress_gIAlu_s_u24lambda_u240.getUserId();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)progress);
                $continuation.L$1 = $this$updateProgress_gIAlu_s_u24lambda_u240;
                $continuation.I$0 = uid;
                $continuation.label = 1;
                v0 = $this$updateProgress_gIAlu_s_u24lambda_u240.validateProgressIdentity(progress, (Continuation<? super WatchProgress>)$continuation);
                ** if (v0 != var9_8) goto lbl24
lbl23:
                // 1 sources

                return var9_8;
lbl24:
                // 1 sources

                ** GOTO lbl32
            }
            case 1: {
                uid = $continuation.I$0;
                $this$updateProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$continuation.L$1;
                progress = (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                observed = WatchProgress.copy$default$39deb297((WatchProgress)v0, 0, 0, 0, 0L, 0L, false, UserListsRepositoryImpl.provisionalProgressDate(), 63);
                network = (NetworkState)$this$updateProgress_gIAlu_s_u24lambda_u240.networkMonitor.getState().getValue();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)progress);
                $continuation.L$1 = $this$updateProgress_gIAlu_s_u24lambda_u240;
                $continuation.L$2 = observed;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)network);
                $continuation.I$0 = uid;
                $continuation.label = 2;
                if ($this$updateProgress_gIAlu_s_u24lambda_u240.progressDelivery.save(uid, observed, network.isDetermined() == false || network.isAvailable() != false, (Continuation<? super Unit>)$continuation) != var9_8) return Result.constructor-impl((Object)Unit.INSTANCE);
                return var9_8;
            }
            case 2: {
                uid = $continuation.I$0;
                network = (NetworkState)$continuation.L$3;
                observed = (WatchProgress)$continuation.L$2;
                $this$updateProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$continuation.L$1;
                progress = (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                return Result.constructor-impl((Object)Unit.INSTANCE);
                {
                    catch (InvalidTokenException e) {
                        $this$updateProgress_gIAlu_s_u24lambda_u240.sessionManager.forceLogout(LogoutReason.SESSION_EXPIRED);
                        throw e;
                    }
                    catch (Exception e) {
                        currentNetwork = (NetworkState)$this$updateProgress_gIAlu_s_u24lambda_u240.networkMonitor.getState().getValue();
                        if (e instanceof CancellationException) {
                            if (e instanceof TimeoutCancellationException == false) throw e;
                        }
                        if (currentNetwork.isDetermined() == false) throw e;
                        if (currentNetwork.isAvailable() != false) throw e;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)observed);
                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)network);
                        $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)e);
                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)currentNetwork);
                        $continuation.I$0 = var3_9;
                        $continuation.label = 3;
                        if ($this$updateProgress_gIAlu_s_u24lambda_u240.progressDelivery.save(uid, observed, false, (Continuation<? super Unit>)$continuation) != var9_8) return Result.constructor-impl((Object)Unit.INSTANCE);
                        return var9_8;
                    }
                }
            }
            case 3: {
                $continuation.I$0;
                (NetworkState)$continuation.L$5;
                (Exception)$continuation.L$4;
                (NetworkState)$continuation.L$3;
                (WatchProgress)$continuation.L$2;
                (UserListsRepositoryImpl)$continuation.L$1;
                (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)e);
                return Result.constructor-impl((Object)Unit.INSTANCE);
            }
        }
        catch (Throwable var1_2) {
            return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object updateProgressLocally-gIAlu-s(WatchProgress progress, Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof updateProgressLocally.1)) ** GOTO lbl-1000
        var5_4 = $completion /* !! */ ;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.updateProgressLocally-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$updateProgressLocally_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                uid = $this$updateProgressLocally_gIAlu_s_u24lambda_u240.getUserId();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)progress);
                $continuation.L$1 = $this$updateProgressLocally_gIAlu_s_u24lambda_u240;
                $continuation.I$0 = uid;
                $continuation.label = 1;
                v0 = $this$updateProgressLocally_gIAlu_s_u24lambda_u240.validateProgressIdentity(progress, (Continuation<? super WatchProgress>)$continuation);
                ** if (v0 != var6_6) goto lbl24
lbl23:
                // 1 sources

                return var6_6;
lbl24:
                // 1 sources

                ** GOTO lbl32
            }
            case 1: {
                uid = $continuation.I$0;
                $this$updateProgressLocally_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$continuation.L$1;
                progress = (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                observed = WatchProgress.copy$default$39deb297((WatchProgress)v0, 0, 0, 0, 0L, 0L, false, UserListsRepositoryImpl.provisionalProgressDate(), 63);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)observed);
                $continuation.I$0 = var3_7;
                $continuation.label = 2;
                if ($this$updateProgressLocally_gIAlu_s_u24lambda_u240.progressDelivery.save(uid, observed, false, (Continuation<? super Unit>)$continuation) == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl52
            }
            case 2: {
                $continuation.I$0;
                (WatchProgress)$continuation.L$2;
                (UserListsRepositoryImpl)$continuation.L$1;
                (WatchProgress)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var4_5);
lbl52:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Object validateProgressIdentity(WatchProgress progress, Continuation<? super WatchProgress> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super WatchProgress>, Object>(this, (WatchProgress)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            private /* synthetic */ WatchProgress $progress;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$progress = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Object episode = (EpisodeEntity)UserListsRepositoryImpl.access$getDatabase$p(this.this$0).getEpisodeQueries().selectById(this.$progress.getEpisodeId()).executeAsOneOrNull();
                if (!(episode != null && ((EpisodeEntity)episode).getAnime_id() == this.$progress.getAnimeId())) {
                    episode = "El episodio del progreso no pertenece al anime indicado";
                    throw new IllegalArgumentException(episode.toString());
                }
                return WatchProgress.copy$default$39deb297(this.$progress, 0, 0, var1_1.getNumber(), 0L, 0L, false, null, 123);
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
            private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
    }

    private static String provisionalProgressDate() {
        return TimeProviderKt.formatUtcMillis(Clock.System.INSTANCE.now().toEpochMilliseconds());
    }

    /*
     * WARNING - void declaration
     */
    private final void upsertProgressLocally(WatchProgress progress, String updatedAt, int uid) {
        void var2_2;
        void var3_3;
        void var1_1;
        Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, arg_0 -> UserListsRepositoryImpl.upsertProgressLocally$lambda$0(this, (WatchProgress)var1_1, (int)var3_3, (String)var2_2, arg_0), (int)1, null);
    }

    private static /* synthetic */ void upsertProgressLocally$default$101f88c2(UserListsRepositoryImpl userListsRepositoryImpl, WatchProgress watchProgress, String string2, int n, int n2) {
        if ((n2 & 4) != 0) {
            n = userListsRepositoryImpl.getUserId();
        }
        userListsRepositoryImpl.upsertProgressLocally(watchProgress, string2, n);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object deleteEpisodeProgress-gIAlu-s(int episodeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof deleteEpisodeProgress.1)) ** GOTO lbl-1000
        var5_4 = $completion /* !! */ ;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                int I$0;
                int I$1;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.deleteEpisodeProgress-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$completion /* !! */ ;
                uid = $this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240.getUserId();
                $continuation.L$0 = $this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240;
                $continuation.I$0 = episodeId;
                $continuation.I$1 = uid;
                $continuation.label = 1;
                if ($this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240.progressDelivery.discardEpisode(uid, episodeId, (Continuation<? super Unit>)$continuation) == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl30
            }
            case 1: {
                uid = $continuation.I$1;
                episodeId = $continuation.I$0;
                $this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl30:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var3_7;
                $continuation.label = 2;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240, episodeId, uid, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
                    private /* synthetic */ int $episodeId;
                    private /* synthetic */ int $uid;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$this_runCatching = var1_1;
                        this.$episodeId = var2_2;
                        this.$uid = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.$this_runCatching).deleteProgressByEpisode(this.$episodeId, this.$uid);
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
                }), (Continuation)$continuation) == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl46
            }
            case 2: {
                $continuation.I$1;
                $continuation.I$0;
                (UserListsRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl46:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object deleteAnimeProgress-gIAlu-s(int animeId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof deleteAnimeProgress.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.deleteAnimeProgress-gIAlu-s(0, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$deleteAnimeProgress_gIAlu_s_u24lambda_u240 = (UserListsRepositoryImpl)$result;
                uid = $this$deleteAnimeProgress_gIAlu_s_u24lambda_u240.getUserId();
                token = $this$deleteAnimeProgress_gIAlu_s_u24lambda_u240.sessionManager.getToken();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var3_6;
                $continuation.label = 1;
                if ($this$deleteAnimeProgress_gIAlu_s_u24lambda_u240.progressDelivery.deleteAnime(uid, animeId, (Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>(token, $this$deleteAnimeProgress_gIAlu_s_u24lambda_u240, animeId, null){
                    private int label;
                    private /* synthetic */ String $token;
                    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$token = var1_1;
                        this.$this_runCatching = var2_2;
                        this.$animeId = var3_3;
                        super(1, $completion);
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
                                if (this.$token == null) return Unit.INSTANCE;
                                this.label = 1;
                                if (UserListsRepositoryImpl.access$getApiService$p(this.$this_runCatching).deleteAnimeProgress(this.$token, this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    return Unit.INSTANCE;
                                }
                                catch (InvalidTokenException e) {
                                    void var1_2;
                                    UserListsRepositoryImpl.access$getSessionManager$p(this.$this_runCatching).forceLogout(LogoutReason.SESSION_EXPIRED);
                                    throw var1_2;
                                }
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        void var1_1;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(Continuation<? super Unit> p1) {
                        void var1_1;
                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>($this$deleteAnimeProgress_gIAlu_s_u24lambda_u240, animeId, uid, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
                    private /* synthetic */ int $animeId;
                    private /* synthetic */ int $uid;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$this_runCatching = var1_1;
                        this.$animeId = var2_2;
                        this.$uid = var3_3;
                        super(1, $completion);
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
                                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$this_runCatching, this.$animeId, this.$uid, null){
                                    private int label;
                                    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
                                    private /* synthetic */ int $animeId;
                                    private /* synthetic */ int $uid;
                                    {
                                        void var3_3;
                                        void var2_2;
                                        void var1_1;
                                        this.$this_runCatching = var1_1;
                                        this.$animeId = var2_2;
                                        this.$uid = var3_3;
                                        super(2, $completion);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void var1_1;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        UserListsRepositoryImpl.access$getQueries(this.$this_runCatching).deleteProgressByAnime(this.$animeId, this.$uid);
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
                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        void var1_1;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(Continuation<? super Unit> p1) {
                        void var1_1;
                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation<? super Unit>)$continuation) == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl37
            }
            case 1: {
                $continuation.I$1;
                $continuation.I$0;
                (String)$continuation.L$1;
                (UserListsRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var2_3);
lbl37:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<SearchedAnime>> observeSearchHistory(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectSearchedAnimes(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends SearchedAnime>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof observeSearchHistory$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ observeSearchHistory$$inlined$map$1 this$0;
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
                                if (!($completion instanceof observeSearchHistory$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ observeSearchHistory$$inlined$map$1$2 this$0;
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
                                        var8_8 = (List)value;
                                        $this$map$iv = var8_8;
                                        var9_9 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (SelectSearchedAnimes)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(new SearchedAnime(row.getAnime_id(), row.getVisited_at(), row.getName(), row.getPoster()));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl45
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl45:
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
        };
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object addToSearchHistory(int animeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof addToSearchHistory.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return this.this$0.addToSearchHistory(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        UserListsRepositoryImpl.access$getQueries(this.this$0).insertSearchedAnime(Boxing.boxInt((int)this.$animeId), TimeProviderKt.getUtcNow());
                        return UserListsRepositoryImpl.access$getQueries(this.this$0).trimSearchedAnimes();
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
                    private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object removeFromSearchHistory(int animeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeFromSearchHistory.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return this.this$0.removeFromSearchHistory(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, animeId, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return UserListsRepositoryImpl.access$getQueries(this.this$0).deleteSearchedAnime(this.$animeId);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object clearSearchHistory(Continuation<? super Unit> $completion) {
        if (!($completion instanceof clearSearchHistory.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return this.this$0.clearSearchHistory((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return UserListsRepositoryImpl.access$getQueries(this.this$0).clearSearchedAnimes();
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
                    private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl18:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Integer>> observeViewedEpisodes(int animeId) {
        void var1_1;
        Flow<Integer> flow = this.userIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object>(null, this, (int)var1_1){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ UserListsRepositoryImpl this$0;
            private /* synthetic */ int $animeId$inlined;
            {
                void var1_1;
                this.this$0 = userListsRepositoryImpl;
                this.$animeId$inlined = n;
                super(3, (Continuation)var1_1);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = this.L$1;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int uid = ((Number)it).intValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)object);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$result, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(UserListsRepositoryImpl.access$getQueries(this.this$0).selectViewedEpisodeIds(this.$animeId$inlined, uid)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object2) return Unit.INSTANCE;
                        return object2;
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
             * Ignored method signature, as it can't be verified against descriptor
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1 = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object isEpisodeViewed(int episodeId, Continuation<? super Boolean> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ UserListsRepositoryImpl this$0;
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
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return UserListsRepositoryImpl.access$getQueries(this.this$0).isEpisodeViewed(this.$episodeId, UserListsRepositoryImpl.access$getUserId(this.this$0)).executeAsOne();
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
        }), (Continuation)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object markEpisodeViewed(int episodeId, int animeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof markEpisodeViewed.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return this.this$0.markEpisodeViewed(0, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var2_2;
                $continuation.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, episodeId, animeId, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
                    private /* synthetic */ int $episodeId;
                    private /* synthetic */ int $animeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$episodeId = var2_2;
                        this.$animeId = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return UserListsRepositoryImpl.access$getQueries(this.this$0).markEpisodeViewed(this.$episodeId, UserListsRepositoryImpl.access$getUserId(this.this$0), this.$animeId, TimeProviderKt.getUtcNow());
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
                    private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.I$1;
                $continuation.I$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object unmarkEpisodeViewed(int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof unmarkEpisodeViewed.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    return this.this$0.unmarkEpisodeViewed(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, episodeId, null){
                    private int label;
                    private /* synthetic */ UserListsRepositoryImpl this$0;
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
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return UserListsRepositoryImpl.access$getQueries(this.this$0).unmarkEpisodeViewed(this.$episodeId, UserListsRepositoryImpl.access$getUserId(this.this$0));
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
                    private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getMigrationRescueJson-IoAF18A(Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof getMigrationRescueJson.1)) ** GOTO lbl-1000
        var2_3 = $completion;
        if ((var2_3.label & -2147483648) != 0) {
            var2_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.getMigrationRescueJson-IoAF18A((Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$getMigrationRescueJson_IoAF18A_u24lambda_u240 = (UserListsRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(null){
                    private int label;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        String string2 = PlatformMigrationRescue.INSTANCE.getRescueData();
                        if (string2 == null) {
                            throw new IllegalStateException("No rescue data available");
                        }
                        return string2;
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
                    private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                ** if (v0 != var3_4) goto lbl21
lbl20:
                // 1 sources

                return var3_4;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                (UserListsRepositoryImpl)var2_3.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var1_1);
                    v0 = var1_1;
lbl28:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)((String)v0));
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getSyncDiagnosticLog-IoAF18A(Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof getSyncDiagnosticLog.1)) ** GOTO lbl-1000
        var2_3 = $completion;
        if ((var2_3.label & -2147483648) != 0) {
            var2_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.getSyncDiagnosticLog-IoAF18A((Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$getSyncDiagnosticLog_IoAF18A_u24lambda_u240 = (UserListsRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(null){
                    private int label;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        String string2 = PlatformMigrationRescue.INSTANCE.getSyncDiagnosticLog();
                        if (string2 == null) {
                            throw new IllegalStateException("No sync diagnostic log available");
                        }
                        return string2;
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
                    private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                ** if (v0 != var3_4) goto lbl21
lbl20:
                // 1 sources

                return var3_4;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                (UserListsRepositoryImpl)var2_3.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var1_1);
                    v0 = var1_1;
lbl28:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)((String)v0));
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object clearMigrationRescue-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof clearMigrationRescue.1)) ** GOTO lbl-1000
        var2_3 = $completion;
        if ((var2_3.label & -2147483648) != 0) {
            var2_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ UserListsRepositoryImpl this$0;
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
                    Object object = this.this$0.clearMigrationRescue-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$clearMigrationRescue_IoAF18A_u24lambda_u240 = (UserListsRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                    private int label;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        PlatformMigrationRescue.INSTANCE.clear();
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
                }), (Continuation)$continuation) == var3_4) {
                    return var3_4;
                }
                ** GOTO lbl26
            }
            case 1: {
                (UserListsRepositoryImpl)var2_3.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var1_1);
lbl26:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static String toValidDate(String $this$toValidDate) {
        CharSequence charSequence = $this$toValidDate;
        return StringsKt.isBlank((CharSequence)charSequence) ? TimeProviderKt.getUtcNow() : charSequence;
    }

    private static String confirmedDate(String $this$confirmedDate) {
        String string2;
        String string3 = string2 = $this$confirmedDate;
        if (!(!StringsKt.isBlank((CharSequence)string2))) {
            string2 = "Falta fecha UTC confirmada por el servidor";
            throw new IllegalArgumentException(string2.toString());
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit applyFullLists$lambda$2(UserListsRepositoryImpl this$0, int $uid, UserDataDto $data, Set $pendingAnimes, Set $pendingEpisodes, TransactionWithoutReturn $this$transaction) {
        void var2_2;
        void var3_3;
        ListItemDto item;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        this$0.getQueries().deleteAllFavoritesForUser($uid);
        this$0.getQueries().deleteAllWatchingForUser($uid);
        this$0.getQueries().deleteAllViewsForUser($uid);
        this$0.getQueries().deleteAllWatchLaterForUser($uid);
        Iterator iterator = $data.getFavorites();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object e = iterator.next();
            item = (ListItemDto)e;
            this$0.getQueries().insertFavorite(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
        }
        iterator = $data.getWatching();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            item = iterator.next();
            item = item;
            this$0.getQueries().insertWatching(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
        }
        iterator = $data.getViews();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            item = iterator.next();
            item = item;
            this$0.getQueries().insertView(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
        }
        iterator = $data.getWatchLater();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            item = iterator.next();
            item = item;
            this$0.getQueries().insertWatchLater(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
        }
        WatchProgressSyncKt.mergeRemoteWatchProgress(this$0.getQueries(), $uid, $data.getProgress(), $data.getProgressDeletions(), (Set<Integer>)var3_3, true, $pendingEpisodes);
        iterator = var2_2.getProgressDeleted();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object item2 = iterator.next();
            int episodeId = ((Number)item2).intValue();
            if ($pendingEpisodes.contains(episodeId)) continue;
            this$0.getQueries().deleteProgressByEpisode(episodeId, $uid);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit applyDelta$lambda$2(SyncListsDeltaDto $delta, UserListsRepositoryImpl this$0, int $uid, Set $pendingAnimes, Set $pendingEpisodes, TransactionWithoutReturn $this$transaction) {
        Object object;
        void var3_3;
        Object object2;
        ListDeltaDto d;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        ListDeltaDto listDeltaDto = $delta.getFavorites();
        if (listDeltaDto != null) {
            d = listDeltaDto;
            object2 = listDeltaDto.getAdded();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object e = object2.next();
                ListItemDto item = (ListItemDto)e;
                this$0.getQueries().insertFavorite(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
            }
            object2 = d.getRemoved();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object item = object2.next();
                int id = ((Number)item).intValue();
                this$0.getQueries().deleteFavorite(id, $uid);
            }
        }
        ListDeltaDto listDeltaDto2 = $delta.getWatching();
        if (listDeltaDto2 != null) {
            d = listDeltaDto2;
            object2 = listDeltaDto2.getAdded();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object id = object2.next();
                ListItemDto item = (ListItemDto)id;
                this$0.getQueries().insertWatching(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
            }
            object2 = d.getRemoved();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object item = object2.next();
                int id = ((Number)item).intValue();
                this$0.getQueries().deleteWatching(id, $uid);
            }
        }
        ListDeltaDto listDeltaDto3 = $delta.getViews();
        if (listDeltaDto3 != null) {
            d = listDeltaDto3;
            object2 = listDeltaDto3.getAdded();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object id = object2.next();
                ListItemDto item = (ListItemDto)id;
                this$0.getQueries().insertView(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
            }
            object2 = d.getRemoved();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object item = object2.next();
                int id = ((Number)item).intValue();
                this$0.getQueries().deleteView(id, $uid);
            }
        }
        ListDeltaDto listDeltaDto4 = $delta.getWatchLater();
        if (listDeltaDto4 != null) {
            d = listDeltaDto4;
            object2 = listDeltaDto4.getAdded();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object id = object2.next();
                ListItemDto item = (ListItemDto)id;
                this$0.getQueries().insertWatchLater(item.getId(), $uid, UserListsRepositoryImpl.confirmedDate(item.getUa()));
            }
            object2 = d.getRemoved();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object item = object2.next();
                int id = ((Number)item).intValue();
                this$0.getQueries().deleteWatchLater(id, $uid);
            }
        }
        int n = 32;
        Set set = $pendingEpisodes;
        n = 0;
        void var8_27 = var3_3;
        List<ProgressDeletionDto> list = $delta.getProgressDeletions();
        object2 = $delta.getProgressUpdated();
        int n2 = $uid;
        UserDataQueries userDataQueries = this$0.getQueries();
        WatchProgressSyncKt.mergeRemoteWatchProgress(userDataQueries, n2, (List<WatchProgressDto>)object2, list, (Set<Integer>)var8_27, false, set);
        object = ((SyncListsDeltaDto)object).getProgressDeleted();
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            object = iterator.next();
            int eid = ((Number)object).intValue();
            if ($pendingEpisodes.contains(eid)) continue;
            this$0.getQueries().deleteProgressByEpisode(eid, $uid);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsertProgressLocally$lambda$0(UserListsRepositoryImpl this$0, WatchProgress $progress, int $uid, String $updatedAt, TransactionWithoutReturn $this$transaction) {
        void var3_3;
        void var1_1;
        void var2_2;
        UserListsRepositoryImpl userListsRepositoryImpl;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        userListsRepositoryImpl.getQueries().upsertProgress($progress.getEpisodeId(), (int)var2_2, $progress.getAnimeId(), $progress.getEpisodeNumber(), $progress.getPositionMs(), $progress.getDurationMs(), var1_1.getCompleted(), (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit backupJson$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        jsonBuilder.setPrettyPrint(true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$pendingProgress(UserListsRepositoryImpl $this, int uid, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.pendingProgress((int)var1_1, (Continuation<? super List<WatchProgress>>)var2_2);
    }

    public static final /* synthetic */ UserDataQueries access$getQueries(UserListsRepositoryImpl $this) {
        return $this.getQueries();
    }

    public static final /* synthetic */ KawaiiDatabase access$getDatabase$p(UserListsRepositoryImpl $this) {
        return $this.database;
    }

    public static final /* synthetic */ int access$getUserId(UserListsRepositoryImpl $this) {
        return $this.getUserId();
    }

    public static final /* synthetic */ KawaiiApiService access$getApiService$p(UserListsRepositoryImpl $this) {
        return $this.apiService;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$scheduleTopicChanges(UserListsRepositoryImpl $this, int uid, List added, List removed) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.scheduleTopicChanges((int)var1_1, (List<Integer>)var2_2, (List<Integer>)var3_3);
    }

    public static final /* synthetic */ Object access$serverFirstAdd-yxL6bBk(UserListsRepositoryImpl $this, int animeId, Function2 apiCall, Function3 localInsert, String listName, Continuation $completion) {
        return $this.serverFirstAdd-yxL6bBk(0, null, null, null, (Continuation<? super Result<Unit>>)$completion);
    }

    public static final /* synthetic */ Object access$serverFirstRemove-yxL6bBk(UserListsRepositoryImpl $this, int animeId, Function2 apiCall, Function2 localDelete, String listName, Continuation $completion) {
        return $this.serverFirstRemove-yxL6bBk(0, null, null, null, (Continuation<? super Result<Unit>>)$completion);
    }

    public static final /* synthetic */ AppMigrationQueries access$getMigrationQueries(UserListsRepositoryImpl $this) {
        UserListsRepositoryImpl userListsRepositoryImpl = $this;
        return userListsRepositoryImpl.database.getAppMigrationQueries();
    }

    public static final /* synthetic */ AppSettingsRepository access$getAppSettings$p(UserListsRepositoryImpl $this) {
        return $this.appSettings;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$syncAllListsLocked-IoAF18A(UserListsRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.syncAllListsLocked-IoAF18A((Continuation<? super Result<Unit>>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$refreshAllListsLocked-IoAF18A(UserListsRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.refreshAllListsLocked-IoAF18A((Continuation<? super Result<Unit>>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$applyFullLists(UserListsRepositoryImpl $this, UserDataDto data, int uid, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.applyFullLists((UserDataDto)var1_1, (int)var2_2, (Continuation<? super Unit>)var3_3);
    }

    public static final /* synthetic */ Logger access$getLog$p(UserListsRepositoryImpl $this) {
        return $this.log;
    }

    public static final /* synthetic */ String access$toValidDate(UserListsRepositoryImpl $this, String $receiver) {
        return UserListsRepositoryImpl.toValidDate($receiver);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$applyDelta(UserListsRepositoryImpl $this, SyncListsDeltaDto delta, int uid, Continuation $completion) {
        void var3_3;
        return $this.applyDelta(null, 0, (Continuation<? super Unit>)var3_3);
    }

    public static final /* synthetic */ Mutex access$getTopicSyncMutex$p(UserListsRepositoryImpl $this) {
        return $this.topicSyncMutex;
    }

    public static final /* synthetic */ FirebaseService access$getFirebaseService$p(UserListsRepositoryImpl $this) {
        return $this.firebaseService;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$validateProgressIdentity(UserListsRepositoryImpl $this, WatchProgress progress, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.validateProgressIdentity((WatchProgress)var1_1, (Continuation<? super WatchProgress>)var2_2);
    }

    public static final /* synthetic */ Json access$getBackupJson$cp() {
        return backupJson;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$upsertProgressLocally(UserListsRepositoryImpl $this, WatchProgress progress, String updatedAt, int uid) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.upsertProgressLocally((WatchProgress)var1_1, (String)var2_2, (int)var3_3);
    }

    static {
        new Companion(0);
        backupJson = JsonKt.Json$default(null, UserListsRepositoryImpl::backupJson$lambda$0, (int)1, null);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$Companion;", "", "<init>", "()V", "backupJson", "Lkotlinx/serialization/json/Json;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

