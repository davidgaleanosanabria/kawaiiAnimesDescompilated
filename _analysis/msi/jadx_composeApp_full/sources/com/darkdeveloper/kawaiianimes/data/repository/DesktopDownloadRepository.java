package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.TransactionWithReturn;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.data.download.HlsDownloader;
import com.darkdeveloper.kawaiianimes.data.remote.api.TechnicalErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEvent;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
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

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 l2\u00020\u0001:\u0002lmBA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u001c\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u00172\u0006\u00105\u001a\u00020\u0018H\u0016J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u0014\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\u0017H\u0016J\u000e\u00108\u001a\u000209H\u0096@¢\u0006\u0002\u0010:J&\u0010;\u001a\u0002092\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010>J(\u0010?\u001a\u0004\u0018\u00010#2\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020AH\u0096@¢\u0006\u0002\u0010:J\u000e\u0010B\u001a\u00020AH\u0096@¢\u0006\u0002\u0010:J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010E\u001a\u00020FH\u0096@¢\u0006\u0004\bG\u0010HJH\u0010I\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u00105\u001a\u00020\u00182\u0006\u0010J\u001a\u00020#2\b\u0010K\u001a\u0004\u0018\u00010#2\u0006\u0010<\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0096@¢\u0006\u0004\bM\u0010NJ\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020P0D2\u0006\u0010Q\u001a\u00020#H\u0096@¢\u0006\u0004\bR\u0010SJ\u001e\u0010T\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010Q\u001a\u00020#H\u0096@¢\u0006\u0004\bU\u0010SJ\u001e\u0010V\u001a\b\u0012\u0004\u0012\u00020P0D2\u0006\u0010Q\u001a\u00020#H\u0096@¢\u0006\u0004\bW\u0010SJ\u001e\u0010X\u001a\b\u0012\u0004\u0012\u00020#0D2\u0006\u0010Q\u001a\u00020#H\u0096@¢\u0006\u0004\bY\u0010SJ\b\u0010[\u001a\u00020PH\u0016J\b\u0010\\\u001a\u00020PH\u0016J\b\u0010]\u001a\u00020PH\u0002J\u0016\u0010^\u001a\u00020P2\u0006\u0010_\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010`J\u000e\u0010a\u001a\u00020PH\u0082@¢\u0006\u0002\u0010:J\u0016\u0010b\u001a\u00020P2\u0006\u0010Q\u001a\u00020#H\u0082@¢\u0006\u0002\u0010SJ6\u0010c\u001a\b\u0012\u0004\u0012\u00020d0D2\u0006\u0010Q\u001a\u00020#2\u0006\u00105\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0082@¢\u0006\u0004\be\u0010fJ\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020#0,2\u0006\u0010Q\u001a\u00020#H\u0002J\u000f\u0010h\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020\u0018H\u0002J\u0016\u0010k\u001a\u00020P2\u0006\u0010_\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010`R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020$0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00180\"X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010.\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0,0\"X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010/\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#000\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\bo\u0012\b\bp\u0012\u0004\b\u0003\u0010\u0000¨\u0006n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "hlsDownloader", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;", "playerRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "streamExtractor", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lkotlinx/coroutines/CoroutineScope;)V", "log", "Lco/touchlab/kermit/Logger;", "queries", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "ownerUserIdFlow", "Lkotlinx/coroutines/flow/Flow;", "", "vipOwnerUserIdFlow", "_downloadEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getDownloadEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "activeJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "downloadSemaphore", "Lkotlinx/coroutines/sync/Semaphore;", "queueClaimMutex", "Lkotlinx/coroutines/sync/Mutex;", "queueProcessorLock", "", "queueWorkerJobs", "", "retryCount", "failedServersByDownload", "downloadHeaders", "", "getAllDownloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getDownloadsByAnime", "animeId", "getActiveDownloads", "getCompletedDownloads", "canDownloadMore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEpisodeDownloaded", "episodeNumber", "language", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedDownloadPath", "getAvailableDiskSpaceBytes", "", "getTotalDownloadedBytes", "startDownload", "Lkotlin/Result;", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "startDownload-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDownload", "animeName", "animePoster", "episodeId", "queueDownload-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseDownload", "", "downloadId", "pauseDownload-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDownload", "resumeDownload-gIAlu-s", "deleteDownload", "deleteDownload-gIAlu-s", "refreshStreamUrl", "refreshStreamUrl-gIAlu-s", "isTracking", "startTracking", "stopTracking", "triggerQueueProcessing", "migrateLegacyCompletedDownloads", "ownerUserId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processQueue", "processQueuedDownload", "refreshStreamUrlInternal", "Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$RefreshedStream;", "refreshStreamUrlInternal-yxL6bBk", "(Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failedServersFor", "currentOwnerUserIdOrNull", "()Ljava/lang/Integer;", "requireCurrentOwnerUserId", "claimLegacyDownloadsForVerifiedPremium", "Companion", "RefreshedStream", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 10 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 11 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,732:1\n49#2:733\n51#2:737\n49#2:738\n51#2:742\n45#3:734\n49#3:736\n45#3:739\n49#3:741\n105#4:735\n105#4:740\n189#5:743\n189#5:744\n189#5:745\n189#5:746\n71#6,2:747\n73#6:758\n71#6,2:759\n73#6:770\n102#6,2:772\n104#6:783\n164#6,2:784\n166#6:795\n133#6,2:798\n135#6:809\n102#6,2:829\n104#6:840\n102#6,2:841\n104#6:852\n133#6,2:853\n135#6:864\n71#6,2:865\n73#6:876\n71#6,2:884\n73#6:895\n102#6,2:896\n104#6:907\n31#7,9:749\n31#7,9:761\n31#7,9:774\n31#7,9:786\n31#7,9:800\n31#7,9:831\n31#7,9:843\n31#7,9:855\n31#7,9:867\n31#7,9:886\n31#7,9:898\n2199#8:771\n2200#8:796\n1945#8,2:877\n2091#8,3:879\n1947#8:882\n1307#9:797\n1307#9:825\n1307#9:827\n1307#9:828\n1307#9:883\n81#10,3:810\n85#10,2:823\n117#11,10:813\n1#12:826\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n*L\n87#1:733\n87#1:737\n90#1:738\n90#1:742\n87#1:734\n87#1:736\n90#1:739\n90#1:741\n87#1:735\n90#1:740\n147#1:743\n155#1:744\n163#1:745\n171#1:746\n450#1:747,2\n450#1:758\n476#1:759,2\n476#1:770\n529#1:772,2\n529#1:783\n534#1:784,2\n534#1:795\n544#1:798,2\n544#1:809\n600#1:829,2\n600#1:840\n636#1:841,2\n636#1:852\n651#1:853,2\n651#1:864\n660#1:865,2\n660#1:876\n705#1:884,2\n705#1:895\n729#1:896,2\n729#1:907\n450#1:749,9\n476#1:761,9\n529#1:774,9\n534#1:786,9\n544#1:800,9\n600#1:831,9\n636#1:843,9\n651#1:855,9\n660#1:867,9\n705#1:886,9\n729#1:898,9\n513#1:771\n513#1:796\n689#1:877,2\n690#1:879,3\n689#1:882\n541#1:797\n559#1:825\n570#1:827\n586#1:828\n697#1:883\n547#1:810,3\n547#1:823,2\n548#1:813,10\n*E\n"})
public final class DesktopDownloadRepository implements DownloadRepository {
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
    private static final long MIN_FREE_SPACE_MB = 100;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$processQueue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$processQueue$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {746, 753, 553}, nl = {747, 754, 554}, i = {0, 0, 1, 1, 1, 1, 2, 2, 2}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0"}, n = {"$this$withPermit$iv", "ownerUserId", "$this$withPermit$iv", "$this$withLock_u24default$iv", "$completion$iv", "ownerUserId", "$this$withPermit$iv", "next", "ownerUserId"}, m = "processQueue", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
    static final class C02321 extends ContinuationImpl {
        int I$0;
        Semaphore L$0$5f790d9c;
        Object L$1;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C02321(Continuation<? super C02321> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopDownloadRepository.this.processQueue((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$processQueuedDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$processQueuedDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {574, 604, 628, 652, 658, 665}, nl = {579, 618, 635, 569, 667, 667}, i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"downloadId", "workerJob", "lastError", "initialEntity", "source", "entity", "attempt", "downloadId", "workerJob", "lastError", "initialEntity", "source", "entity", "attempt", "canStart", "downloadId", "workerJob", "lastError", "initialEntity", "source", "entity", "result", "completed", "attempt", "canStart", "downloadId", "workerJob", "lastError", "initialEntity", "entity", "attempt", "delayMs", "downloadId", "workerJob", "lastError", "initialEntity", "source", "friendly", "downloadId", "workerJob", "lastError", "e", "friendly"}, m = "processQueuedDownload", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
    static final class C02331 extends ContinuationImpl {
        Object L$0;
        Job L$1$5f790d9c;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int I$0;
        boolean Z$0;
        long J$0;
        /* synthetic */ Object result;
        int label;

        C02331(Continuation<? super C02331> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopDownloadRepository.access$processQueuedDownload(DesktopDownloadRepository.this, null, (Continuation) this);
        }
    }

    private DesktopDownloadRepository(KawaiiDatabase database, HlsDownloader hlsDownloader, PlayerRepository playerRepository, StreamExtractor streamExtractor, PremiumEntitlementAuthorizer premiumEntitlement, SessionManager sessionManager, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(hlsDownloader, "hlsDownloader");
        Intrinsics.checkNotNullParameter(playerRepository, "playerRepository");
        Intrinsics.checkNotNullParameter(streamExtractor, "streamExtractor");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.database = database;
        this.hlsDownloader = hlsDownloader;
        this.playerRepository = playerRepository;
        this.streamExtractor = streamExtractor;
        this.premiumEntitlement = premiumEntitlement;
        this.sessionManager = sessionManager;
        this.scope = scope;
        this.log = Logger.Companion.withTag("DesktopDownloadRepo");
        this.queries = this.database.getDownloadedEpisodeQueries();
        Flow $this$unsafeTransform$iv$iv = this.sessionManager.getSessionState();
        this.ownerUserIdFlow = FlowKt.distinctUntilChanged(new DesktopDownloadRepository$special$$inlined$map$1($this$unsafeTransform$iv$iv));
        Flow $this$unsafeTransform$iv$iv2 = this.sessionManager.getSessionState();
        this.vipOwnerUserIdFlow = FlowKt.distinctUntilChanged(new DesktopDownloadRepository$special$$inlined$map$2($this$unsafeTransform$iv$iv2));
        this._downloadEvents = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.downloadEvents = FlowKt.asSharedFlow(this._downloadEvents);
        this.activeJobs = new ConcurrentHashMap<>();
        this.downloadSemaphore = SemaphoreKt.Semaphore$default(2, 0, 2, (Object) null);
        this.queueClaimMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.queueProcessorLock = new Object();
        this.queueWorkerJobs = new LinkedHashSet();
        this.retryCount = new ConcurrentHashMap<>();
        this.failedServersByDownload = new ConcurrentHashMap<>();
        this.downloadHeaders = new ConcurrentHashMap<>();
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public static final /* synthetic */ Object access$processQueuedDownload(DesktopDownloadRepository $this, String downloadId, Continuation $completion) {
        return $this.processQueuedDownload(null, $completion);
    }

    public /* synthetic */ DesktopDownloadRepository(KawaiiDatabase kawaiiDatabase, HlsDownloader hlsDownloader, PlayerRepository playerRepository, StreamExtractor streamExtractor, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, SessionManager sessionManager, CoroutineScope coroutineScope, int i) {
        this(kawaiiDatabase, hlsDownloader, playerRepository, streamExtractor, premiumEntitlementAuthorizer, sessionManager, CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final SharedFlow<DownloadEvent> getDownloadEvents() {
        return this.downloadEvents;
    }

    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$Companion;", "", "<init>", "()V", "MAX_RETRY_ATTEMPTS", "", "RETRY_DELAYS_MS", "", "MIN_FREE_SPACE_MB", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion((byte) 0);
        RETRY_DELAYS_MS = new long[]{3000, 8000, 20000};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$RefreshedStream.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$RefreshedStream;", "", "streamUrl", "", "headers", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getStreamUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class RefreshedStream {
        private final String streamUrl;
        private final Map<String, String> headers;

        public final String component1() {
            return this.streamUrl;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        private static RefreshedStream copy(String streamUrl, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new RefreshedStream(streamUrl, headers);
        }

        public final String toString() {
            return "RefreshedStream(streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
        }

        public final int hashCode() {
            return (this.streamUrl.hashCode() * 31) + this.headers.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshedStream)) {
                return false;
            }
            RefreshedStream refreshedStream = (RefreshedStream) other;
            return Intrinsics.areEqual(this.streamUrl, refreshedStream.streamUrl) && Intrinsics.areEqual(this.headers, refreshedStream.headers);
        }

        public RefreshedStream(String streamUrl, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(map, "headers");
            this.streamUrl = streamUrl;
            this.headers = map;
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        private static /* synthetic */ RefreshedStream copy$default$59d2bd43(RefreshedStream refreshedStream, String str, Map map, int i) {
            if ((i & 1) != 0) {
                str = refreshedStream.streamUrl;
            }
            if ((i & 2) != 0) {
                map = refreshedStream.headers;
            }
            String str2 = str;
            Map map2 = map;
            Intrinsics.checkNotNullParameter(str2, "streamUrl");
            Intrinsics.checkNotNullParameter(map2, "headers");
            return new RefreshedStream(str2, map2);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {127}, nl = {141}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "ownerUserId", "authorized"})
        @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1$1", v = 2)
        static final class C00121 extends SuspendLambda implements Function3<Integer, Boolean, Continuation<? super Pair<? extends Integer, ? extends Boolean>>, Object> {
            private int label;
            private /* synthetic */ int I$0;
            private /* synthetic */ boolean Z$0;

            C00121(Continuation<? super C00121> continuation) {
                super(3, continuation);
            }

            private static Object invoke(int p1, boolean p2, Continuation<? super Pair<Integer, Boolean>> continuation) {
                C00121 c00121 = new C00121(continuation);
                c00121.I$0 = p1;
                c00121.Z$0 = p2;
                return c00121.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                int ownerUserId = this.I$0;
                boolean authorized = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return TuplesKt.to(Boxing.boxInt(ownerUserId), Boxing.boxBoolean(authorized));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                int iIntValue = ((Number) p1).intValue();
                boolean zBooleanValue = ((Boolean) p2).booleanValue();
                C00121 c00121 = new C00121((Continuation) p3);
                c00121.I$0 = iIntValue;
                c00121.Z$0 = zBooleanValue;
                return c00121.invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.combine(DesktopDownloadRepository.this.ownerUserIdFlow, DesktopDownloadRepository.this.premiumEntitlement.isPremium(), new C00121(null)).collect(new AnonymousClass2(DesktopDownloadRepository.this), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        @SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,732:1\n2199#2,2:733\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1$2\n*L\n129#1:733,2\n*E\n"})
        static final class AnonymousClass2<T> implements FlowCollector {
            private /* synthetic */ DesktopDownloadRepository this$0;

            AnonymousClass2(DesktopDownloadRepository $receiver) {
                this.this$0 = $receiver;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0026  */
            public final Object emit(Pair<Integer, Boolean> pair, Continuation<? super Unit> continuation) {
                DesktopDownloadRepository$1$2$emit$1 desktopDownloadRepository$1$2$emit$1;
                if (continuation instanceof DesktopDownloadRepository$1$2$emit$1) {
                    DesktopDownloadRepository$1$2$emit$1 desktopDownloadRepository$1$2$emit$2 = (DesktopDownloadRepository$1$2$emit$1) continuation;
                    desktopDownloadRepository$1$2$emit$1 = desktopDownloadRepository$1$2$emit$2;
                    if ((desktopDownloadRepository$1$2$emit$2.label & Integer.MIN_VALUE) != 0) {
                        desktopDownloadRepository$1$2$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        desktopDownloadRepository$1$2$emit$1 = new DesktopDownloadRepository$1$2$emit$1(this, continuation);
                    }
                } else {
                    desktopDownloadRepository$1$2$emit$1 = new DesktopDownloadRepository$1$2$emit$1(this, continuation);
                }
                Object obj = desktopDownloadRepository$1$2$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (desktopDownloadRepository$1$2$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        int iIntValue = ((Number) pair.component1()).intValue();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        Set setKeySet = this.this$0.activeJobs.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        List<String> list = CollectionsKt.toList(setKeySet);
                        DesktopDownloadRepository desktopDownloadRepository = this.this$0;
                        for (String str : list) {
                            DownloadedEpisodeQueries downloadedEpisodeQueries = desktopDownloadRepository.queries;
                            Intrinsics.checkNotNull(str);
                            DownloadedEpisodeEntity downloadedEpisodeEntity = (DownloadedEpisodeEntity) downloadedEpisodeQueries.selectByIdInternal(str).executeAsOneOrNull();
                            if (downloadedEpisodeEntity != null && downloadedEpisodeEntity.getOwner_user_id() != iIntValue) {
                                desktopDownloadRepository.queries.updateStatus(DownloadStatus.PAUSED.getValue(), str);
                                Job job = (Job) desktopDownloadRepository.activeJobs.remove(str);
                                if (job != null) {
                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                }
                            }
                        }
                        if (iIntValue > 0 && zBooleanValue && this.this$0.premiumEntitlement.hasValidEntitlement()) {
                            DesktopDownloadRepository desktopDownloadRepository2 = this.this$0;
                            DesktopDownloadRepository$1$2$emit$1 desktopDownloadRepository$1$2$emit$3 = desktopDownloadRepository$1$2$emit$1;
                            desktopDownloadRepository$1$2$emit$3.I$0 = iIntValue;
                            desktopDownloadRepository$1$2$emit$1.Z$0 = zBooleanValue;
                            desktopDownloadRepository$1$2$emit$1.label = 1;
                            if (DesktopDownloadRepository.access$claimLegacyDownloadsForVerifiedPremium(desktopDownloadRepository2, iIntValue, desktopDownloadRepository$1$2$emit$3) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                        }
                        return Unit.INSTANCE;
                    case 1:
                        boolean z = desktopDownloadRepository$1$2$emit$1.Z$0;
                        int i = desktopDownloadRepository$1$2$emit$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((Pair<Integer, Boolean>) value, (Continuation<? super Unit>) $completion);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getAllDownloads() {
        return FlowKt.transformLatest(this.vipOwnerUserIdFlow, new DesktopDownloadRepository$getAllDownloads$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getDownloadsByAnime(int animeId) {
        return FlowKt.transformLatest(this.vipOwnerUserIdFlow, new DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1(null, this, animeId));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getActiveDownloads() {
        return FlowKt.transformLatest(this.ownerUserIdFlow, new DesktopDownloadRepository$getActiveDownloads$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getCompletedDownloads() {
        return FlowKt.transformLatest(this.vipOwnerUserIdFlow, new DesktopDownloadRepository$getCompletedDownloads$$inlined$flatMapLatest$1(null, this));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$canDownloadMore$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$canDownloadMore$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$canDownloadMore$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Boolean> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Integer numCurrentOwnerUserIdOrNull = DesktopDownloadRepository.this.currentOwnerUserIdOrNull();
            if (numCurrentOwnerUserIdOrNull == null) {
                return Boxing.boxBoolean(false);
            }
            int ownerUserId = numCurrentOwnerUserIdOrNull.intValue();
            boolean canMore = ((Number) DesktopDownloadRepository.this.queries.countValid(ownerUserId).executeAsOne()).longValue() < 120;
            long freeSpaceMB = DesktopAppDirs.INSTANCE.getFreeDiskSpace() / 1048576;
            if (freeSpaceMB < DesktopDownloadRepository.MIN_FREE_SPACE_MB) {
                BuildersKt.launch$default(DesktopDownloadRepository.this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(DesktopDownloadRepository.this, freeSpaceMB, null), 3, (Object) null);
            }
            return Boxing.boxBoolean(canMore);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$canDownloadMore$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$canDownloadMore$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {189}, nl = {190}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$canDownloadMore$2$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ DesktopDownloadRepository this$0;
            private /* synthetic */ long $freeSpaceMB;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DesktopDownloadRepository $receiver, long $freeSpaceMB, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$freeSpaceMB = $freeSpaceMB;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$freeSpaceMB, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (this.this$0._downloadEvents.emit(new DownloadEvent.LowDiskSpace(this.$freeSpaceMB), (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object canDownloadMore(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$isEpisodeDownloaded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$isEpisodeDownloaded$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$isEpisodeDownloaded$2", v = 2)
    static final class C02312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ int $language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02312(int $animeId, int $episodeNumber, int $language, Continuation<? super C02312> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$language = $language;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new C02312(this.$animeId, this.$episodeNumber, this.$language, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Boolean> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (!DesktopDownloadRepository.this.sessionManager.isPremium()) {
                return Boxing.boxBoolean(false);
            }
            Integer numCurrentOwnerUserIdOrNull = DesktopDownloadRepository.this.currentOwnerUserIdOrNull();
            if (numCurrentOwnerUserIdOrNull == null) {
                return Boxing.boxBoolean(false);
            }
            int ownerUserId = numCurrentOwnerUserIdOrNull.intValue();
            return DesktopDownloadRepository.this.queries.isEpisodeDownloaded(this.$animeId, this.$episodeNumber, this.$language, ownerUserId).executeAsOne();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object isEpisodeDownloaded(int animeId, int episodeNumber, int language, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02312(animeId, episodeNumber, language, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getCompletedDownloadPath$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$getCompletedDownloadPath$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getCompletedDownloadPath$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$getCompletedDownloadPath$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,732:1\n1#2:733\n*E\n"})
    static final class C02292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ int $language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02292(int $animeId, int $episodeNumber, int $language, Continuation<? super C02292> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$language = $language;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new C02292(this.$animeId, this.$episodeNumber, this.$language, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super String> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String storedPath;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (!DesktopDownloadRepository.this.sessionManager.isPremium()) {
                return null;
            }
            Integer numCurrentOwnerUserIdOrNull = DesktopDownloadRepository.this.currentOwnerUserIdOrNull();
            if (numCurrentOwnerUserIdOrNull == null) {
                return null;
            }
            int ownerUserId = numCurrentOwnerUserIdOrNull.intValue();
            DownloadedEpisodeEntity entity = (DownloadedEpisodeEntity) DesktopDownloadRepository.this.queries.selectEpisode(this.$animeId, this.$episodeNumber, this.$language, ownerUserId).executeAsOneOrNull();
            if (entity == null || entity.getDownload_status() != DownloadStatus.COMPLETED.getValue() || (storedPath = entity.getLocal_path()) == null) {
                return null;
            }
            String str = StringsKt.endsWith(storedPath, ".mp4", true) ? storedPath : null;
            String it = str;
            if (str == null) {
                return null;
            }
            File file = new File(it);
            if (file.isFile() && file.length() > 0) {
                return it;
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object getCompletedDownloadPath(int animeId, int episodeNumber, int language, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02292(animeId, episodeNumber, language, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getAvailableDiskSpaceBytes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$getAvailableDiskSpaceBytes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getAvailableDiskSpaceBytes$2", v = 2)
    static final class C02282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        private int label;

        C02282(Continuation<? super C02282> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C02282(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Long> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return Boxing.boxLong(DesktopAppDirs.INSTANCE.getFreeDiskSpace());
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object getAvailableDiskSpaceBytes(Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02282(null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getTotalDownloadedBytes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$getTotalDownloadedBytes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getTotalDownloadedBytes$2", v = 2)
    static final class C02302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        private int label;

        C02302(Continuation<? super C02302> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new C02302(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Long> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Integer numCurrentOwnerUserIdOrNull = DesktopDownloadRepository.this.currentOwnerUserIdOrNull();
            if (numCurrentOwnerUserIdOrNull == null) {
                return Boxing.boxLong(0L);
            }
            int ownerUserId = numCurrentOwnerUserIdOrNull.intValue();
            return DesktopDownloadRepository.this.queries.totalDownloadedBytes(ownerUserId).executeAsOne();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object getTotalDownloadedBytes(Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02302(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: startDownload-gIAlu-s, reason: not valid java name */
    public final Object mo256startDownloadgIAlus(DownloadRequest request, Continuation<? super Result<String>> continuation) {
        DesktopDownloadRepository$startDownload$1 desktopDownloadRepository$startDownload$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$startDownload$1) {
            DesktopDownloadRepository$startDownload$1 desktopDownloadRepository$startDownload$2 = (DesktopDownloadRepository$startDownload$1) continuation;
            desktopDownloadRepository$startDownload$1 = desktopDownloadRepository$startDownload$2;
            if ((desktopDownloadRepository$startDownload$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$startDownload$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$startDownload$1 = new DesktopDownloadRepository$startDownload$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$startDownload$1 = new DesktopDownloadRepository$startDownload$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$startDownload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$startDownload$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$startDownload$2 desktopDownloadRepository$startDownload$3 = new DesktopDownloadRepository$startDownload$2(this, request, null);
                DesktopDownloadRepository$startDownload$1 desktopDownloadRepository$startDownload$4 = desktopDownloadRepository$startDownload$1;
                desktopDownloadRepository$startDownload$4.L$0 = SpillingKt.nullOutSpilledVariable(request);
                desktopDownloadRepository$startDownload$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$startDownload$3, desktopDownloadRepository$startDownload$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: queueDownload-bMdYcbs, reason: not valid java name */
    public final Object mo257queueDownloadbMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> continuation) {
        DesktopDownloadRepository$queueDownload$1 desktopDownloadRepository$queueDownload$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$queueDownload$1) {
            DesktopDownloadRepository$queueDownload$1 desktopDownloadRepository$queueDownload$2 = (DesktopDownloadRepository$queueDownload$1) continuation;
            desktopDownloadRepository$queueDownload$1 = desktopDownloadRepository$queueDownload$2;
            if ((desktopDownloadRepository$queueDownload$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$queueDownload$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$queueDownload$1 = new DesktopDownloadRepository$queueDownload$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$queueDownload$1 = new DesktopDownloadRepository$queueDownload$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$queueDownload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$queueDownload$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$queueDownload$2 desktopDownloadRepository$queueDownload$3 = new DesktopDownloadRepository$queueDownload$2(this, animeId, episodeNumber, language, animeName, animePoster, episodeId, null);
                DesktopDownloadRepository$queueDownload$1 desktopDownloadRepository$queueDownload$4 = desktopDownloadRepository$queueDownload$1;
                desktopDownloadRepository$queueDownload$4.L$0 = SpillingKt.nullOutSpilledVariable(animeName);
                desktopDownloadRepository$queueDownload$1.L$1 = SpillingKt.nullOutSpilledVariable(animePoster);
                desktopDownloadRepository$queueDownload$1.I$0 = animeId;
                desktopDownloadRepository$queueDownload$1.I$1 = episodeNumber;
                desktopDownloadRepository$queueDownload$1.I$2 = episodeId;
                desktopDownloadRepository$queueDownload$1.I$3 = language;
                desktopDownloadRepository$queueDownload$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$queueDownload$3, desktopDownloadRepository$queueDownload$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = desktopDownloadRepository$queueDownload$1.I$3;
                int i2 = desktopDownloadRepository$queueDownload$1.I$2;
                int i3 = desktopDownloadRepository$queueDownload$1.I$1;
                int i4 = desktopDownloadRepository$queueDownload$1.I$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: pauseDownload-gIAlu-s, reason: not valid java name */
    public final Object mo258pauseDownloadgIAlus(String downloadId, Continuation<? super Result<Unit>> continuation) {
        DesktopDownloadRepository$pauseDownload$1 desktopDownloadRepository$pauseDownload$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$pauseDownload$1) {
            DesktopDownloadRepository$pauseDownload$1 desktopDownloadRepository$pauseDownload$2 = (DesktopDownloadRepository$pauseDownload$1) continuation;
            desktopDownloadRepository$pauseDownload$1 = desktopDownloadRepository$pauseDownload$2;
            if ((desktopDownloadRepository$pauseDownload$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$pauseDownload$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$pauseDownload$1 = new DesktopDownloadRepository$pauseDownload$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$pauseDownload$1 = new DesktopDownloadRepository$pauseDownload$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$pauseDownload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$pauseDownload$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$pauseDownload$2 desktopDownloadRepository$pauseDownload$3 = new DesktopDownloadRepository$pauseDownload$2(this, downloadId, null);
                DesktopDownloadRepository$pauseDownload$1 desktopDownloadRepository$pauseDownload$4 = desktopDownloadRepository$pauseDownload$1;
                desktopDownloadRepository$pauseDownload$4.L$0 = SpillingKt.nullOutSpilledVariable(downloadId);
                desktopDownloadRepository$pauseDownload$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$pauseDownload$3, desktopDownloadRepository$pauseDownload$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: resumeDownload-gIAlu-s, reason: not valid java name */
    public final Object mo259resumeDownloadgIAlus(String downloadId, Continuation<? super Result<String>> continuation) {
        DesktopDownloadRepository$resumeDownload$1 desktopDownloadRepository$resumeDownload$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$resumeDownload$1) {
            DesktopDownloadRepository$resumeDownload$1 desktopDownloadRepository$resumeDownload$2 = (DesktopDownloadRepository$resumeDownload$1) continuation;
            desktopDownloadRepository$resumeDownload$1 = desktopDownloadRepository$resumeDownload$2;
            if ((desktopDownloadRepository$resumeDownload$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$resumeDownload$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$resumeDownload$1 = new DesktopDownloadRepository$resumeDownload$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$resumeDownload$1 = new DesktopDownloadRepository$resumeDownload$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$resumeDownload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$resumeDownload$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$resumeDownload$2 desktopDownloadRepository$resumeDownload$3 = new DesktopDownloadRepository$resumeDownload$2(this, downloadId, null);
                DesktopDownloadRepository$resumeDownload$1 desktopDownloadRepository$resumeDownload$4 = desktopDownloadRepository$resumeDownload$1;
                desktopDownloadRepository$resumeDownload$4.L$0 = SpillingKt.nullOutSpilledVariable(downloadId);
                desktopDownloadRepository$resumeDownload$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$resumeDownload$3, desktopDownloadRepository$resumeDownload$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: deleteDownload-gIAlu-s, reason: not valid java name */
    public final Object mo260deleteDownloadgIAlus(String downloadId, Continuation<? super Result<Unit>> continuation) {
        DesktopDownloadRepository$deleteDownload$1 desktopDownloadRepository$deleteDownload$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$deleteDownload$1) {
            DesktopDownloadRepository$deleteDownload$1 desktopDownloadRepository$deleteDownload$2 = (DesktopDownloadRepository$deleteDownload$1) continuation;
            desktopDownloadRepository$deleteDownload$1 = desktopDownloadRepository$deleteDownload$2;
            if ((desktopDownloadRepository$deleteDownload$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$deleteDownload$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$deleteDownload$1 = new DesktopDownloadRepository$deleteDownload$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$deleteDownload$1 = new DesktopDownloadRepository$deleteDownload$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$deleteDownload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$deleteDownload$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$deleteDownload$2 desktopDownloadRepository$deleteDownload$3 = new DesktopDownloadRepository$deleteDownload$2(this, downloadId, null);
                DesktopDownloadRepository$deleteDownload$1 desktopDownloadRepository$deleteDownload$4 = desktopDownloadRepository$deleteDownload$1;
                desktopDownloadRepository$deleteDownload$4.L$0 = SpillingKt.nullOutSpilledVariable(downloadId);
                desktopDownloadRepository$deleteDownload$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$deleteDownload$3, desktopDownloadRepository$deleteDownload$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: refreshStreamUrl-gIAlu-s, reason: not valid java name */
    public final Object mo261refreshStreamUrlgIAlus(String downloadId, Continuation<? super Result<String>> continuation) {
        DesktopDownloadRepository$refreshStreamUrl$1 desktopDownloadRepository$refreshStreamUrl$1;
        Object objWithContext;
        if (continuation instanceof DesktopDownloadRepository$refreshStreamUrl$1) {
            DesktopDownloadRepository$refreshStreamUrl$1 desktopDownloadRepository$refreshStreamUrl$2 = (DesktopDownloadRepository$refreshStreamUrl$1) continuation;
            desktopDownloadRepository$refreshStreamUrl$1 = desktopDownloadRepository$refreshStreamUrl$2;
            if ((desktopDownloadRepository$refreshStreamUrl$2.label & Integer.MIN_VALUE) != 0) {
                desktopDownloadRepository$refreshStreamUrl$1.label -= Integer.MIN_VALUE;
            } else {
                desktopDownloadRepository$refreshStreamUrl$1 = new DesktopDownloadRepository$refreshStreamUrl$1(this, continuation);
            }
        } else {
            desktopDownloadRepository$refreshStreamUrl$1 = new DesktopDownloadRepository$refreshStreamUrl$1(this, continuation);
        }
        Object $result = desktopDownloadRepository$refreshStreamUrl$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (desktopDownloadRepository$refreshStreamUrl$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                DesktopDownloadRepository$refreshStreamUrl$2 desktopDownloadRepository$refreshStreamUrl$3 = new DesktopDownloadRepository$refreshStreamUrl$2(this, null, null);
                DesktopDownloadRepository$refreshStreamUrl$1 desktopDownloadRepository$refreshStreamUrl$4 = desktopDownloadRepository$refreshStreamUrl$1;
                desktopDownloadRepository$refreshStreamUrl$4.L$0 = SpillingKt.nullOutSpilledVariable((Object) null);
                desktopDownloadRepository$refreshStreamUrl$1.label = 1;
                objWithContext = BuildersKt.withContext(io, desktopDownloadRepository$refreshStreamUrl$3, desktopDownloadRepository$refreshStreamUrl$4);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final void startTracking() {
        if (this.isTracking) {
            return;
        }
        this.isTracking = true;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02342(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$startTracking$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopDownloadRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$startTracking$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopDownloadRepository.kt", l = {455, 456}, nl = {456, 457}, i = {0, 1}, s = {"I$0", "I$0"}, n = {"ownerUserId", "ownerUserId"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$startTracking$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$startTracking$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,732:1\n71#2,2:733\n73#2:744\n31#3,9:735\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$startTracking$2\n*L\n467#1:733,2\n467#1:744\n467#1:735,9\n*E\n"})
    static final class C02342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int I$0;
        private int label;

        C02342(Continuation<? super C02342> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopDownloadRepository.this.new C02342(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x007e  */
        /* JADX WARN: Code duplicated, block: B:22:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x011e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x009f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x009f A[SYNTHETIC] */
        public final Object invokeSuspend(Object $result) {
            int ownerUserId;
            int startSeg;
            BaseLogger this_$iv$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Integer numCurrentOwnerUserIdOrNull = DesktopDownloadRepository.this.currentOwnerUserIdOrNull();
                    if (numCurrentOwnerUserIdOrNull == null) {
                        return Unit.INSTANCE;
                    }
                    ownerUserId = numCurrentOwnerUserIdOrNull.intValue();
                    this.I$0 = ownerUserId;
                    this.label = 1;
                    if (DesktopDownloadRepository.access$claimLegacyDownloadsForVerifiedPremium(DesktopDownloadRepository.this, ownerUserId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.I$0 = ownerUserId;
                    this.label = 2;
                    if (DesktopDownloadRepository.access$migrateLegacyCompletedDownloads(DesktopDownloadRepository.this, ownerUserId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    for (DownloadedEpisodeEntity entity : DesktopDownloadRepository.this.queries.selectActive(ownerUserId).executeAsList()) {
                        if (!DesktopDownloadRepository.this.activeJobs.containsKey(entity.getId())) {
                            if (entity.getDownload_status() != DownloadStatus.QUEUED.getValue()) {
                                DesktopDownloadRepository.this.queries.markQueued(entity.getId());
                            }
                            HlsDownloader unused = DesktopDownloadRepository.this.hlsDownloader;
                            startSeg = HlsDownloader.countDownloadedSegments(entity.getId());
                            BaseLogger baseLogger = DesktopDownloadRepository.this.log;
                            baseLogger.getTag();
                            this_$iv$iv = baseLogger;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str = "Recovering queued download: " + entity.getId() + " from segment " + startSeg;
                            }
                        }
                    }
                    DesktopDownloadRepository.access$triggerQueueProcessing(DesktopDownloadRepository.this);
                    return Unit.INSTANCE;
                case 1:
                    ownerUserId = this.I$0;
                    ResultKt.throwOnFailure($result);
                    this.I$0 = ownerUserId;
                    this.label = 2;
                    if (DesktopDownloadRepository.access$migrateLegacyCompletedDownloads(DesktopDownloadRepository.this, ownerUserId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    while (r0.hasNext()) {
                        if (!DesktopDownloadRepository.this.activeJobs.containsKey(entity.getId())) {
                            if (entity.getDownload_status() != DownloadStatus.QUEUED.getValue()) {
                                DesktopDownloadRepository.this.queries.markQueued(entity.getId());
                            }
                            HlsDownloader unused2 = DesktopDownloadRepository.this.hlsDownloader;
                            startSeg = HlsDownloader.countDownloadedSegments(entity.getId());
                            BaseLogger baseLogger2 = DesktopDownloadRepository.this.log;
                            baseLogger2.getTag();
                            this_$iv$iv = baseLogger2;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str2 = "Recovering queued download: " + entity.getId() + " from segment " + startSeg;
                            }
                        }
                    }
                    DesktopDownloadRepository.access$triggerQueueProcessing(DesktopDownloadRepository.this);
                    return Unit.INSTANCE;
                case 2:
                    ownerUserId = this.I$0;
                    ResultKt.throwOnFailure($result);
                    while (r0.hasNext()) {
                        if (!DesktopDownloadRepository.this.activeJobs.containsKey(entity.getId())) {
                            if (entity.getDownload_status() != DownloadStatus.QUEUED.getValue()) {
                                DesktopDownloadRepository.this.queries.markQueued(entity.getId());
                            }
                            HlsDownloader unused3 = DesktopDownloadRepository.this.hlsDownloader;
                            startSeg = HlsDownloader.countDownloadedSegments(entity.getId());
                            BaseLogger baseLogger3 = DesktopDownloadRepository.this.log;
                            baseLogger3.getTag();
                            this_$iv$iv = baseLogger3;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str3 = "Recovering queued download: " + entity.getId() + " from segment " + startSeg;
                            }
                        }
                    }
                    DesktopDownloadRepository.access$triggerQueueProcessing(DesktopDownloadRepository.this);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final void stopTracking() {
        this.isTracking = false;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
    }

    private final void triggerQueueProcessing() {
        if (currentOwnerUserIdOrNull() == null || !this.premiumEntitlement.hasValidEntitlement()) {
            return;
        }
        synchronized (this.queueProcessorLock) {
            CollectionsKt.removeAll(this.queueWorkerJobs, DesktopDownloadRepository::triggerQueueProcessing$lambda$0$0);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(2 - this.queueWorkerJobs.size(), 0);
            for (int i = 0; i < iCoerceAtLeast; i++) {
                Job worker = BuildersKt.launch$default(this.scope, (CoroutineContext) null, CoroutineStart.LAZY, new DesktopDownloadRepository$triggerQueueProcessing$1$2$worker$1(this, null), 1, (Object) null);
                this.queueWorkerJobs.add(worker);
                worker.invokeOnCompletion((v2) -> {
                    return triggerQueueProcessing$lambda$0$1$0(r1, r2, v2);
                });
                worker.start();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private static final boolean triggerQueueProcessing$lambda$0$0(Job it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isActive();
    }

    private static final Unit triggerQueueProcessing$lambda$0$1$0(DesktopDownloadRepository this$0, Job $worker, Throwable it) {
        synchronized (this$0.queueProcessorLock) {
            this$0.queueWorkerJobs.remove($worker);
        }
        BuildersKt.launch$default(this$0.scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopDownloadRepository$triggerQueueProcessing$1$2$1$2(this$0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final Object migrateLegacyCompletedDownloads$7899b44e$3eae8501(int ownerUserId) {
        for (DownloadedEpisodeEntity entity : this.queries.selectCompleted(ownerUserId).executeAsList()) {
            String storedPath = entity.getLocal_path();
            if (storedPath != null && StringsKt.endsWith(storedPath, ".ts", true)) {
                File legacyTs = new File(storedPath);
                if (!legacyTs.isFile() || legacyTs.length() <= 0) {
                    this.queries.markFailed("El archivo descargado ya no existe", entity.getId());
                } else {
                    Object objM57migrateLegacyTsgIAlus = this.hlsDownloader.m57migrateLegacyTsgIAlus(entity.getId(), legacyTs);
                    if (Result.isSuccess-impl(objM57migrateLegacyTsgIAlus)) {
                        File mp4 = (File) objM57migrateLegacyTsgIAlus;
                        DownloadedEpisodeQueries downloadedEpisodeQueries = this.queries;
                        String absolutePath = mp4.getAbsolutePath();
                        long length = mp4.length();
                        String completed_at = entity.getCompleted_at();
                        if (completed_at == null) {
                            completed_at = TimeProviderKt.getUtcNow();
                        }
                        downloadedEpisodeQueries.markCompleted(absolutePath, length, completed_at, entity.getId());
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str = "Migrated legacy download to MP4: " + entity.getId();
                        }
                    }
                    Throwable th = Result.exceptionOrNull-impl(objM57migrateLegacyTsgIAlus);
                    if (th != null) {
                        String friendly = TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(th.getMessage());
                        this.queries.markFailed(friendly, entity.getId());
                        BaseLogger baseLogger2 = this.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                            String str2 = "Legacy TS migration failed: " + entity.getId();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0072  */
    /* JADX WARN: Code duplicated, block: B:15:0x007a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:29:0x0135  */
    /* JADX WARN: Code duplicated, block: B:35:0x0170 A[Catch: all -> 0x019b, all -> 0x0215, TryCatch #1 {all -> 0x019b, blocks: (B:33:0x015e, B:35:0x0170), top: B:63:0x015e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x018d  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ac A[Catch: all -> 0x0215, TRY_LEAVE, TryCatch #0 {all -> 0x0215, blocks: (B:27:0x00fc, B:33:0x015e, B:35:0x0170, B:38:0x0192, B:44:0x01ac, B:47:0x01b8, B:53:0x0208, B:40:0x019c, B:41:0x01a4, B:32:0x0159, B:52:0x0203), top: B:62:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b8 A[Catch: all -> 0x0215, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0215, blocks: (B:27:0x00fc, B:33:0x015e, B:35:0x0170, B:38:0x0192, B:44:0x01ac, B:47:0x01b8, B:53:0x0208, B:40:0x019c, B:41:0x01a4, B:32:0x0159, B:52:0x0203), top: B:62:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x020d -> B:11:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processQueue(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository.processQueue(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:106:0x0430 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0479 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0587 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x05a0 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_ENTER, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x05af A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b6 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_ENTER, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c9 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x023e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:81:0x0298  */
    /* JADX WARN: Code duplicated, block: B:82:0x029d A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02aa A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02bf A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ea A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02fc A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TRY_ENTER, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0343 A[Catch: CancellationException -> 0x07cc, Exception -> 0x0804, all -> 0x08b7, TryCatch #3 {CancellationException -> 0x07cc, Exception -> 0x0804, blocks: (B:15:0x00ad, B:17:0x00c0, B:20:0x00d2, B:25:0x00eb, B:23:0x00e5, B:28:0x00fd, B:30:0x0108, B:35:0x0121, B:37:0x0132, B:49:0x0158, B:51:0x0172, B:52:0x0175, B:57:0x0187, B:59:0x01a4, B:62:0x01b6, B:67:0x01cf, B:65:0x01c9, B:72:0x01e6, B:79:0x028d, B:86:0x02b5, B:82:0x029d, B:84:0x02aa, B:85:0x02b1, B:89:0x02bf, B:91:0x02ea, B:94:0x02fc, B:96:0x0343, B:97:0x0357, B:104:0x040c, B:105:0x0418, B:106:0x0430, B:108:0x0479, B:114:0x0553, B:116:0x055b, B:118:0x0587, B:119:0x058e, B:122:0x05a0, B:123:0x05af, B:124:0x05b6, B:125:0x05b7, B:127:0x05cb, B:129:0x05d6, B:138:0x05fb, B:141:0x0618, B:143:0x0670, B:144:0x0681, B:150:0x0712, B:151:0x0718, B:78:0x0280, B:103:0x0405, B:113:0x054e, B:149:0x070d, B:156:0x07ba), top: B:181:0x0042, outer: #1 }] */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0837: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('lastError' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:166:0x0805 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int, java.lang.Exception] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0712 -> B:55:0x0181). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object processQueuedDownload(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 2260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository.processQueuedDownload(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean processQueuedDownload$lambda$3(Job $workerJob, DesktopDownloadRepository this$0, String $downloadId, TransactionWithReturn $this$transactionWithResult) {
        Intrinsics.checkNotNullParameter($this$transactionWithResult, "$this$transactionWithResult");
        JobKt.ensureActive($workerJob);
        DownloadedEpisodeEntity current = (DownloadedEpisodeEntity) this$0.queries.selectByIdInternal($downloadId).executeAsOneOrNull();
        if (current != null) {
            int owner_user_id = current.getOwner_user_id();
            Integer numCurrentOwnerUserIdOrNull = this$0.currentOwnerUserIdOrNull();
            if (numCurrentOwnerUserIdOrNull == null || owner_user_id != numCurrentOwnerUserIdOrNull.intValue() || !CollectionsKt.listOf(new Integer[]{Integer.valueOf(DownloadStatus.PENDING.getValue()), Integer.valueOf(DownloadStatus.DOWNLOADING.getValue())}).contains(Integer.valueOf(current.getDownload_status()))) {
                return false;
            }
            this$0.queries.markDownloading($downloadId);
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries, long] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final Unit processQueuedDownload$lambda$5(DesktopDownloadRepository this$0, String $downloadId, int downloaded, int total, long bytes) {
        ?? r0 = this$0.queries;
        r0.updateProgress(((double) downloaded) / ((double) RangesKt.coerceAtLeast(total, 1)), r0, bytes, $downloadId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x026b  */
    /* JADX WARN: Code duplicated, block: B:64:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0332  */
    /* JADX WARN: Code duplicated, block: B:69:0x0365  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0365 -> B:55:0x01e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: refreshStreamUrlInternal-yxL6bBk, reason: not valid java name */
    public final java.lang.Object m262refreshStreamUrlInternalyxL6bBk(java.lang.String r7, int r8, int r9, int r10, kotlin.coroutines.Continuation<? super kotlin.Result<com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository.RefreshedStream>> r11) {
        /*
            Method dump skipped, instruction units count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository.m262refreshStreamUrlInternalyxL6bBk(java.lang.String, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> failedServersFor(String downloadId) {
        ConcurrentHashMap<String, Set<String>> concurrentHashMap = this.failedServersByDownload;
        Function1 function1 = DesktopDownloadRepository::failedServersFor$lambda$0;
        Set<String> setComputeIfAbsent = concurrentHashMap.computeIfAbsent(downloadId, (v1) -> {
            return failedServersFor$lambda$1(r2, v1);
        });
        Intrinsics.checkNotNullExpressionValue(setComputeIfAbsent, "computeIfAbsent(...)");
        return setComputeIfAbsent;
    }

    private static final Set failedServersFor$lambda$1(Function1 $tmp0, Object p0) {
        return (Set) $tmp0.invoke(p0);
    }

    private static final Set failedServersFor$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConcurrentHashMap.newKeySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer currentOwnerUserIdOrNull() {
        User currentUser = this.sessionManager.getCurrentUser();
        if (currentUser == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(currentUser.getId());
        if (numValueOf.intValue() > 0) {
            return numValueOf;
        }
        return null;
    }

    private final int requireCurrentOwnerUserId() {
        Integer numCurrentOwnerUserIdOrNull = currentOwnerUserIdOrNull();
        if (numCurrentOwnerUserIdOrNull != null) {
            return numCurrentOwnerUserIdOrNull.intValue();
        }
        throw new IllegalStateException("Debes iniciar sesión");
    }

    private final Object claimLegacyDownloadsForVerifiedPremium$7899b44e$3eae8501(int ownerUserId) {
        if (ownerUserId <= 0 || ((Number) this.queries.countUnowned().executeAsOne()).longValue() == 0) {
            return Unit.INSTANCE;
        }
        if (!this.premiumEntitlement.hasValidEntitlement()) {
            return Unit.INSTANCE;
        }
        this.queries.claimLegacyDownloads(ownerUserId);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "Descargas legacy asociadas de forma segura al usuario " + ownerUserId;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$requireCurrentOwnerUserId(DesktopDownloadRepository $this) {
        Integer numCurrentOwnerUserIdOrNull = $this.currentOwnerUserIdOrNull();
        if (numCurrentOwnerUserIdOrNull != null) {
            return numCurrentOwnerUserIdOrNull.intValue();
        }
        throw new IllegalStateException("Debes iniciar sesión");
    }

    public static final /* synthetic */ void access$triggerQueueProcessing(DesktopDownloadRepository $this) {
        if ($this.currentOwnerUserIdOrNull() == null || !$this.premiumEntitlement.hasValidEntitlement()) {
            return;
        }
        synchronized ($this.queueProcessorLock) {
            CollectionsKt.removeAll($this.queueWorkerJobs, DesktopDownloadRepository::triggerQueueProcessing$lambda$0$0);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(2 - $this.queueWorkerJobs.size(), 0);
            for (int i = 0; i < iCoerceAtLeast; i++) {
                Job jobLaunch$default = BuildersKt.launch$default($this.scope, (CoroutineContext) null, CoroutineStart.LAZY, new DesktopDownloadRepository$triggerQueueProcessing$1$2$worker$1($this, null), 1, (Object) null);
                $this.queueWorkerJobs.add(jobLaunch$default);
                jobLaunch$default.invokeOnCompletion((v2) -> {
                    return triggerQueueProcessing$lambda$0$1$0(r1, r2, v2);
                });
                jobLaunch$default.start();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ Object access$claimLegacyDownloadsForVerifiedPremium(DesktopDownloadRepository $this, int ownerUserId, Continuation $completion) {
        if (ownerUserId <= 0 || ((Number) $this.queries.countUnowned().executeAsOne()).longValue() == 0) {
            return Unit.INSTANCE;
        }
        if ($this.premiumEntitlement.hasValidEntitlement()) {
            $this.queries.claimLegacyDownloads(ownerUserId);
            BaseLogger baseLogger = $this.log;
            baseLogger.getTag();
            BaseLogger baseLogger2 = baseLogger;
            if (baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                String str = "Descargas legacy asociadas de forma segura al usuario " + ownerUserId;
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$migrateLegacyCompletedDownloads(DesktopDownloadRepository $this, int ownerUserId, Continuation $completion) {
        for (DownloadedEpisodeEntity downloadedEpisodeEntity : $this.queries.selectCompleted(ownerUserId).executeAsList()) {
            String local_path = downloadedEpisodeEntity.getLocal_path();
            if (local_path != null && StringsKt.endsWith(local_path, ".ts", true)) {
                File file = new File(local_path);
                if (!file.isFile() || file.length() <= 0) {
                    $this.queries.markFailed("El archivo descargado ya no existe", downloadedEpisodeEntity.getId());
                } else {
                    Object objM57migrateLegacyTsgIAlus = $this.hlsDownloader.m57migrateLegacyTsgIAlus(downloadedEpisodeEntity.getId(), file);
                    if (Result.isSuccess-impl(objM57migrateLegacyTsgIAlus)) {
                        File file2 = (File) objM57migrateLegacyTsgIAlus;
                        DownloadedEpisodeQueries downloadedEpisodeQueries = $this.queries;
                        String absolutePath = file2.getAbsolutePath();
                        long length = file2.length();
                        String completed_at = downloadedEpisodeEntity.getCompleted_at();
                        if (completed_at == null) {
                            completed_at = TimeProviderKt.getUtcNow();
                        }
                        downloadedEpisodeQueries.markCompleted(absolutePath, length, completed_at, downloadedEpisodeEntity.getId());
                        BaseLogger baseLogger = $this.log;
                        baseLogger.getTag();
                        BaseLogger baseLogger2 = baseLogger;
                        if (baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str = "Migrated legacy download to MP4: " + downloadedEpisodeEntity.getId();
                        }
                    }
                    Throwable th = Result.exceptionOrNull-impl(objM57migrateLegacyTsgIAlus);
                    if (th != null) {
                        $this.queries.markFailed(TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(th.getMessage()), downloadedEpisodeEntity.getId());
                        BaseLogger baseLogger3 = $this.log;
                        baseLogger3.getTag();
                        BaseLogger baseLogger4 = baseLogger3;
                        if (baseLogger4.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                            String str2 = "Legacy TS migration failed: " + downloadedEpisodeEntity.getId();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
