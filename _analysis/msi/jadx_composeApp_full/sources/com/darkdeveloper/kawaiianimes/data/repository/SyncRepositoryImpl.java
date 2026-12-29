package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.mappers.DtoMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.CatalogSyncCursorDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxIdAtUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxUpdatedAt;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncCursors;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncStep;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: SyncRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"H\u0096@¢\u0006\u0004\b$\u0010%J\u000e\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020'H\u0096@¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "animeRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "episodeRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "playerRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;)V", "log", "Lco/touchlab/kermit/Logger;", "_syncState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "observeSyncState", "Lkotlinx/coroutines/flow/Flow;", "performIncrementalSync", "Lkotlin/Result;", "", "performIncrementalSync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCatalogPage", "response", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performBulkSync", "onProgress", "Lkotlin/Function1;", "", "performBulkSync-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCursors", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "saveCursors", "cursors", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSyncRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n117#2,7:190\n125#2,2:221\n102#3,2:197\n104#3:208\n164#3,2:209\n166#3:220\n71#3,2:240\n73#3:251\n31#4,9:199\n31#4,9:211\n31#4,9:242\n1745#5:223\n1820#5,3:224\n1745#5:227\n1820#5,3:228\n1745#5:231\n1820#5,3:232\n1745#5:235\n1820#5,3:236\n1745#5:252\n1820#5,3:253\n1745#5:256\n1820#5,3:257\n1745#5:260\n1820#5,3:261\n1745#5:264\n1820#5,3:265\n1#6:239\n*S KotlinDebug\n*F\n+ 1 SyncRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl\n*L\n39#1:190,7\n39#1:221,2\n83#1:197,2\n83#1:208\n91#1:209,2\n91#1:220\n133#1:240,2\n133#1:251\n83#1:199,9\n91#1:211,9\n133#1:242,9\n100#1:223\n100#1:224,3\n104#1:227\n104#1:228,3\n108#1:231\n108#1:232,3\n113#1:235\n113#1:236,3\n137#1:252\n137#1:253,3\n138#1:256\n138#1:257,3\n139#1:260\n139#1:261,3\n142#1:264\n142#1:265,3\n*E\n"})
public final class SyncRepositoryImpl implements SyncRepository {
    private final KawaiiApiService apiService;
    private final AnimeRepository animeRepo;
    private final EpisodeRepository episodeRepo;
    private final PlayerRepository playerRepo;
    private final KawaiiDatabase database;
    private final Logger log;
    private final MutableStateFlow<SyncState> _syncState;
    private final Mutex syncMutex;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl$saveCatalogPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: SyncRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl$saveCatalogPage$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SyncRepositoryImpl.kt", l = {100, 104, 108, 113}, nl = {102, 106, 112, 115}, i = {0, 1, 2, 3}, s = {"L$0", "L$0", "L$0", "L$0"}, n = {"response", "response", "response", "response"}, m = "saveCatalogPage", c = "com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SyncRepositoryImpl.access$saveCatalogPage(SyncRepositoryImpl.this, null, (Continuation) this);
        }
    }

    public SyncRepositoryImpl(KawaiiApiService apiService, AnimeRepository animeRepo, EpisodeRepository episodeRepo, PlayerRepository playerRepo, KawaiiDatabase database) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        Intrinsics.checkNotNullParameter(animeRepo, "animeRepo");
        Intrinsics.checkNotNullParameter(episodeRepo, "episodeRepo");
        Intrinsics.checkNotNullParameter(playerRepo, "playerRepo");
        Intrinsics.checkNotNullParameter(database, "database");
        this.apiService = apiService;
        this.animeRepo = animeRepo;
        this.episodeRepo = episodeRepo;
        this.playerRepo = playerRepo;
        this.database = database;
        this.log = Logger.Companion.withTag("SyncRepository");
        this._syncState = StateFlowKt.MutableStateFlow(SyncState.Idle.INSTANCE);
        this.syncMutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    public static final /* synthetic */ Object access$saveCatalogPage(SyncRepositoryImpl $this, SyncResponseDto response, Continuation $completion) {
        return $this.saveCatalogPage(null, $completion);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository
    public final Flow<SyncState> observeSyncState() {
        return FlowKt.asStateFlow(this._syncState);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:26:0x0176  */
    /* JADX WARN: Code duplicated, block: B:32:0x01b1 A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x024c A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0331  */
    /* JADX WARN: Code duplicated, block: B:60:0x0335  */
    /* JADX WARN: Code duplicated, block: B:62:0x0339 A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0349  */
    /* JADX WARN: Code duplicated, block: B:65:0x034d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0351 A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0361  */
    /* JADX WARN: Code duplicated, block: B:70:0x0365  */
    /* JADX WARN: Code duplicated, block: B:72:0x0369  */
    /* JADX WARN: Code duplicated, block: B:73:0x036d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0384  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:81:0x0388 A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0399  */
    /* JADX WARN: Code duplicated, block: B:86:0x03cb A[Catch: CancellationException -> 0x0402, Exception -> 0x0413, all -> 0x0480, TryCatch #1 {CancellationException -> 0x0402, blocks: (B:15:0x009c, B:22:0x00d8, B:23:0x00f3, B:30:0x01a5, B:32:0x01b1, B:34:0x01b9, B:35:0x01c9, B:36:0x01ca, B:42:0x0236, B:44:0x024c, B:46:0x0254, B:48:0x025f, B:55:0x02de, B:57:0x031f, B:62:0x0339, B:67:0x0351, B:76:0x0374, B:81:0x0388, B:82:0x0398, B:56:0x02e4, B:84:0x039f, B:86:0x03cb, B:87:0x03d5, B:21:0x00d1, B:29:0x019e, B:41:0x0231, B:54:0x02d7), top: B:105:0x0042, outer: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0399 -> B:23:0x00f3). Please report as a decompilation issue!!! */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository
    /* JADX INFO: renamed from: performIncrementalSync-IoAF18A, reason: not valid java name */
    public final Object mo281performIncrementalSyncIoAF18A(Continuation<? super Result<Unit>> continuation) {
        SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$1;
        Object obj;
        SyncResponseDto response;
        Set requestedCursors;
        Ref.IntRef pagesSaved;
        Object cursors$72b156b5$6dd89667;
        SyncCursors cursors;
        Object objSync;
        Object cursors$72b156b5$6dd89668;
        SyncCursors syncCursors;
        SyncCursors nextCursors;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        BaseLogger this_$iv$iv;
        SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$2;
        if (continuation instanceof SyncRepositoryImpl$performIncrementalSync$1) {
            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$3 = (SyncRepositoryImpl$performIncrementalSync$1) continuation;
            syncRepositoryImpl$performIncrementalSync$1 = syncRepositoryImpl$performIncrementalSync$3;
            if ((syncRepositoryImpl$performIncrementalSync$3.label & Integer.MIN_VALUE) != 0) {
                syncRepositoryImpl$performIncrementalSync$1.label -= Integer.MIN_VALUE;
            } else {
                syncRepositoryImpl$performIncrementalSync$1 = new SyncRepositoryImpl$performIncrementalSync$1(this, continuation);
            }
        } else {
            syncRepositoryImpl$performIncrementalSync$1 = new SyncRepositoryImpl$performIncrementalSync$1(this, continuation);
        }
        Object $result = syncRepositoryImpl$performIncrementalSync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (syncRepositoryImpl$performIncrementalSync$1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            Continuation<? super Result<Unit>> continuation2 = this.syncMutex;
                            continuation = continuation2;
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$4 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$4.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.label = 1;
                            if (continuation2.lock((Object) null, syncRepositoryImpl$performIncrementalSync$4) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Connecting));
                            syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.label = 2;
                            cursors$72b156b5$6dd89668 = getCursors$72b156b5$6dd89667();
                            if (cursors$72b156b5$6dd89668 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            cursors = (SyncCursors) cursors$72b156b5$6dd89668;
                            requestedCursors = SetsKt.mutableSetOf(new SyncCursors[]{cursors});
                            pagesSaved = new Ref.IntRef();
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.FetchingCatalog));
                            KawaiiApiService kawaiiApiService = this.apiService;
                            int lastEpisodeId = cursors.getLastEpisodeId();
                            String lastEpisodeUpdatedAt = cursors.getLastEpisodeUpdatedAt();
                            String lastAnimeUpdatedAt = cursors.getLastAnimeUpdatedAt();
                            String lastPlayerUpdatedAt = cursors.getLastPlayerUpdatedAt();
                            int lastAnimeId = cursors.getLastAnimeId();
                            int lastPlayerId = cursors.getLastPlayerId();
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$5 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$5.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = null;
                            syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = null;
                            syncRepositoryImpl$performIncrementalSync$1.label = 3;
                            objSync = kawaiiApiService.sync(lastEpisodeId, lastAnimeUpdatedAt, lastPlayerUpdatedAt, lastAnimeId, lastPlayerId, lastEpisodeUpdatedAt, syncRepositoryImpl$performIncrementalSync$5);
                            if (objSync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0 && !response.getPlaybackVerified()) {
                                throw new IllegalStateException("No se pudo verificar la siguiente página del catálogo".toString());
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified() || !response.getHasMore()) {
                                BaseLogger baseLogger = this.log;
                                baseLogger.getTag();
                                this_$iv$iv = baseLogger;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                                }
                                this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                                this._syncState.setValue(SyncState.Idle.INSTANCE);
                                Result.Companion companion = Result.Companion;
                                obj = Result.constructor-impl(Unit.INSTANCE);
                                Object obj2 = obj;
                                continuation.unlock((Object) null);
                                return obj2;
                            }
                            CatalogSyncCursorDto cursor = response.getCursor();
                            if (cursor == null) {
                                syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c = continuation;
                                syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                                syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                                syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                                syncRepositoryImpl$performIncrementalSync$1.L$4 = SpillingKt.nullOutSpilledVariable(cursor);
                                syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = response;
                                syncRepositoryImpl$performIncrementalSync$1.label = 5;
                                cursors$72b156b5$6dd89667 = getCursors$72b156b5$6dd89667();
                                if (cursors$72b156b5$6dd89667 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                syncCursors = (SyncCursors) cursors$72b156b5$6dd89667;
                            } else {
                                syncCursors = new SyncCursors(cursor.getLastEpisodeId(), cursor.getLastAnimeUpdatedAt(), cursor.getLastAnimeId(), cursor.getLastPlayerUpdatedAt(), cursor.getLastPlayerId(), cursor.getLastEpisodeUpdatedAt());
                            }
                            nextCursors = syncCursors;
                            if (response.getAnimes().isEmpty()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                z2 = true;
                            } else {
                                if (response.getEpisodes().isEmpty()) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    z2 = true;
                                } else {
                                    if (response.getPlayers().isEmpty()) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                            if (z2 || !requestedCursors.add(nextCursors)) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                throw new IllegalStateException("La sincronización del catálogo no avanzó".toString());
                            }
                            cursors = nextCursors;
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.FetchingCatalog));
                            KawaiiApiService kawaiiApiService2 = this.apiService;
                            int lastEpisodeId2 = cursors.getLastEpisodeId();
                            String lastEpisodeUpdatedAt2 = cursors.getLastEpisodeUpdatedAt();
                            String lastAnimeUpdatedAt2 = cursors.getLastAnimeUpdatedAt();
                            String lastPlayerUpdatedAt2 = cursors.getLastPlayerUpdatedAt();
                            int lastAnimeId2 = cursors.getLastAnimeId();
                            int lastPlayerId2 = cursors.getLastPlayerId();
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$6 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$6.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = null;
                            syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = null;
                            syncRepositoryImpl$performIncrementalSync$1.label = 3;
                            objSync = kawaiiApiService2.sync(lastEpisodeId2, lastAnimeUpdatedAt2, lastPlayerUpdatedAt2, lastAnimeId2, lastPlayerId2, lastEpisodeUpdatedAt2, syncRepositoryImpl$performIncrementalSync$6);
                            if (objSync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0) {
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                            }
                            BaseLogger baseLogger2 = this.log;
                            baseLogger2.getTag();
                            this_$iv$iv = baseLogger2;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str2 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj3 = obj;
                            continuation.unlock((Object) null);
                            return obj3;
                        case 1:
                            continuation = syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Connecting));
                            syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.label = 2;
                            cursors$72b156b5$6dd89668 = getCursors$72b156b5$6dd89667();
                            if (cursors$72b156b5$6dd89668 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            cursors = (SyncCursors) cursors$72b156b5$6dd89668;
                            requestedCursors = SetsKt.mutableSetOf(new SyncCursors[]{cursors});
                            pagesSaved = new Ref.IntRef();
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.FetchingCatalog));
                            KawaiiApiService kawaiiApiService3 = this.apiService;
                            int lastEpisodeId3 = cursors.getLastEpisodeId();
                            String lastEpisodeUpdatedAt3 = cursors.getLastEpisodeUpdatedAt();
                            String lastAnimeUpdatedAt3 = cursors.getLastAnimeUpdatedAt();
                            String lastPlayerUpdatedAt3 = cursors.getLastPlayerUpdatedAt();
                            int lastAnimeId3 = cursors.getLastAnimeId();
                            int lastPlayerId3 = cursors.getLastPlayerId();
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$7 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$7.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = null;
                            syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = null;
                            syncRepositoryImpl$performIncrementalSync$1.label = 3;
                            objSync = kawaiiApiService3.sync(lastEpisodeId3, lastAnimeUpdatedAt3, lastPlayerUpdatedAt3, lastAnimeId3, lastPlayerId3, lastEpisodeUpdatedAt3, syncRepositoryImpl$performIncrementalSync$7);
                            if (objSync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0) {
                                break;
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                                break;
                            }
                            BaseLogger baseLogger3 = this.log;
                            baseLogger3.getTag();
                            this_$iv$iv = baseLogger3;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str3 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion3 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj4 = obj;
                            continuation.unlock((Object) null);
                            return obj4;
                        case 2:
                            continuation = syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            cursors$72b156b5$6dd89668 = $result;
                            cursors = (SyncCursors) cursors$72b156b5$6dd89668;
                            requestedCursors = SetsKt.mutableSetOf(new SyncCursors[]{cursors});
                            pagesSaved = new Ref.IntRef();
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.FetchingCatalog));
                            KawaiiApiService kawaiiApiService4 = this.apiService;
                            int lastEpisodeId4 = cursors.getLastEpisodeId();
                            String lastEpisodeUpdatedAt4 = cursors.getLastEpisodeUpdatedAt();
                            String lastAnimeUpdatedAt4 = cursors.getLastAnimeUpdatedAt();
                            String lastPlayerUpdatedAt4 = cursors.getLastPlayerUpdatedAt();
                            int lastAnimeId4 = cursors.getLastAnimeId();
                            int lastPlayerId4 = cursors.getLastPlayerId();
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$8 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$8.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = null;
                            syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = null;
                            syncRepositoryImpl$performIncrementalSync$1.label = 3;
                            objSync = kawaiiApiService4.sync(lastEpisodeId4, lastAnimeUpdatedAt4, lastPlayerUpdatedAt4, lastAnimeId4, lastPlayerId4, lastEpisodeUpdatedAt4, syncRepositoryImpl$performIncrementalSync$8);
                            if (objSync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0) {
                                break;
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                                break;
                            }
                            BaseLogger baseLogger4 = this.log;
                            baseLogger4.getTag();
                            this_$iv$iv = baseLogger4;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str4 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion4 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj5 = obj;
                            continuation.unlock((Object) null);
                            return obj5;
                        case 3:
                            requestedCursors = (Set) syncRepositoryImpl$performIncrementalSync$1.L$3;
                            pagesSaved = syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c;
                            cursors = (SyncCursors) syncRepositoryImpl$performIncrementalSync$1.L$1;
                            continuation = syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            objSync = $result;
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0) {
                                break;
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                                break;
                            }
                            BaseLogger baseLogger5 = this.log;
                            baseLogger5.getTag();
                            this_$iv$iv = baseLogger5;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str5 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion5 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj6 = obj;
                            continuation.unlock((Object) null);
                            return obj6;
                        case 4:
                            response = (SyncResponseDto) syncRepositoryImpl$performIncrementalSync$1.L$4;
                            requestedCursors = (Set) syncRepositoryImpl$performIncrementalSync$1.L$3;
                            pagesSaved = syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c;
                            cursors = (SyncCursors) syncRepositoryImpl$performIncrementalSync$1.L$1;
                            continuation = syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                                break;
                            }
                            BaseLogger baseLogger6 = this.log;
                            baseLogger6.getTag();
                            this_$iv$iv = baseLogger6;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str6 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion6 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj7 = obj;
                            continuation.unlock((Object) null);
                            return obj7;
                        case 5:
                            response = syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c;
                            requestedCursors = (Set) syncRepositoryImpl$performIncrementalSync$1.L$3;
                            pagesSaved = syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c;
                            continuation = syncRepositoryImpl$performIncrementalSync$1.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            cursors$72b156b5$6dd89667 = $result;
                            syncCursors = (SyncCursors) cursors$72b156b5$6dd89667;
                            nextCursors = syncCursors;
                            if (response.getAnimes().isEmpty()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            } else {
                                if (response.getEpisodes().isEmpty()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z2 = true;
                                } else {
                                    if (response.getPlayers().isEmpty()) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                throw new IllegalStateException("La sincronización del catálogo no avanzó".toString());
                            }
                            cursors = nextCursors;
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.FetchingCatalog));
                            KawaiiApiService kawaiiApiService5 = this.apiService;
                            int lastEpisodeId5 = cursors.getLastEpisodeId();
                            String lastEpisodeUpdatedAt5 = cursors.getLastEpisodeUpdatedAt();
                            String lastAnimeUpdatedAt5 = cursors.getLastAnimeUpdatedAt();
                            String lastPlayerUpdatedAt5 = cursors.getLastPlayerUpdatedAt();
                            int lastAnimeId5 = cursors.getLastAnimeId();
                            int lastPlayerId5 = cursors.getLastPlayerId();
                            SyncRepositoryImpl$performIncrementalSync$1 syncRepositoryImpl$performIncrementalSync$9 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$9.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = null;
                            syncRepositoryImpl$performIncrementalSync$1.L$5$5f790d9c = null;
                            syncRepositoryImpl$performIncrementalSync$1.label = 3;
                            objSync = kawaiiApiService5.sync(lastEpisodeId5, lastAnimeUpdatedAt5, lastPlayerUpdatedAt5, lastAnimeId5, lastPlayerId5, lastEpisodeUpdatedAt5, syncRepositoryImpl$performIncrementalSync$9);
                            if (objSync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (SyncResponseDto) objSync;
                            if (pagesSaved.element <= 0) {
                                break;
                            }
                            syncRepositoryImpl$performIncrementalSync$2 = syncRepositoryImpl$performIncrementalSync$1;
                            syncRepositoryImpl$performIncrementalSync$2.L$0$5f790d9c = continuation;
                            syncRepositoryImpl$performIncrementalSync$1.L$1 = SpillingKt.nullOutSpilledVariable(cursors);
                            syncRepositoryImpl$performIncrementalSync$1.L$2$5f790d9c = pagesSaved;
                            syncRepositoryImpl$performIncrementalSync$1.L$3 = requestedCursors;
                            syncRepositoryImpl$performIncrementalSync$1.L$4 = response;
                            syncRepositoryImpl$performIncrementalSync$1.label = 4;
                            if (saveCatalogPage(response, syncRepositoryImpl$performIncrementalSync$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            pagesSaved.element++;
                            if (response.getPlaybackVerified()) {
                                break;
                            }
                            BaseLogger baseLogger7 = this.log;
                            baseLogger7.getTag();
                            this_$iv$iv = baseLogger7;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str7 = "Sync de catálogo completado (" + pagesSaved.element + " páginas)";
                            }
                            this._syncState.setValue(new SyncState.Syncing(SyncStep.Done));
                            this._syncState.setValue(SyncState.Idle.INSTANCE);
                            Result.Companion companion7 = Result.Companion;
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            Object obj8 = obj;
                            continuation.unlock((Object) null);
                            return obj8;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    this._syncState.setValue(SyncState.Idle.INSTANCE);
                    throw e;
                }
            } catch (Exception e2) {
                BaseLogger baseLogger8 = this.log;
                baseLogger8.getTag();
                BaseLogger this_$iv$iv2 = baseLogger8;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str8 = "Error de sincronización: " + e2.getMessage();
                }
                this._syncState.setValue(new SyncState.Error(ApiErrorPolicyKt.toUserFacingMessage(e2, "No se pudo sincronizar el catálogo")));
                Result.Companion companion8 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(e2));
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0122  */
    /* JADX WARN: Code duplicated, block: B:27:0x0126  */
    /* JADX WARN: Code duplicated, block: B:29:0x012a  */
    /* JADX WARN: Code duplicated, block: B:32:0x016e A[LOOP:1: B:30:0x0165->B:32:0x016e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x0219  */
    /* JADX WARN: Code duplicated, block: B:48:0x0232  */
    /* JADX WARN: Code duplicated, block: B:49:0x0237  */
    /* JADX WARN: Code duplicated, block: B:53:0x0271  */
    /* JADX WARN: Code duplicated, block: B:58:0x0290  */
    /* JADX WARN: Code duplicated, block: B:59:0x0294  */
    /* JADX WARN: Code duplicated, block: B:61:0x0298  */
    /* JADX WARN: Code duplicated, block: B:64:0x02c9 A[LOOP:3: B:62:0x02c0->B:64:0x02c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x030c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0320  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object saveCatalogPage(SyncResponseDto response, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean z;
        PlayerRepository playerRepository;
        Collection destination$iv$iv;
        boolean z2;
        PlayerRepository playerRepository2;
        Collection destination$iv$iv2;
        PlayerDto it;
        PlayerDto playerDtoCopy$default$4fbf53bd;
        boolean z3;
        EpisodeRepository episodeRepository;
        Collection destination$iv$iv3;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!response.getAnimes().isEmpty()) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingAnimes));
                    AnimeRepository animeRepository = this.animeRepo;
                    Iterable $this$map$iv = response.getAnimes();
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv4.add(DtoMappersKt.toDomain((AnimeDto) item$iv$iv));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 1;
                    if (animeRepository.upsertAnimes$b54a7a$83f29b((List) destination$iv$iv4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getEpisodes().isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingEpisodes));
                    episodeRepository = this.episodeRepo;
                    Iterable $this$map$iv2 = response.getEpisodes();
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        destination$iv$iv3.add(DtoMappersKt.toDomain((EpisodeDto) item$iv$iv2));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 2;
                    if (episodeRepository.upsertEpisodes$b54a7a$83f29b((List) destination$iv$iv3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getPlayers().isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingPlayers));
                    playerRepository2 = this.playerRepo;
                    Iterable $this$map$iv3 = response.getPlayers();
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    for (Object item$iv$iv3 : $this$map$iv3) {
                        it = (PlayerDto) item$iv$iv3;
                        if (response.getPlaybackVerified()) {
                            playerDtoCopy$default$4fbf53bd = it;
                        } else {
                            playerDtoCopy$default$4fbf53bd = PlayerDto.copy$default$4fbf53bd(it, 0, null, null, 0, 0, "", 31);
                        }
                        destination$iv$iv2.add(DtoMappersKt.toDomain(playerDtoCopy$default$4fbf53bd));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 3;
                    if (playerRepository2.upsertPlayers$b54a7a$83f29b((List) destination$iv$iv2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getServers().isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                playerRepository = this.playerRepo;
                Iterable $this$map$iv4 = response.getServers();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                for (Object item$iv$iv4 : $this$map$iv4) {
                    destination$iv$iv.add(DtoMappersKt.toDomain((ServerDto) item$iv$iv4));
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(response);
                anonymousClass1.label = 4;
                if (playerRepository.upsertServers$b54a7a$83f29b((List) destination$iv$iv) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                response = (SyncResponseDto) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                if (response.getEpisodes().isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingEpisodes));
                    episodeRepository = this.episodeRepo;
                    Iterable $this$map$iv5 = response.getEpisodes();
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    while (r0.hasNext()) {
                        destination$iv$iv3.add(DtoMappersKt.toDomain((EpisodeDto) item$iv$iv2));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 2;
                    if (episodeRepository.upsertEpisodes$b54a7a$83f29b((List) destination$iv$iv3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getPlayers().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingPlayers));
                    playerRepository2 = this.playerRepo;
                    Iterable $this$map$iv6 = response.getPlayers();
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r0.hasNext()) {
                        it = (PlayerDto) item$iv$iv3;
                        if (response.getPlaybackVerified()) {
                            playerDtoCopy$default$4fbf53bd = it;
                        } else {
                            playerDtoCopy$default$4fbf53bd = PlayerDto.copy$default$4fbf53bd(it, 0, null, null, 0, 0, "", 31);
                        }
                        destination$iv$iv2.add(DtoMappersKt.toDomain(playerDtoCopy$default$4fbf53bd));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 3;
                    if (playerRepository2.upsertPlayers$b54a7a$83f29b((List) destination$iv$iv2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getServers().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                playerRepository = this.playerRepo;
                Iterable $this$map$iv7 = response.getServers();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(DtoMappersKt.toDomain((ServerDto) item$iv$iv4));
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(response);
                anonymousClass1.label = 4;
                if (playerRepository.upsertServers$b54a7a$83f29b((List) destination$iv$iv) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                response = (SyncResponseDto) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                if (response.getPlayers().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this._syncState.setValue(new SyncState.Syncing(SyncStep.SavingPlayers));
                    playerRepository2 = this.playerRepo;
                    Iterable $this$map$iv8 = response.getPlayers();
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                    while (r0.hasNext()) {
                        it = (PlayerDto) item$iv$iv3;
                        if (response.getPlaybackVerified()) {
                            playerDtoCopy$default$4fbf53bd = it;
                        } else {
                            playerDtoCopy$default$4fbf53bd = PlayerDto.copy$default$4fbf53bd(it, 0, null, null, 0, 0, "", 31);
                        }
                        destination$iv$iv2.add(DtoMappersKt.toDomain(playerDtoCopy$default$4fbf53bd));
                    }
                    anonymousClass1.L$0 = response;
                    anonymousClass1.label = 3;
                    if (playerRepository2.upsertPlayers$b54a7a$83f29b((List) destination$iv$iv2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (response.getServers().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                playerRepository = this.playerRepo;
                Iterable $this$map$iv9 = response.getServers();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(DtoMappersKt.toDomain((ServerDto) item$iv$iv4));
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(response);
                anonymousClass1.label = 4;
                if (playerRepository.upsertServers$b54a7a$83f29b((List) destination$iv$iv) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                response = (SyncResponseDto) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                if (response.getServers().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                playerRepository = this.playerRepo;
                Iterable $this$map$iv10 = response.getServers();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(DtoMappersKt.toDomain((ServerDto) item$iv$iv4));
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(response);
                anonymousClass1.label = 4;
                if (playerRepository.upsertServers$b54a7a$83f29b((List) destination$iv$iv) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0732  */
    /* JADX WARN: Code duplicated, block: B:102:0x0739  */
    /* JADX WARN: Code duplicated, block: B:104:0x0742 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0780  */
    /* JADX WARN: Code duplicated, block: B:123:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0753 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0093 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x00af A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:27:0x0182  */
    /* JADX WARN: Code duplicated, block: B:33:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:34:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:36:0x01fd A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0237 A[Catch: Throwable -> 0x0769, LOOP:0: B:37:0x022d->B:39:0x0237, LOOP_END, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x033b  */
    /* JADX WARN: Code duplicated, block: B:49:0x033f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0343 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x037d A[Catch: Throwable -> 0x0769, LOOP:1: B:52:0x0373->B:54:0x037d, LOOP_END, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x040a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0481  */
    /* JADX WARN: Code duplicated, block: B:64:0x0485  */
    /* JADX WARN: Code duplicated, block: B:66:0x0489 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x04c3 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x04df  */
    /* JADX WARN: Code duplicated, block: B:72:0x04e4 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0569  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:82:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x05e8 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0622 A[Catch: Throwable -> 0x0769, LOOP:3: B:86:0x0618->B:88:0x0622, LOOP_END, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x06af  */
    /* JADX WARN: Code duplicated, block: B:97:0x0724 A[Catch: Throwable -> 0x0769, TryCatch #0 {Throwable -> 0x0769, blocks: (B:11:0x006f, B:12:0x0088, B:30:0x01da, B:31:0x01e1, B:36:0x01fd, B:37:0x022d, B:39:0x0237, B:40:0x025c, B:46:0x032b, B:51:0x0343, B:52:0x0373, B:54:0x037d, B:55:0x03a2, B:61:0x0471, B:66:0x0489, B:67:0x04b9, B:69:0x04c3, B:73:0x04f2, B:72:0x04e4, B:74:0x0501, B:80:0x05d0, B:85:0x05e8, B:86:0x0618, B:88:0x0622, B:89:0x0647, B:95:0x0714, B:97:0x0724, B:103:0x073c, B:24:0x00cc, B:104:0x0742, B:13:0x0089, B:15:0x0093, B:17:0x00af, B:105:0x0753, B:45:0x0326, B:60:0x046c, B:79:0x05cb, B:94:0x070f), top: B:116:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x072a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x017f -> B:31:0x01e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:57:0x040a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository
    /* JADX INFO: renamed from: performBulkSync-gIAlu-s$112073bb, reason: not valid java name */
    public final java.lang.Object mo282performBulkSyncgIAlus$112073bb(kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r10) {
        /*
            Method dump skipped, instruction units count: 1961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl.mo282performBulkSyncgIAlus$112073bb(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository
    public final Object getCursors$72b156b5$6dd89667() {
        String str;
        int iIntValue;
        String max;
        int iIntValue2;
        String max2;
        int iIntValue3;
        String max3;
        GetMaxUpdatedAt getMaxUpdatedAt = (GetMaxUpdatedAt) this.database.getEpisodeQueries().getMaxUpdatedAt().executeAsOneOrNull();
        if (getMaxUpdatedAt == null || (max3 = getMaxUpdatedAt.getMAX()) == null) {
            str = "1970-01-01";
        } else {
            str = !StringsKt.isBlank(max3) ? max3 : null;
            if (str == null) {
                str = "1970-01-01";
            }
        }
        String lastEpisodeUpdatedAt = str;
        GetMaxIdAtUpdatedAt getMaxIdAtUpdatedAt = (GetMaxIdAtUpdatedAt) this.database.getEpisodeQueries().getMaxIdAtUpdatedAt(lastEpisodeUpdatedAt).executeAsOneOrNull();
        if (getMaxIdAtUpdatedAt != null) {
            Integer max4 = getMaxIdAtUpdatedAt.getMAX();
            if (max4 != null) {
                iIntValue = max4.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        int lastEpisodeId = iIntValue;
        com.darkdeveloper.kawaiianimes.db.anime.GetMaxUpdatedAt getMaxUpdatedAt2 = (com.darkdeveloper.kawaiianimes.db.anime.GetMaxUpdatedAt) this.database.getAnimeQueries().getMaxUpdatedAt().executeAsOneOrNull();
        if (getMaxUpdatedAt2 != null) {
            max = getMaxUpdatedAt2.getMAX();
            if (max == null) {
                max = "1970-01-01";
            }
        } else {
            max = "1970-01-01";
        }
        String lastAnimeUpdatedAt = max;
        com.darkdeveloper.kawaiianimes.db.anime.GetMaxIdAtUpdatedAt getMaxIdAtUpdatedAt2 = (com.darkdeveloper.kawaiianimes.db.anime.GetMaxIdAtUpdatedAt) this.database.getAnimeQueries().getMaxIdAtUpdatedAt(lastAnimeUpdatedAt).executeAsOneOrNull();
        if (getMaxIdAtUpdatedAt2 != null) {
            Integer max5 = getMaxIdAtUpdatedAt2.getMAX();
            if (max5 != null) {
                iIntValue2 = max5.intValue();
            } else {
                iIntValue2 = 0;
            }
        } else {
            iIntValue2 = 0;
        }
        int lastAnimeId = iIntValue2;
        com.darkdeveloper.kawaiianimes.db.player.GetMaxUpdatedAt getMaxUpdatedAt3 = (com.darkdeveloper.kawaiianimes.db.player.GetMaxUpdatedAt) this.database.getPlayerQueries().getMaxUpdatedAt().executeAsOneOrNull();
        if (getMaxUpdatedAt3 != null) {
            max2 = getMaxUpdatedAt3.getMAX();
            if (max2 == null) {
                max2 = "1970-01-01";
            }
        } else {
            max2 = "1970-01-01";
        }
        String lastPlayerUpdatedAt = max2;
        com.darkdeveloper.kawaiianimes.db.player.GetMaxIdAtUpdatedAt getMaxIdAtUpdatedAt3 = (com.darkdeveloper.kawaiianimes.db.player.GetMaxIdAtUpdatedAt) this.database.getPlayerQueries().getMaxIdAtUpdatedAt(lastPlayerUpdatedAt).executeAsOneOrNull();
        if (getMaxIdAtUpdatedAt3 != null) {
            Integer max6 = getMaxIdAtUpdatedAt3.getMAX();
            if (max6 != null) {
                iIntValue3 = max6.intValue();
            } else {
                iIntValue3 = 0;
            }
        } else {
            iIntValue3 = 0;
        }
        int lastPlayerId = iIntValue3;
        return new SyncCursors(lastEpisodeId, lastAnimeUpdatedAt, lastAnimeId, lastPlayerUpdatedAt, lastPlayerId, lastEpisodeUpdatedAt);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository
    public final Object saveCursors$5c753323$447a550c() {
        return Unit.INSTANCE;
    }
}
