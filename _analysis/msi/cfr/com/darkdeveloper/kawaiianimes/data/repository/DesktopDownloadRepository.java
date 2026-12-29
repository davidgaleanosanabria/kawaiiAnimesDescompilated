/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.TransactionWithReturn
 *  app.cash.sqldelight.coroutines.FlowQuery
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
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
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
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlin.uuid.Uuid
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.CoroutineStart
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.JobKt
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  kotlinx.coroutines.sync.Semaphore
 *  kotlinx.coroutines.sync.SemaphoreKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.TransactionWithReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.data.download.DownloadServerPolicyKt;
import com.darkdeveloper.kawaiianimes.data.download.HlsDownloader;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.TechnicalErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getActiveDownloads$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getAllDownloads$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getCompletedDownloads$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getDownloadsByAnime$lambda$0$;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$special$;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEvent;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00ce\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 l2\u00020\u0001:\u0002lmBA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u001c\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u00172\u0006\u00105\u001a\u00020\u0018H\u0016J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u0014\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u000e\u00108\u001a\u000209H\u0096@\u00a2\u0006\u0002\u0010:J&\u0010;\u001a\u0002092\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010>J(\u0010?\u001a\u0004\u0018\u00010#2\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020AH\u0096@\u00a2\u0006\u0002\u0010:J\u000e\u0010B\u001a\u00020AH\u0096@\u00a2\u0006\u0002\u0010:J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010E\u001a\u00020FH\u0096@\u00a2\u0006\u0004\bG\u0010HJH\u0010I\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u00105\u001a\u00020\u00182\u0006\u0010J\u001a\u00020#2\b\u0010K\u001a\u0004\u0018\u00010#2\u0006\u0010<\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0004\bM\u0010NJ\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020P0D2\u0006\u0010Q\u001a\u00020#H\u0096@\u00a2\u0006\u0004\bR\u0010SJ\u001e\u0010T\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010Q\u001a\u00020#H\u0096@\u00a2\u0006\u0004\bU\u0010SJ\u001e\u0010V\u001a\b\u0012\u0004\u0012\u00020P0D2\u0006\u0010Q\u001a\u00020#H\u0096@\u00a2\u0006\u0004\bW\u0010SJ\u001e\u0010X\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010Q\u001a\u00020#H\u0096@\u00a2\u0006\u0004\bY\u0010SJ\b\u0010[\u001a\u00020PH\u0016J\b\u0010\\\u001a\u00020PH\u0016J\b\u0010]\u001a\u00020PH\u0002J\u0016\u0010^\u001a\u00020P2\u0006\u0010_\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010`J\u000e\u0010a\u001a\u00020PH\u0082@\u00a2\u0006\u0002\u0010:J\u0016\u0010b\u001a\u00020P2\u0006\u0010Q\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010SJ6\u0010c\u001a\b\u0012\u0004\u0012\u00020d0D2\u0006\u0010Q\u001a\u00020#2\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0004\be\u0010fJ\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020#0,2\u0006\u0010Q\u001a\u00020#H\u0002J\u000f\u0010h\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020\u0018H\u0002J\u0016\u0010k\u001a\u00020P2\u0006\u0010_\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010`R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020$0,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00180\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010.\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0,0\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010/\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#000\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000209X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bo\u0012\b\bp\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "hlsDownloader", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;", "playerRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "streamExtractor", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lkotlinx/coroutines/CoroutineScope;)V", "log", "Lco/touchlab/kermit/Logger;", "queries", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "ownerUserIdFlow", "Lkotlinx/coroutines/flow/Flow;", "", "vipOwnerUserIdFlow", "_downloadEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getDownloadEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "activeJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "downloadSemaphore", "Lkotlinx/coroutines/sync/Semaphore;", "queueClaimMutex", "Lkotlinx/coroutines/sync/Mutex;", "queueProcessorLock", "", "queueWorkerJobs", "", "retryCount", "failedServersByDownload", "downloadHeaders", "", "getAllDownloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getDownloadsByAnime", "animeId", "getActiveDownloads", "getCompletedDownloads", "canDownloadMore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEpisodeDownloaded", "episodeNumber", "language", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedDownloadPath", "getAvailableDiskSpaceBytes", "", "getTotalDownloadedBytes", "startDownload", "Lkotlin/Result;", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "startDownload-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDownload", "animeName", "animePoster", "episodeId", "queueDownload-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseDownload", "", "downloadId", "pauseDownload-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDownload", "resumeDownload-gIAlu-s", "deleteDownload", "deleteDownload-gIAlu-s", "refreshStreamUrl", "refreshStreamUrl-gIAlu-s", "isTracking", "startTracking", "stopTracking", "triggerQueueProcessing", "migrateLegacyCompletedDownloads", "ownerUserId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processQueue", "processQueuedDownload", "refreshStreamUrlInternal", "Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$RefreshedStream;", "refreshStreamUrlInternal-yxL6bBk", "(Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failedServersFor", "currentOwnerUserIdOrNull", "()Ljava/lang/Integer;", "requireCurrentOwnerUserId", "claimLegacyDownloadsForVerifiedPremium", "Companion", "RefreshedStream", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 10 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 11 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,732:1\n49#2:733\n51#2:737\n49#2:738\n51#2:742\n45#3:734\n49#3:736\n45#3:739\n49#3:741\n105#4:735\n105#4:740\n189#5:743\n189#5:744\n189#5:745\n189#5:746\n71#6,2:747\n73#6:758\n71#6,2:759\n73#6:770\n102#6,2:772\n104#6:783\n164#6,2:784\n166#6:795\n133#6,2:798\n135#6:809\n102#6,2:829\n104#6:840\n102#6,2:841\n104#6:852\n133#6,2:853\n135#6:864\n71#6,2:865\n73#6:876\n71#6,2:884\n73#6:895\n102#6,2:896\n104#6:907\n31#7,9:749\n31#7,9:761\n31#7,9:774\n31#7,9:786\n31#7,9:800\n31#7,9:831\n31#7,9:843\n31#7,9:855\n31#7,9:867\n31#7,9:886\n31#7,9:898\n2199#8:771\n2200#8:796\n1945#8,2:877\n2091#8,3:879\n1947#8:882\n1307#9:797\n1307#9:825\n1307#9:827\n1307#9:828\n1307#9:883\n81#10,3:810\n85#10,2:823\n117#11,10:813\n1#12:826\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n*L\n87#1:733\n87#1:737\n90#1:738\n90#1:742\n87#1:734\n87#1:736\n90#1:739\n90#1:741\n87#1:735\n90#1:740\n147#1:743\n155#1:744\n163#1:745\n171#1:746\n450#1:747,2\n450#1:758\n476#1:759,2\n476#1:770\n529#1:772,2\n529#1:783\n534#1:784,2\n534#1:795\n544#1:798,2\n544#1:809\n600#1:829,2\n600#1:840\n636#1:841,2\n636#1:852\n651#1:853,2\n651#1:864\n660#1:865,2\n660#1:876\n705#1:884,2\n705#1:895\n729#1:896,2\n729#1:907\n450#1:749,9\n476#1:761,9\n529#1:774,9\n534#1:786,9\n544#1:800,9\n600#1:831,9\n636#1:843,9\n651#1:855,9\n660#1:867,9\n705#1:886,9\n729#1:898,9\n513#1:771\n513#1:796\n689#1:877,2\n690#1:879,3\n689#1:882\n541#1:797\n559#1:825\n570#1:827\n586#1:828\n697#1:883\n547#1:810,3\n547#1:823,2\n548#1:813,10\n*E\n"})
public final class DesktopDownloadRepository
implements DownloadRepository {
    private static Companion Companion;
    private final KawaiiDatabase database;
    private final HlsDownloader hlsDownloader;
    private final PlayerRepository playerRepository;
    private final StreamExtractor streamExtractor;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    private final SessionManager sessionManager;
    private final CoroutineScope scope;
    private final Logger log;
    private final DownloadedEpisodeQueries queries;
    private final Flow<Integer> ownerUserIdFlow;
    private final Flow<Integer> vipOwnerUserIdFlow;
    private final MutableSharedFlow<DownloadEvent> _downloadEvents;
    private final SharedFlow<DownloadEvent> downloadEvents;
    private final ConcurrentHashMap<String, Job> activeJobs;
    private final Semaphore downloadSemaphore;
    private final Mutex queueClaimMutex;
    private final Object queueProcessorLock;
    private final Set<Job> queueWorkerJobs;
    private final ConcurrentHashMap<String, Integer> retryCount;
    private final ConcurrentHashMap<String, Set<String>> failedServersByDownload;
    private final ConcurrentHashMap<String, Map<String, String>> downloadHeaders;
    private boolean isTracking;
    @JvmField
    private static int $stable;
    private static final int MAX_RETRY_ATTEMPTS = 3;
    private static final long[] RETRY_DELAYS_MS;
    private static final long MIN_FREE_SPACE_MB = 100L;

    /*
     * WARNING - void declaration
     */
    private DesktopDownloadRepository(KawaiiDatabase database, HlsDownloader hlsDownloader, PlayerRepository playerRepository, StreamExtractor streamExtractor, PremiumEntitlementAuthorizer premiumEntitlement, SessionManager sessionManager, CoroutineScope scope) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        Intrinsics.checkNotNullParameter((Object)hlsDownloader, (String)"hlsDownloader");
        Intrinsics.checkNotNullParameter((Object)playerRepository, (String)"playerRepository");
        Intrinsics.checkNotNullParameter((Object)streamExtractor, (String)"streamExtractor");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        this.database = database;
        this.hlsDownloader = var2_2;
        this.playerRepository = var3_3;
        this.streamExtractor = streamExtractor;
        this.premiumEntitlement = premiumEntitlement;
        this.sessionManager = sessionManager;
        this.scope = scope;
        this.log = Logger.Companion.withTag("DesktopDownloadRepo");
        this.queries = this.database.getDownloadedEpisodeQueries();
        Flow $this$unsafeTransform$iv$iv = (Flow)this.sessionManager.getSessionState();
        this.ownerUserIdFlow = FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Integer>($this$unsafeTransform$iv$iv){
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
                                        state = (SessionState)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        v0 = state instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)state : null;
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
        $this$unsafeTransform$iv$iv = (Flow)this.sessionManager.getSessionState();
        this.vipOwnerUserIdFlow = FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Integer>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof special$$inlined$map$2$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$map$2 this$0;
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
                                if (!($completion instanceof special$$inlined$map$2$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ special$$inlined$map$2$2 this$0;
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
                                        state = (SessionState)value;
                                        v0 = state instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)state : null;
                                        if (v0 == null || (v0 = v0.getUser()) == null) ** GOTO lbl-1000
                                        var8_8 = v0;
                                        var9_9 = v0;
                                        if ((v0 = v0.isPremium() > 0 != false ? var8_8 : null) != null) {
                                            v1 = v0.getId();
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            v1 = 0;
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)Boxing.boxInt((int)v1), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl44
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl44:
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
        this._downloadEvents = SharedFlowKt.MutableSharedFlow$default((int)0, (int)0, null, (int)7, null);
        this.downloadEvents = FlowKt.asSharedFlow(this._downloadEvents);
        this.activeJobs = new ConcurrentHashMap();
        this.downloadSemaphore = SemaphoreKt.Semaphore$default((int)2, (int)0, (int)2, null);
        this.queueClaimMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.queueProcessorLock = new Object();
        this.queueWorkerJobs = new LinkedHashSet();
        this.retryCount = new ConcurrentHashMap();
        this.failedServersByDownload = new ConcurrentHashMap();
        this.downloadHeaders = new ConcurrentHashMap();
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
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
                        if (FlowKt.combine((Flow)this.this$0.ownerUserIdFlow, (Flow)((Flow)this.this$0.premiumEntitlement.isPremium()), (Function3)((Function3)new Function3<Integer, Boolean, Continuation<? super Pair<? extends Integer, ? extends Boolean>>, Object>(null){
                            private int label;
                            private /* synthetic */ int I$0;
                            private /* synthetic */ boolean Z$0;
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                int n = this.I$0;
                                boolean bl = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return TuplesKt.to((Object)Boxing.boxInt((int)n), (Object)Boxing.boxBoolean((boolean)bl));
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(int p1, boolean p2, Continuation<? super Pair<Integer, Boolean>> p3) {
                                void var1_1;
                                int n;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.I$0 = n;
                                var2_2.Z$0 = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        })).collect(new FlowCollector(this.this$0){
                            private /* synthetic */ DesktopDownloadRepository this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(Pair<Integer, Boolean> var1_1, Continuation<? super Unit> $completion) {
                                if (!($completion instanceof emit.1)) ** GOTO lbl-1000
                                var7_5 = $completion;
                                if ((var7_5.label & -2147483648) != 0) {
                                    var7_5.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        int I$0;
                                        boolean Z$0;
                                        /* synthetic */ Object result;
                                        private /* synthetic */ 2<T> this$0;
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
                                            return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        ownerUserId = ((Number)var1_1.component1()).intValue();
                                        authorized = (Boolean)var1_1.component2();
                                        v0 = DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).keySet();
                                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"<get-keys>(...)");
                                        var3_7 = CollectionsKt.toList((Iterable)v0);
                                        var4_8 = this.this$0;
                                        var3_7 = var3_7.iterator();
                                        while (var3_7.hasNext()) {
                                            var5_9 = var3_7.next();
                                            downloadId = (String)var5_9;
                                            v1 = DesktopDownloadRepository.access$getQueries$p(var4_8);
                                            Intrinsics.checkNotNull((Object)downloadId);
                                            entity = (DownloadedEpisodeEntity)v1.selectByIdInternal(downloadId).executeAsOneOrNull();
                                            if (entity == null || entity.getOwner_user_id() == ownerUserId) continue;
                                            DesktopDownloadRepository.access$getQueries$p(var4_8).updateStatus(DownloadStatus.PAUSED.getValue(), downloadId);
                                            v2 = (Job)DesktopDownloadRepository.access$getActiveJobs$p(var4_8).remove(downloadId);
                                            if (v2 == null) continue;
                                            Job.cancel$default((Job)v2, null, (int)1, null);
                                        }
                                        if (ownerUserId <= 0 || !authorized || !DesktopDownloadRepository.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) ** GOTO lbl46
                                        $continuation.I$0 = var2_4;
                                        $continuation.Z$0 = var1_2;
                                        $continuation.label = 1;
                                        if (DesktopDownloadRepository.access$claimLegacyDownloadsForVerifiedPremium(this.this$0, ownerUserId, (Continuation)$continuation) == var8_6) {
                                            return var8_6;
                                        }
                                        ** GOTO lbl45
                                    }
                                    case 1: {
                                        $continuation.Z$0;
                                        $continuation.I$0;
                                        ResultKt.throwOnFailure((Object)var2_3);
lbl45:
                                        // 2 sources

                                        DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
lbl46:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

    public /* synthetic */ DesktopDownloadRepository(KawaiiDatabase kawaiiDatabase, HlsDownloader hlsDownloader, PlayerRepository playerRepository, StreamExtractor streamExtractor, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, SessionManager sessionManager, CoroutineScope coroutineScope, int n) {
        coroutineScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()));
        this(kawaiiDatabase, hlsDownloader, playerRepository, streamExtractor, premiumEntitlementAuthorizer, sessionManager, coroutineScope);
    }

    @Override
    public final SharedFlow<DownloadEvent> getDownloadEvents() {
        return this.downloadEvents;
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getAllDownloads() {
        Flow<Integer> flow = this.vipOwnerUserIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends DownloadedEpisode>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ DesktopDownloadRepository this$0;
            {
                void var1_1;
                this.this$0 = desktopDownloadRepository;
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
                        int ownerUserId = ((Number)it).intValue();
                        if (ownerUserId <= 0) {
                            flow = FlowKt.flowOf((Object)CollectionsKt.emptyList());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = ownerUserId = FlowQuery.mapToList((Flow)FlowQuery.toFlow(DesktopDownloadRepository.access$getQueries$p(this.this$0).selectAll(ownerUserId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = (Flow)new Flow<List<? extends DownloadedEpisode>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof getAllDownloads$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ getAllDownloads$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof getAllDownloads$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ getAllDownloads$lambda$0$$inlined$map$1$2 this$0;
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
                                                                item$iv$iv /* !! */  = (DownloadedEpisodeEntity)item$iv$iv /* !! */ ;
                                                                var11_11 = destination$iv$iv;
                                                                var11_11.add(EntityMappersKt.toDomain((DownloadedEpisodeEntity)it));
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
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<DownloadedEpisode>> getDownloadsByAnime(int animeId) {
        void var1_1;
        Flow<Integer> flow = this.vipOwnerUserIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends DownloadedEpisode>>, Integer, Continuation<? super Unit>, Object>(null, this, (int)var1_1){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ DesktopDownloadRepository this$0;
            private /* synthetic */ int $animeId$inlined;
            {
                void var1_1;
                this.this$0 = desktopDownloadRepository;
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
                        Flow flow;
                        void it;
                        void $this$transformLatest;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$transformLatest;
                        Continuation cfr_ignored_0 = (Continuation)this;
                        int ownerUserId = ((Number)it).intValue();
                        if (ownerUserId <= 0) {
                            flow = FlowKt.flowOf((Object)CollectionsKt.emptyList());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = ownerUserId = FlowQuery.mapToList((Flow)FlowQuery.toFlow(DesktopDownloadRepository.access$getQueries$p(this.this$0).selectByAnime(this.$animeId$inlined, ownerUserId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = (Flow)new Flow<List<? extends DownloadedEpisode>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof getDownloadsByAnime$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ getDownloadsByAnime$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof getDownloadsByAnime$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ getDownloadsByAnime$lambda$0$$inlined$map$1$2 this$0;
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
                                                                item$iv$iv /* !! */  = (DownloadedEpisodeEntity)item$iv$iv /* !! */ ;
                                                                var11_11 = destination$iv$iv;
                                                                var11_11.add(EntityMappersKt.toDomain((DownloadedEpisodeEntity)it));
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
        }));
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getActiveDownloads() {
        Flow<Integer> flow = this.ownerUserIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends DownloadedEpisode>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ DesktopDownloadRepository this$0;
            {
                void var1_1;
                this.this$0 = desktopDownloadRepository;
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
                        int ownerUserId = ((Number)it).intValue();
                        if (ownerUserId <= 0) {
                            flow = FlowKt.flowOf((Object)CollectionsKt.emptyList());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = ownerUserId = FlowQuery.mapToList((Flow)FlowQuery.toFlow(DesktopDownloadRepository.access$getQueries$p(this.this$0).selectActive(ownerUserId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = (Flow)new Flow<List<? extends DownloadedEpisode>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof getActiveDownloads$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ getActiveDownloads$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof getActiveDownloads$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ getActiveDownloads$lambda$0$$inlined$map$1$2 this$0;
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
                                                                item$iv$iv /* !! */  = (DownloadedEpisodeEntity)item$iv$iv /* !! */ ;
                                                                var11_11 = destination$iv$iv;
                                                                var11_11.add(EntityMappersKt.toDomain((DownloadedEpisodeEntity)it));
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
        }));
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getCompletedDownloads() {
        Flow<Integer> flow = this.vipOwnerUserIdFlow;
        return FlowKt.transformLatest(flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends DownloadedEpisode>>, Integer, Continuation<? super Unit>, Object>(null, this){
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ DesktopDownloadRepository this$0;
            {
                void var1_1;
                this.this$0 = desktopDownloadRepository;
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
                        int ownerUserId = ((Number)it).intValue();
                        if (ownerUserId <= 0) {
                            flow = FlowKt.flowOf((Object)CollectionsKt.emptyList());
                        } else {
                            Flow $this$unsafeTransform$iv$iv = ownerUserId = FlowQuery.mapToList((Flow)FlowQuery.toFlow(DesktopDownloadRepository.access$getQueries$p(this.this$0).selectCompleted(ownerUserId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
                            flow = (Flow)new Flow<List<? extends DownloadedEpisode>>($this$unsafeTransform$iv$iv){
                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                {
                                    this.$this_unsafeTransform$inlined = flow;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                    if (!($completion instanceof getCompletedDownloads$lambda$0$$inlined$map$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            private /* synthetic */ getCompletedDownloads$lambda$0$$inlined$map$1 this$0;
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
                                                    if (!($completion instanceof getCompletedDownloads$lambda$0$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                            private /* synthetic */ getCompletedDownloads$lambda$0$$inlined$map$1$2 this$0;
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
                                                                item$iv$iv /* !! */  = (DownloadedEpisodeEntity)item$iv$iv /* !! */ ;
                                                                var11_11 = destination$iv$iv;
                                                                var11_11.add(EntityMappersKt.toDomain((DownloadedEpisodeEntity)it));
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
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object canDownloadMore(Continuation<? super Boolean> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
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
                void var1_2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Integer n = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                if (n == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                int ownerUserId = n;
                long l = ((Number)DesktopDownloadRepository.access$getQueries$p(this.this$0).countValid(ownerUserId).executeAsOne()).longValue();
                boolean canMore = l < 120L;
                long freeSpaceMB = DesktopAppDirs.INSTANCE.getFreeDiskSpace() / 0x100000L;
                if (freeSpaceMB < 100L) {
                    BuildersKt.launch$default((CoroutineScope)DesktopDownloadRepository.access$getScope$p(this.this$0), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, freeSpaceMB, null){
                        private int label;
                        private /* synthetic */ DesktopDownloadRepository this$0;
                        private /* synthetic */ long $freeSpaceMB;
                        {
                            void var2_2;
                            void var1_1;
                            this.this$0 = var1_1;
                            this.$freeSpaceMB = var2_2;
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
                                    if (DesktopDownloadRepository.access$get_downloadEvents$p(this.this$0).emit((Object)new DownloadEvent.LowDiskSpace(this.$freeSpaceMB), (Continuation)this) != object) return Unit.INSTANCE;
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
                return Boxing.boxBoolean((boolean)var1_2);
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
    public final Object isEpisodeDownloaded(int animeId, int episodeNumber, int language, Continuation<? super Boolean> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, (int)var2_2, (int)var3_3, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ int $language;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$episodeNumber = var3_3;
                this.$language = $language;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (!DesktopDownloadRepository.access$getSessionManager$p(this.this$0).isPremium()) {
                    return Boxing.boxBoolean((boolean)false);
                }
                Integer n = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                if (n == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                int ownerUserId = n;
                return DesktopDownloadRepository.access$getQueries$p(this.this$0).isEpisodeDownloaded(this.$animeId, this.$episodeNumber, this.$language, (int)var1_2).executeAsOne();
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
        }), $completion);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getCompletedDownloadPath(int animeId, int episodeNumber, int language, Continuation<? super String> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(this, (int)var1_1, (int)var2_2, (int)var3_3, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ int $language;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$episodeNumber = var3_3;
                this.$language = $language;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (!DesktopDownloadRepository.access$getSessionManager$p(this.this$0).isPremium()) {
                    return null;
                }
                Integer n = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                if (n == null) {
                    return null;
                }
                int ownerUserId = n;
                DownloadedEpisodeEntity entity = (DownloadedEpisodeEntity)DesktopDownloadRepository.access$getQueries$p(this.this$0).selectEpisode(this.$animeId, this.$episodeNumber, this.$language, ownerUserId).executeAsOneOrNull();
                if (entity != null && entity.getDownload_status() == DownloadStatus.COMPLETED.getValue()) {
                    String storedPath = entity.getLocal_path();
                    if (storedPath != null) {
                        String string2;
                        void var2_4 = string2;
                        if ((string2 = StringsKt.endsWith((String)string2, (String)".mp4", (boolean)true) ? string2 : null) != null) {
                            String it = string2;
                            File file = new File(it);
                            if (file.isFile() && var2_4.length() > 0L) {
                                return string2;
                            }
                            return null;
                        }
                    }
                    return null;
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
            private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getAvailableDiskSpaceBytes(Continuation<? super Long> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Long>, Object>(null){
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
                return Boxing.boxLong((long)DesktopAppDirs.INSTANCE.getFreeDiskSpace());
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
            private Object invoke(CoroutineScope p1, Continuation<? super Long> p2) {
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
    public final Object getTotalDownloadedBytes(Continuation<? super Long> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Long>, Object>(this, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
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
                void var1_2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Integer n = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                if (n == null) {
                    return Boxing.boxLong((long)0L);
                }
                int ownerUserId = n;
                return DesktopDownloadRepository.access$getQueries$p(this.this$0).totalDownloadedBytes((int)var1_2).executeAsOne();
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
            private Object invoke(CoroutineScope p1, Continuation<? super Long> p2) {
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
    public final Object startDownload-gIAlu-s(DownloadRequest request, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof startDownload.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.startDownload-gIAlu-s(null, (Continuation<? super Result<String>>)((Continuation)this));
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
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object>(this, request, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ DownloadRequest $request;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$request = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object $result) {
                        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!DesktopDownloadRepository.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                                    return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new PremiumEntitlementRequiredException())));
                                }
                                this.I$0 = ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                                this.label = 1;
                                v0 = this.this$0.canDownloadMore((Continuation<? super Boolean>)((Continuation)this));
                                ** if (v0 != var3_3) goto lbl14
lbl13:
                                // 1 sources

                                return var3_3;
lbl14:
                                // 1 sources

                                ** GOTO lbl20
                            }
                            case 1: {
                                ownerUserId = this.I$0;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl20:
                                    // 2 sources

                                    if (!((Boolean)v0).booleanValue()) {
                                        return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("L\u00edmite de descargas alcanzado"))));
                                    }
                                    downloadId = "dl_" + this.$request.getAnimeId() + "_" + this.$request.getEpisodeNumber() + "_" + this.$request.getLanguage() + "_" + Uuid.Companion.random();
                                    var3_3 = DesktopDownloadRepository.access$getLog$p(this.this$0);
                                    var4_7 = this.$request;
                                    $this$iv.getTag();
                                    $this$iv = $this$iv;
                                    severity$iv$iv = Severity.Info;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "\ud83d\udce5 startDownload: " + downloadId + " (anime=" + var4_7.getAnimeId() + " ep=" + var4_7.getEpisodeNumber() + " lang=" + var4_7.getLanguage() + ")";
                                    }
                                    now /* !! */  = TimeProviderKt.getUtcNow();
                                    DesktopDownloadRepository.access$getQueries$p(this.this$0).insert(downloadId, ownerUserId, this.$request.getAnimeId(), this.$request.getAnimeName(), this.$request.getAnimePoster(), this.$request.getEpisodeNumber(), this.$request.getEpisodeId(), this.$request.getLanguage(), this.$request.getServerName(), this.$request.getPlayerId(), DownloadStatus.QUEUED.getValue(), 0.0, 0L, 0L, null, this.$request.getStreamUrl(), (String)now /* !! */ , null, null);
                                    if (this.$request.getHeaders().isEmpty() == false) {
                                        ownerUserId = DesktopDownloadRepository.access$getDownloadHeaders$p(this.this$0);
                                        now /* !! */  = this.$request.getHeaders();
                                        ownerUserId.put(downloadId, now /* !! */ );
                                    }
                                    DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                                    ownerUserId /* !! */  = Result.constructor-impl((Object)downloadId);
                                }
                                catch (Exception e) {
                                    now /* !! */  = DesktopDownloadRepository.access$getLog$p(this.this$0);
                                    (Throwable)e;
                                    $this$iv.getTag();
                                    ownerUserId /* !! */  = $this$iv;
                                    severity$iv$iv = Severity.Error;
                                    var2_6.getConfig().getMinSeverity().compareTo((Enum)var3_3);
                                    var2_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_2)));
                                }
                                return Result.box-impl((Object)var2_6);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (DownloadRequest)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl23:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object queueDownload-bMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof queueDownload.1)) ** GOTO lbl-1000
        var8_8 = $completion;
        if ((var8_8.label & -2147483648) != 0) {
            var8_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.queueDownload-bMdYcbs(0, null, null, 0, 0, 0, (Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = episodeNumber;
                $continuation.I$2 = episodeId;
                $continuation.I$3 = language;
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object>(this, animeId, episodeNumber, language, animeName, animePoster, episodeId, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ int $animeId;
                    private /* synthetic */ int $episodeNumber;
                    private /* synthetic */ int $language;
                    private /* synthetic */ String $animeName;
                    private /* synthetic */ String $animePoster;
                    private /* synthetic */ int $episodeId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$animeId = var2_2;
                        this.$episodeNumber = var3_3;
                        this.$language = $language;
                        this.$animeName = $animeName;
                        this.$animePoster = $animePoster;
                        this.$episodeId = $episodeId;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object $result) {
                        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!DesktopDownloadRepository.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                                    return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new PremiumEntitlementRequiredException())));
                                }
                                this.I$0 = ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                                this.label = 1;
                                v0 = this.this$0.canDownloadMore((Continuation<? super Boolean>)((Continuation)this));
                                ** if (v0 != var3_3) goto lbl14
lbl13:
                                // 1 sources

                                return var3_3;
lbl14:
                                // 1 sources

                                ** GOTO lbl20
                            }
                            case 1: {
                                ownerUserId = this.I$0;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl20:
                                    // 2 sources

                                    if (!((Boolean)v0).booleanValue()) {
                                        return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("L\u00edmite de descargas alcanzado"))));
                                    }
                                    downloadId = "dl_" + this.$animeId + "_" + this.$episodeNumber + "_" + this.$language + "_" + Uuid.Companion.random();
                                    now /* !! */  = TimeProviderKt.getUtcNow();
                                    DesktopDownloadRepository.access$getQueries$p(this.this$0).insert(downloadId, ownerUserId, this.$animeId, this.$animeName, this.$animePoster, this.$episodeNumber, this.$episodeId, this.$language, "", 0, DownloadStatus.QUEUED.getValue(), 0.0, 0L, 0L, null, null, (String)now /* !! */ , null, null);
                                    ownerUserId = DesktopDownloadRepository.access$getLog$p(this.this$0);
                                    now = this.$animeId;
                                    var4_7 = this.$episodeNumber;
                                    var5_9 = this.$language;
                                    var6_10 = this.this$0;
                                    $this$iv.getTag();
                                    $this$iv = $this$iv;
                                    severity$iv$iv = Severity.Info;
                                    if (var2_6.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "\ud83d\udce5 queueDownload: " + downloadId + " queued (anime=" + now + " ep=" + var4_7 + " lang=" + var5_9 + ") waiting for semaphore (available=" + DesktopDownloadRepository.access$getDownloadSemaphore$p(var6_10).getAvailablePermits() + ")";
                                    }
                                    DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                                    var2_6 = Result.constructor-impl((Object)downloadId);
                                }
                                catch (Exception e) {
                                    now /* !! */  = DesktopDownloadRepository.access$getLog$p(this.this$0);
                                    (Throwable)e;
                                    $this$iv.getTag();
                                    $this$iv = $this$iv;
                                    severity$iv$iv = Severity.Error;
                                    var3_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                    var2_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_2)));
                                }
                                return Result.box-impl((Object)var2_6);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var9_9) {
                    return var9_9;
                }
                ** GOTO lbl38
            }
            case 1: {
                $continuation.I$3;
                $continuation.I$2;
                $continuation.I$1;
                $continuation.I$0;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object pauseDownload-gIAlu-s(String downloadId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof pauseDownload.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.pauseDownload-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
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
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(this, downloadId, null){
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ String $downloadId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$downloadId = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        try {
                            void var3_6;
                            Object this_$iv$iv;
                            BaseLogger $this$iv;
                            int ownerUserId22 = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                            if ((DownloadedEpisodeEntity)DesktopDownloadRepository.access$getQueries$p(this.this$0).selectById(this.$downloadId, ownerUserId22).executeAsOneOrNull() == null) {
                                return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("Descarga no encontrada"))));
                            }
                            DesktopDownloadRepository.access$getQueries$p(this.this$0).updateStatus(DownloadStatus.PAUSED.getValue(), this.$downloadId);
                            Job job2 = (Job)DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).remove(this.$downloadId);
                            if (job2 != null) {
                                Job.cancel$default((Job)job2, null, (int)1, null);
                            }
                            Logger ownerUserId22 = DesktopDownloadRepository.access$getLog$p(this.this$0);
                            String string2 = this.$downloadId;
                            $this$iv.getTag();
                            $this$iv = $this$iv;
                            Severity severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_6) <= 0) {
                                String cfr_ignored_0 = "pauseDownload: " + string2;
                            }
                            this_$iv$iv = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Exception e) {
                            void var1_4;
                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_4)));
                        }
                        return Result.box-impl((Object)object);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl23:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object resumeDownload-gIAlu-s(String downloadId, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof resumeDownload.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.resumeDownload-gIAlu-s(null, (Continuation<? super Result<String>>)((Continuation)this));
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
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object>(this, downloadId, null){
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ String $downloadId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$downloadId = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        if (!DesktopDownloadRepository.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                            return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new PremiumEntitlementRequiredException())));
                        }
                        try {
                            Object this_$iv$iv;
                            BaseLogger $this$iv;
                            CharSequence charSequence;
                            Map cachedHeaders2;
                            Map map2;
                            int ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                            DownloadedEpisodeEntity downloadedEpisodeEntity = (DownloadedEpisodeEntity)DesktopDownloadRepository.access$getQueries$p(this.this$0).selectById(this.$downloadId, ownerUserId).executeAsOneOrNull();
                            if (downloadedEpisodeEntity == null) {
                                return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("Descarga no encontrada: " + this.$downloadId))));
                            }
                            DownloadedEpisodeEntity entity = downloadedEpisodeEntity;
                            Job job2 = (Job)DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).remove(this.$downloadId);
                            if (job2 != null) {
                                Job.cancel$default((Job)job2, null, (int)1, null);
                            }
                            if ((map2 = (Map)DesktopDownloadRepository.access$getDownloadHeaders$p(this.this$0).get(this.$downloadId)) == null) {
                                map2 = cachedHeaders2 = MapsKt.emptyMap();
                            }
                            if ((entity.getDownload_status() == DownloadStatus.FAILED.getValue() || (charSequence = (CharSequence)entity.getStream_url()) == null || StringsKt.isBlank((CharSequence)charSequence) || cachedHeaders2.isEmpty() ? true : (cachedHeaders2 = false)) && !StringsKt.isBlank((CharSequence)entity.getServer_name())) {
                                DesktopDownloadRepository.access$failedServersFor(this.this$0, this.$downloadId).add(entity.getServer_name());
                            }
                            DesktopDownloadRepository.access$getQueries$p(this.this$0).markQueued(this.$downloadId);
                            DesktopDownloadRepository.access$getRetryCount$p(this.this$0).remove(this.$downloadId);
                            DesktopDownloadRepository.access$getHlsDownloader$p(this.this$0);
                            int lastSegment = HlsDownloader.countDownloadedSegments(this.$downloadId);
                            entity = DesktopDownloadRepository.access$getLog$p(this.this$0);
                            String cachedHeaders2 = this.$downloadId;
                            $this$iv.getTag();
                            $this$iv = $this$iv;
                            Severity severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                String cfr_ignored_0 = "resumeDownload: " + cachedHeaders2 + " from segment " + lastSegment;
                            }
                            DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                            this_$iv$iv = Result.constructor-impl((Object)this.$downloadId);
                        }
                        catch (Exception e) {
                            void var1_4;
                            void var3_11;
                            void var2_8;
                            BaseLogger $this$iv;
                            Logger cachedHeaders2 = DesktopDownloadRepository.access$getLog$p(this.this$0);
                            Throwable cfr_ignored_1 = (Throwable)e;
                            $this$iv.getTag();
                            $this$iv = $this$iv;
                            Severity severity$iv$iv = Severity.Error;
                            var2_8.getConfig().getMinSeverity().compareTo((Enum)var3_11);
                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_4)));
                        }
                        return Result.box-impl((Object)object);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl23:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object deleteDownload-gIAlu-s(String downloadId, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof deleteDownload.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.deleteDownload-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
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
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(this, downloadId, null){
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ String $downloadId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$downloadId = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        try {
                            void var3_6;
                            Object this_$iv$iv;
                            BaseLogger $this$iv;
                            int ownerUserId22 = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                            if ((DownloadedEpisodeEntity)DesktopDownloadRepository.access$getQueries$p(this.this$0).selectById(this.$downloadId, ownerUserId22).executeAsOneOrNull() == null) {
                                return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("Descarga no encontrada"))));
                            }
                            Job job2 = (Job)DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).get(this.$downloadId);
                            if (job2 != null) {
                                Job.cancel$default((Job)job2, null, (int)1, null);
                            }
                            DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).remove(this.$downloadId);
                            DesktopAppDirs.INSTANCE.deleteDownloadFiles(this.$downloadId);
                            DesktopDownloadRepository.access$getQueries$p(this.this$0).deleteById(this.$downloadId, ownerUserId22);
                            DesktopDownloadRepository.access$getRetryCount$p(this.this$0).remove(this.$downloadId);
                            DesktopDownloadRepository.access$getFailedServersByDownload$p(this.this$0).remove(this.$downloadId);
                            DesktopDownloadRepository.access$getDownloadHeaders$p(this.this$0).remove(this.$downloadId);
                            Logger ownerUserId22 = DesktopDownloadRepository.access$getLog$p(this.this$0);
                            String string2 = this.$downloadId;
                            $this$iv.getTag();
                            $this$iv = $this$iv;
                            Severity severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_6) <= 0) {
                                String cfr_ignored_0 = "deleteDownload: " + string2;
                            }
                            this_$iv$iv = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Exception e) {
                            void var1_4;
                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_4)));
                        }
                        return Result.box-impl((Object)object);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl23:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object refreshStreamUrl-gIAlu-s(String downloadId, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof refreshStreamUrl.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super refreshStreamUrl.1>)var2_2){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = this.this$0.refreshStreamUrl-gIAlu-s(null, (Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(null);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object>(this, null, null){
                    private int I$0;
                    private Object L$0;
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
                    private /* synthetic */ String $downloadId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$downloadId = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object $result) {
                        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                                v0 = (DownloadedEpisodeEntity)DesktopDownloadRepository.access$getQueries$p(this.this$0).selectById(this.$downloadId, ownerUserId).executeAsOneOrNull();
                                if (v0 == null) {
                                    return Result.box-impl((Object)Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("Descarga no encontrada: " + this.$downloadId))));
                                }
                                entity = v0;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)entity);
                                this.I$0 = ownerUserId;
                                this.label = 1;
                                v1 = DesktopDownloadRepository.access$refreshStreamUrlInternal-yxL6bBk(this.this$0, this.$downloadId, entity.getAnime_id(), entity.getEpisode_number(), entity.getLanguage(), (Continuation)this);
                                ** if (v1 != var3_3) goto lbl18
lbl17:
                                // 1 sources

                                return var3_3;
lbl18:
                                // 1 sources

                                ** GOTO lbl26
                            }
                            case 1: {
                                (DownloadedEpisodeEntity)this.L$0;
                                try {
                                    ResultKt.throwOnFailure((Object)ownerUserId);
                                    v1 = ((Result)ownerUserId).unbox-impl();
lbl26:
                                    // 2 sources

                                    ownerUserId = v1;
                                    entity = this.this$0;
                                    var3_3 = this.$downloadId;
                                    if (Result.isSuccess-impl((Object)ownerUserId)) {
                                        ownerUserId = (RefreshedStream)ownerUserId;
                                        url = ownerUserId.component1();
                                        headers /* !! */  = ownerUserId.component2();
                                        if (headers /* !! */ .isEmpty() == false) {
                                            ((Map)DesktopDownloadRepository.access$getDownloadHeaders$p((DesktopDownloadRepository)entity)).put(var3_3, headers /* !! */ );
                                        }
                                        v2 = Result.constructor-impl((Object)url);
                                    } else {
                                        v2 = Result.constructor-impl((Object)headers /* !! */ );
                                    }
                                    headers /* !! */  = v2;
                                }
                                catch (Exception e) {
                                    headers /* !! */  = DesktopDownloadRepository.access$getLog$p(this.this$0);
                                    (Throwable)e;
                                    $this$iv.getTag();
                                    $this$iv = $this$iv;
                                    severity$iv$iv = Severity.Error;
                                    var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var2_5)));
                                }
                                return Result.box-impl((Object)var1_1);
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
                    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var2_2) {
                    return var2_2;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl23:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void startTracking() {
        void var2_2;
        void var1_1;
        if (this.isTracking) {
            return;
        }
        this.isTracking = true;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int I$0;
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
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
                        v0 = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                        if (v0 == null) {
                            return Unit.INSTANCE;
                        }
                        this.I$0 = ownerUserId = v0.intValue();
                        this.label = 1;
                        if (DesktopDownloadRepository.access$claimLegacyDownloadsForVerifiedPremium(this.this$0, ownerUserId, (Continuation)this) == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ownerUserId = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl16:
                        // 2 sources

                        this.I$0 = ownerUserId;
                        this.label = 2;
                        if (DesktopDownloadRepository.access$migrateLegacyCompletedDownloads(this.this$0, ownerUserId, (Continuation)this) == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        ownerUserId = this.I$0;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl24:
                        // 2 sources

                        var1_1 = DesktopDownloadRepository.access$getQueries$p(this.this$0).selectActive(ownerUserId).executeAsList();
                        var1_1 = var1_1.iterator();
                        while (var1_1.hasNext()) {
                            entity = (DownloadedEpisodeEntity)var1_1.next();
                            if (DesktopDownloadRepository.access$getActiveJobs$p(this.this$0).containsKey(entity.getId())) continue;
                            if (entity.getDownload_status() != DownloadStatus.QUEUED.getValue()) {
                                DesktopDownloadRepository.access$getQueries$p(this.this$0).markQueued(entity.getId());
                            }
                            DesktopDownloadRepository.access$getHlsDownloader$p(this.this$0);
                            startSeg = HlsDownloader.countDownloadedSegments(entity.getId());
                            $this$iv = DesktopDownloadRepository.access$getLog$p(this.this$0);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
                            "Recovering queued download: " + var2_5.getId() + " from segment " + (int)var3_3;
                        }
                        DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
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
    @Override
    public final void stopTracking() {
        void var2_2;
        void var1_1;
        this.isTracking = false;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    private final void triggerQueueProcessing() {
        if (this.currentOwnerUserIdOrNull() == null || !this.premiumEntitlement.hasValidEntitlement()) {
            return;
        }
        Object object = this.queueProcessorLock;
        synchronized (object) {
            CollectionsKt.removeAll((Iterable)this.queueWorkerJobs, DesktopDownloadRepository::triggerQueueProcessing$lambda$0$0);
            int n = RangesKt.coerceAtLeast((int)(2 - this.queueWorkerJobs.size()), (int)0);
            for (int i = 0; i < n; ++i) {
                Job worker2 = BuildersKt.launch$default((CoroutineScope)this.scope, null, (CoroutineStart)CoroutineStart.LAZY, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    private int label;
                    private /* synthetic */ DesktopDownloadRepository this$0;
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
                                if (DesktopDownloadRepository.access$processQueue(this.this$0, (Continuation)this) != object) return Unit.INSTANCE;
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
                }), (int)1, null);
                ((Collection)this.queueWorkerJobs).add(worker2);
                worker2.invokeOnCompletion(arg_0 -> DesktopDownloadRepository.triggerQueueProcessing$lambda$0$1$0(this, worker2, arg_0));
                worker2.start();
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final Object migrateLegacyCompletedDownloads$7899b44e$3eae8501(int ownerUserId) {
        void var1_1;
        Object object = this.queries.selectCompleted((int)var1_1).executeAsList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_4;
            Throwable this_$iv$iv;
            String storedPath;
            Object e = object.next();
            DownloadedEpisodeEntity entity = (DownloadedEpisodeEntity)e;
            if (entity.getLocal_path() == null || !StringsKt.endsWith((String)storedPath, (String)".ts", (boolean)true)) continue;
            Object legacyTs = new File(storedPath);
            if (!((File)legacyTs).isFile() || ((File)legacyTs).length() <= 0L) {
                this.queries.markFailed("El archivo descargado ya no existe", entity.getId());
                continue;
            }
            legacyTs = this.hlsDownloader.migrateLegacyTs-gIAlu-s(entity.getId(), (File)legacyTs);
            if (Result.isSuccess-impl((Object)legacyTs)) {
                File mp4 = (File)legacyTs;
                String string2 = mp4.getAbsolutePath();
                long l = mp4.length();
                String string3 = entity.getCompleted_at();
                if (string3 == null) {
                    string3 = TimeProviderKt.getUtcNow();
                }
                this.queries.markCompleted(string2, l, string3, entity.getId());
                Logger $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Info;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_0 = "Migrated legacy download to MP4: " + entity.getId();
                }
            }
            if (Result.exceptionOrNull-impl((Object)legacyTs) == null) continue;
            legacyTs = this_$iv$iv;
            String friendly = TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(this_$iv$iv.getMessage());
            this.queries.markFailed(friendly, entity.getId());
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (var3_4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
            String cfr_ignored_1 = "Legacy TS migration failed: " + ((DownloadedEpisodeEntity)e).getId();
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object processQueue(Continuation<? super Unit> $completion) {
        if (!($completion instanceof processQueue.1)) ** GOTO lbl-1000
        var6_7 = $completion;
        if ((var6_7.label & -2147483648) != 0) {
            var6_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Semaphore L$0$5f790d9c;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    return DesktopDownloadRepository.access$processQueue(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
lbl12:
                // 2 sources

                while (JobKt.isActive((CoroutineContext)$continuation.getContext())) {
                    v0 = this.currentOwnerUserIdOrNull();
                    if (v0 == null) {
                        return Unit.INSTANCE;
                    }
                    ownerUserId = v0;
                    if (!this.premiumEntitlement.hasValidEntitlement()) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $result = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0$5f790d9c = $this$withPermit$iv = this.downloadSemaphore;
                    $continuation.L$1 = null;
                    $continuation.I$0 = severity$iv$iv;
                    $continuation.label = 1;
                    if ($this$withPermit$iv.acquire((Continuation)$continuation) == var7_9) {
                        return var7_9;
                    }
                    ** GOTO lbl39
                }
                break;
            }
            case 1: {
                ownerUserId = $continuation.I$0;
                $this$withPermit$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl39:
                // 3 sources

                var3_11 = this.queueClaimMutex;
                $completion$iv = $continuation;
                $continuation.L$0$5f790d9c = $this$withPermit$iv;
                $continuation.L$1 = $this$withLock_u24default$iv;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$completion$iv);
                $continuation.I$0 = ownerUserId;
                $continuation.label = 2;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$completion$iv) == var7_9) {
                    return var7_9;
                }
                ** GOTO lbl57
            }
            case 2: {
                ownerUserId = $continuation.I$0;
                $continuation.L$2;
                $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                $this$withPermit$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var4_8);
lbl57:
                // 2 sources

                try {
                    v1 = (DownloadedEpisodeEntity)this.queries.selectNextQueued(ownerUserId).executeAsOneOrNull();
                    if (v1 != null) {
                        var4_8 = v1;
                        it = v1;
                        this.queries.updateStatus(DownloadStatus.PENDING.getValue(), it.getId());
                        v2 = var4_8;
                    } else {
                        v2 = null;
                    }
                    var4_8 = v2;
                }
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
                if (var4_8 != null) ** GOTO lbl77
                ownerUserId = Unit.INSTANCE;
                $this$withPermit$iv.release();
                return ownerUserId;
lbl77:
                // 2 sources

                next = v3;
                $continuation.L$0$5f790d9c = $this$withPermit$iv;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_11);
                $continuation.L$2 = null;
                $continuation.I$0 = var1_2;
                $continuation.label = 3;
                if (this.processQueuedDownload(next.getId(), (Continuation<? super Unit>)$continuation) == var7_9) {
                    return var7_9;
                }
                ** GOTO lbl98
            }
            case 3: {
                $continuation.I$0;
                (DownloadedEpisodeEntity)$continuation.L$1;
                $this$withPermit$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)var4_8);
                }
                catch (Throwable var1_6) {
                    var2_10.release();
                    throw var1_6;
                }
lbl98:
                // 2 sources

                $this$withPermit$iv.release();
                ** GOTO lbl12
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object processQueuedDownload(String downloadId, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [17[CASE], 7[TRYBLOCK]], but top level block is 23[SWITCH]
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
    private final Object refreshStreamUrlInternal-yxL6bBk(String downloadId, int animeId, int episodeNumber, int language, Continuation<? super Result<RefreshedStream>> $completion) {
        if (!($completion instanceof refreshStreamUrlInternal.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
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
                ServerPlayer L$6$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopDownloadRepository this$0;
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
                    Object object = DesktopDownloadRepository.access$refreshStreamUrlInternal-yxL6bBk(this.this$0, null, 0, 0, 0, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                langCode = String.valueOf(language);
                $continuation.L$0 = downloadId;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)langCode);
                $continuation.I$0 = animeId;
                $continuation.I$1 = episodeNumber;
                $continuation.I$2 = language;
                $continuation.label = 1;
                v0 = FlowKt.first(this.playerRepository.getServersForPlayer(animeId, episodeNumber, langCode), (Continuation)$continuation);
                if (v0 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl31
            }
            case 1: {
                language = $continuation.I$2;
                episodeNumber = $continuation.I$1;
                animeId = $continuation.I$0;
                langCode = (String)$continuation.L$1;
                downloadId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                if ((servers = (List)v0).isEmpty()) {
                    return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("No hay servidores disponibles")));
                }
                v1 = this.failedServersByDownload.get(downloadId);
                v2 = v1 != null ? CollectionsKt.toSet((Iterable)v1) : null;
                if (v2 == null) {
                    v2 = rememberedFailures = SetsKt.emptySet();
                }
                if (!(($this$all$iv = (Iterable)servers) instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                    for (Object $result : $this$all$iv) {
                        candidate = (ServerPlayer)$result;
                        $this$any$iv = rememberedFailures;
                        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                            $this$any$iv = $this$any$iv.iterator();
                            while ($this$any$iv.hasNext()) {
                                var10_16 = $this$any$iv.next();
                                if (!StringsKt.equals((String)(var10_16 = (String)var10_16), (String)candidate.getServerName(), (boolean)true)) continue;
                                v3 = true;
                                break;
                            }
                        } else {
                            v3 = false;
                        }
                        if (v3) continue;
                        v4 = 0;
                        break;
                    }
                } else {
                    v4 = 1;
                }
                allServersFailed = v4;
                v5 = failedServers = v4 != 0 ? SetsKt.emptySet() : rememberedFailures;
                if (allServersFailed != 0) {
                    this.failedServersByDownload.remove(downloadId);
                }
                var10_16 = DownloadServerPolicyKt.orderDownloadServers(servers, "", failedServers).iterator();
lbl60:
                // 2 sources

                while (var10_16.hasNext()) {
                    server = var10_16.next();
                    $continuation.L$0 = downloadId;
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)langCode);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)servers);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)rememberedFailures);
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)failedServers);
                    $continuation.L$5 = var10_16;
                    $continuation.L$6$5f790d9c = server;
                    $continuation.I$0 = animeId;
                    $continuation.I$1 = episodeNumber;
                    $continuation.I$2 = language;
                    $continuation.I$3 = allServersFailed;
                    $continuation.label = 2;
                    v6 = this.streamExtractor.extractStream(server, (Continuation<? super ExtractionResult>)$continuation);
                    if (v6 == var14_8) {
                        return var14_8;
                    }
                    ** GOTO lbl93
                }
                break;
            }
            case 2: {
                allServersFailed = $continuation.I$3;
                language = $continuation.I$2;
                episodeNumber = $continuation.I$1;
                animeId = $continuation.I$0;
                server = $continuation.L$6$5f790d9c;
                var10_16 = (Iterator<ServerPlayer>)$continuation.L$5;
                failedServers = (Set)$continuation.L$4;
                rememberedFailures = (Set<E>)$continuation.L$3;
                servers = (List)$continuation.L$2;
                langCode = (String)$continuation.L$1;
                downloadId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl93:
                // 2 sources

                result = (ExtractionResult)v6;
                JobKt.ensureActive((CoroutineContext)$continuation.getContext());
                if (result instanceof ExtractionResult.Success) {
                    this.queries.updateStreamSource(((ExtractionResult.Success)result).getStreamUrl(), server.getServerName(), server.getPlayerId(), downloadId);
                    $this$iv = this.log;
                    $this$iv.getTag();
                    failedServers = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "refreshStreamUrl: " + downloadId + " \u2192 " + StringsKt.take((String)((ExtractionResult.Success)result).getStreamUrl(), (int)60) + "...";
                    }
                    return Result.constructor-impl((Object)new RefreshedStream(((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders()));
                }
                this.failedServersFor(downloadId).add(server.getServerName());
                ** GOTO lbl60
            }
        }
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new IllegalStateException("No se pudo extraer URL de ning\u00fan servidor")));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Set<String> failedServersFor(String downloadId) {
        void var1_1;
        Set set = this.failedServersByDownload.computeIfAbsent((String)var1_1, arg_0 -> DesktopDownloadRepository.failedServersFor$lambda$1(DesktopDownloadRepository::failedServersFor$lambda$0, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)set, (String)"computeIfAbsent(...)");
        return set;
    }

    private final Integer currentOwnerUserIdOrNull() {
        User user = this.sessionManager.getCurrentUser();
        if (user != null) {
            Integer n = user.getId();
            int n2 = ((Number)n).intValue();
            if (n2 > 0) {
                return n;
            }
            return null;
        }
        return null;
    }

    private final int requireCurrentOwnerUserId() {
        Integer n = this.currentOwnerUserIdOrNull();
        if (n != null) {
            return n;
        }
        throw new IllegalStateException("Debes iniciar sesi\u00f3n");
    }

    /*
     * WARNING - void declaration
     */
    private final Object claimLegacyDownloadsForVerifiedPremium$7899b44e$3eae8501(int ownerUserId) {
        void var3_3;
        void var2_2;
        if (ownerUserId <= 0 || ((Number)this.queries.countUnowned().executeAsOne()).longValue() == 0L) {
            return Unit.INSTANCE;
        }
        if (!this.premiumEntitlement.hasValidEntitlement()) {
            return Unit.INSTANCE;
        }
        this.queries.claimLegacyDownloads(ownerUserId);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            void var1_1;
            String cfr_ignored_0 = "Descargas legacy asociadas de forma segura al usuario " + (int)var1_1;
        }
        return Unit.INSTANCE;
    }

    private static final boolean triggerQueueProcessing$lambda$0$0(Job it) {
        Job job2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return !job2.isActive();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit triggerQueueProcessing$lambda$0$1$0(DesktopDownloadRepository this$0, Job $worker, Throwable it) {
        DesktopDownloadRepository desktopDownloadRepository;
        Object object = this$0.queueProcessorLock;
        synchronized (object) {
            void var1_2;
            this$0.queueWorkerJobs.remove(var1_2);
        }
        BuildersKt.launch$default((CoroutineScope)this$0.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(desktopDownloadRepository, null){
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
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
                ResultKt.throwOnFailure((Object)$result);
                Integer ownerUserId = DesktopDownloadRepository.access$currentOwnerUserIdOrNull(this.this$0);
                if (ownerUserId != null && DesktopDownloadRepository.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement() && DesktopDownloadRepository.access$getQueries$p(this.this$0).selectNextQueued(var1_1.intValue()).executeAsOneOrNull() != null) {
                    DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                }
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
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean processQueuedDownload$lambda$3(Job $workerJob, DesktopDownloadRepository this$0, String $downloadId, TransactionWithReturn $this$transactionWithResult) {
        void var2_2;
        void var1_1;
        block3: {
            block2: {
                DownloadedEpisodeEntity downloadedEpisodeEntity;
                Intrinsics.checkNotNullParameter((Object)$this$transactionWithResult, (String)"$this$transactionWithResult");
                JobKt.ensureActive((Job)$workerJob);
                DownloadedEpisodeEntity current = (DownloadedEpisodeEntity)this$0.queries.selectByIdInternal($downloadId).executeAsOneOrNull();
                if (current == null) break block2;
                Integer n = this$0.currentOwnerUserIdOrNull();
                if (n == null || current.getOwner_user_id() != n.intValue()) break block2;
                Object[] objectArray = new Integer[2];
                Object[] objectArray2 = objectArray;
                objectArray[0] = DownloadStatus.PENDING.getValue();
                objectArray2[1] = DownloadStatus.DOWNLOADING.getValue();
                if (CollectionsKt.listOf((Object[])objectArray2).contains(downloadedEpisodeEntity.getDownload_status())) break block3;
            }
            return false;
        }
        var1_1.queries.markDownloading((String)var2_2);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit processQueuedDownload$lambda$5(DesktopDownloadRepository this$0, String $downloadId, int downloaded2, int total, long bytes) {
        void var1_1;
        void var3_3;
        void var2_2;
        long l = bytes;
        this$0.queries.updateProgress((double)var2_2 / (double)RangesKt.coerceAtLeast((int)var3_3, (int)1), l, l, (String)var1_1);
        return Unit.INSTANCE;
    }

    private static final Set failedServersFor$lambda$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return ConcurrentHashMap.newKeySet();
    }

    /*
     * WARNING - void declaration
     */
    private static final Set failedServersFor$lambda$1(Function1 $tmp0, Object p0) {
        void var1_1;
        return (Set)$tmp0.invoke((Object)var1_1);
    }

    public static final /* synthetic */ DownloadedEpisodeQueries access$getQueries$p(DesktopDownloadRepository $this) {
        return $this.queries;
    }

    public static final /* synthetic */ Integer access$currentOwnerUserIdOrNull(DesktopDownloadRepository $this) {
        return $this.currentOwnerUserIdOrNull();
    }

    public static final /* synthetic */ CoroutineScope access$getScope$p(DesktopDownloadRepository $this) {
        return $this.scope;
    }

    public static final /* synthetic */ MutableSharedFlow access$get_downloadEvents$p(DesktopDownloadRepository $this) {
        return $this._downloadEvents;
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(DesktopDownloadRepository $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ int access$requireCurrentOwnerUserId(DesktopDownloadRepository $this) {
        DesktopDownloadRepository desktopDownloadRepository = $this;
        Integer n = desktopDownloadRepository.currentOwnerUserIdOrNull();
        if (n != null) {
            return n;
        }
        throw new IllegalStateException("Debes iniciar sesi\u00f3n");
    }

    public static final /* synthetic */ Logger access$getLog$p(DesktopDownloadRepository $this) {
        return $this.log;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getDownloadHeaders$p(DesktopDownloadRepository $this) {
        return $this.downloadHeaders;
    }

    public static final /* synthetic */ void access$triggerQueueProcessing(DesktopDownloadRepository $this) {
        DesktopDownloadRepository desktopDownloadRepository = $this;
        if (desktopDownloadRepository.currentOwnerUserIdOrNull() == null || !desktopDownloadRepository.premiumEntitlement.hasValidEntitlement()) {
            return;
        }
        Object object = desktopDownloadRepository.queueProcessorLock;
        synchronized (object) {
            CollectionsKt.removeAll((Iterable)desktopDownloadRepository.queueWorkerJobs, DesktopDownloadRepository::triggerQueueProcessing$lambda$0$0);
            int n = RangesKt.coerceAtLeast((int)(2 - desktopDownloadRepository.queueWorkerJobs.size()), (int)0);
            for (int i = 0; i < n; ++i) {
                Job job2 = BuildersKt.launch$default((CoroutineScope)desktopDownloadRepository.scope, null, (CoroutineStart)CoroutineStart.LAZY, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)1, null);
                ((Collection)desktopDownloadRepository.queueWorkerJobs).add(job2);
                job2.invokeOnCompletion(arg_0 -> DesktopDownloadRepository.triggerQueueProcessing$lambda$0$1$0(desktopDownloadRepository, job2, arg_0));
                job2.start();
            }
            return;
        }
    }

    public static final /* synthetic */ Semaphore access$getDownloadSemaphore$p(DesktopDownloadRepository $this) {
        return $this.downloadSemaphore;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getActiveJobs$p(DesktopDownloadRepository $this) {
        return $this.activeJobs;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Set access$failedServersFor(DesktopDownloadRepository $this, String downloadId) {
        void var1_1;
        return $this.failedServersFor((String)var1_1);
    }

    public static final /* synthetic */ ConcurrentHashMap access$getRetryCount$p(DesktopDownloadRepository $this) {
        return $this.retryCount;
    }

    public static final /* synthetic */ HlsDownloader access$getHlsDownloader$p(DesktopDownloadRepository $this) {
        return $this.hlsDownloader;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getFailedServersByDownload$p(DesktopDownloadRepository $this) {
        return $this.failedServersByDownload;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$refreshStreamUrlInternal-yxL6bBk(DesktopDownloadRepository $this, String downloadId, int animeId, int episodeNumber, int language, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.refreshStreamUrlInternal-yxL6bBk((String)var1_1, (int)var2_2, (int)var3_3, language, (Continuation<? super Result<RefreshedStream>>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$claimLegacyDownloadsForVerifiedPremium(DesktopDownloadRepository $this, int ownerUserId, Continuation $completion) {
        void var1_1;
        DesktopDownloadRepository desktopDownloadRepository = $this;
        if (var1_1 <= 0 || ((Number)desktopDownloadRepository.queries.countUnowned().executeAsOne()).longValue() == 0L) {
            return Unit.INSTANCE;
        }
        if (desktopDownloadRepository.premiumEntitlement.hasValidEntitlement()) {
            desktopDownloadRepository.queries.claimLegacyDownloads((int)var1_1);
            desktopDownloadRepository = desktopDownloadRepository.log;
            desktopDownloadRepository.getTag();
            desktopDownloadRepository = (BaseLogger)desktopDownloadRepository;
            Severity severity = Severity.Info;
            if (desktopDownloadRepository.getConfig().getMinSeverity().compareTo((Enum)severity) <= 0) {
                String cfr_ignored_0 = "Descargas legacy asociadas de forma segura al usuario " + (int)var1_1;
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$migrateLegacyCompletedDownloads(DesktopDownloadRepository $this, int ownerUserId, Continuation $completion) {
        void var1_1;
        DesktopDownloadRepository desktopDownloadRepository = $this;
        Object object = desktopDownloadRepository.queries.selectCompleted((int)var1_1).executeAsList();
        object = object.iterator();
        while (object.hasNext()) {
            Serializable serializable;
            Object object2;
            Object object3 = object.next();
            if (((DownloadedEpisodeEntity)(object3 = (DownloadedEpisodeEntity)object3)).getLocal_path() == null || !StringsKt.endsWith((String)object2, (String)".ts", (boolean)true)) continue;
            if (!((File)(object2 = new File((String)object2))).isFile() || ((File)object2).length() <= 0L) {
                desktopDownloadRepository.queries.markFailed("El archivo descargado ya no existe", ((DownloadedEpisodeEntity)object3).getId());
                continue;
            }
            object2 = desktopDownloadRepository.hlsDownloader.migrateLegacyTs-gIAlu-s(((DownloadedEpisodeEntity)object3).getId(), (File)object2);
            if (Result.isSuccess-impl((Object)object2)) {
                serializable = (File)object2;
                DownloadedEpisodeQueries downloadedEpisodeQueries = desktopDownloadRepository.queries;
                String string2 = ((File)serializable).getAbsolutePath();
                long l = ((File)serializable).length();
                String string3 = ((DownloadedEpisodeEntity)object3).getCompleted_at();
                if (string3 == null) {
                    string3 = TimeProviderKt.getUtcNow();
                }
                downloadedEpisodeQueries.markCompleted(string2, l, string3, ((DownloadedEpisodeEntity)object3).getId());
                serializable = desktopDownloadRepository.log;
                serializable.getTag();
                serializable = (BaseLogger)serializable;
                Severity severity = Severity.Info;
                if (serializable.getConfig().getMinSeverity().compareTo((Enum)severity) <= 0) {
                    String cfr_ignored_0 = "Migrated legacy download to MP4: " + ((DownloadedEpisodeEntity)object3).getId();
                }
            }
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) continue;
            serializable = throwable;
            object2 = throwable;
            object2 = TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(throwable.getMessage());
            desktopDownloadRepository.queries.markFailed((String)object2, ((DownloadedEpisodeEntity)object3).getId());
            object2 = desktopDownloadRepository.log;
            object2.getTag();
            object2 = (BaseLogger)object2;
            serializable = Severity.Error;
            if (object2.getConfig().getMinSeverity().compareTo((Enum)((Object)serializable)) > 0) continue;
            String cfr_ignored_1 = "Legacy TS migration failed: " + ((DownloadedEpisodeEntity)object3).getId();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$processQueue(DesktopDownloadRepository $this, Continuation $completion) {
        void var1_1;
        return $this.processQueue((Continuation<? super Unit>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$processQueuedDownload(DesktopDownloadRepository $this, String downloadId, Continuation $completion) {
        void var2_2;
        return $this.processQueuedDownload(null, (Continuation<? super Unit>)var2_2);
    }

    static {
        new Companion(0);
        long[] lArray = new long[3];
        long[] lArray2 = lArray;
        lArray[0] = 3000L;
        lArray2[1] = 8000L;
        lArray2[2] = 20000L;
        RETRY_DELAYS_MS = lArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$Companion;", "", "<init>", "()V", "MAX_RETRY_ATTEMPTS", "", "RETRY_DELAYS_MS", "", "MIN_FREE_SPACE_MB", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$RefreshedStream;", "", "streamUrl", "", "headers", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getStreamUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class RefreshedStream {
        private final String streamUrl;
        private final Map<String, String> headers;

        /*
         * WARNING - void declaration
         */
        public RefreshedStream(String streamUrl, Map<String, String> headers) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            this.streamUrl = var1_1;
            this.headers = var2_2;
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String component1() {
            return this.streamUrl;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /*
         * WARNING - void declaration
         */
        private static RefreshedStream copy(String streamUrl, Map<String, String> headers) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            return new RefreshedStream(string2, (Map<String, String>)var1_1);
        }

        private static /* synthetic */ RefreshedStream copy$default$59d2bd43(RefreshedStream object, String object2, Map map2, int n) {
            if ((n & 1) != 0) {
                object2 = ((RefreshedStream)object).streamUrl;
            }
            if ((n & 2) != 0) {
                map2 = ((RefreshedStream)object).headers;
            }
            String string2 = object2;
            object2 = map2;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"streamUrl");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"headers");
            return new RefreshedStream((String)object, (Map<String, String>)object2);
        }

        public final String toString() {
            return "RefreshedStream(streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
        }

        public final int hashCode() {
            int n = this.streamUrl.hashCode();
            n = n * 31 + ((Object)this.headers).hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            RefreshedStream refreshedStream;
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshedStream)) {
                return false;
            }
            refreshedStream = refreshedStream;
            if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)refreshedStream.streamUrl)) {
                return false;
            }
            return Intrinsics.areEqual(this.headers, refreshedStream.headers);
        }
    }
}

