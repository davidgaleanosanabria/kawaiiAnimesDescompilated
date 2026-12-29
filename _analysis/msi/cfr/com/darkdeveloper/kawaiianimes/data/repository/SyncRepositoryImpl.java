/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.mappers.DtoMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto;
import com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.anime.GetMaxIdAtUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.player.GetMaxUpdatedAt;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncCursors;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncStep;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010\u001fJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"H\u0096@\u00a2\u0006\u0004\b$\u0010%J\u000e\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006+"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "animeRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "episodeRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "playerRepo", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;)V", "log", "Lco/touchlab/kermit/Logger;", "_syncState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "observeSyncState", "Lkotlinx/coroutines/flow/Flow;", "performIncrementalSync", "Lkotlin/Result;", "", "performIncrementalSync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCatalogPage", "response", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performBulkSync", "onProgress", "Lkotlin/Function1;", "", "performBulkSync-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCursors", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "saveCursors", "cursors", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSyncRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n117#2,7:190\n125#2,2:221\n102#3,2:197\n104#3:208\n164#3,2:209\n166#3:220\n71#3,2:240\n73#3:251\n31#4,9:199\n31#4,9:211\n31#4,9:242\n1745#5:223\n1820#5,3:224\n1745#5:227\n1820#5,3:228\n1745#5:231\n1820#5,3:232\n1745#5:235\n1820#5,3:236\n1745#5:252\n1820#5,3:253\n1745#5:256\n1820#5,3:257\n1745#5:260\n1820#5,3:261\n1745#5:264\n1820#5,3:265\n1#6:239\n*S KotlinDebug\n*F\n+ 1 SyncRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl\n*L\n39#1:190,7\n39#1:221,2\n83#1:197,2\n83#1:208\n91#1:209,2\n91#1:220\n133#1:240,2\n133#1:251\n83#1:199,9\n91#1:211,9\n133#1:242,9\n100#1:223\n100#1:224,3\n104#1:227\n104#1:228,3\n108#1:231\n108#1:232,3\n113#1:235\n113#1:236,3\n137#1:252\n137#1:253,3\n138#1:256\n138#1:257,3\n139#1:260\n139#1:261,3\n142#1:264\n142#1:265,3\n*E\n"})
public final class SyncRepositoryImpl
implements SyncRepository {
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

    /*
     * WARNING - void declaration
     */
    public SyncRepositoryImpl(KawaiiApiService apiService, AnimeRepository animeRepo, EpisodeRepository episodeRepo, PlayerRepository playerRepo, KawaiiDatabase database) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)apiService, (String)"apiService");
        Intrinsics.checkNotNullParameter((Object)animeRepo, (String)"animeRepo");
        Intrinsics.checkNotNullParameter((Object)episodeRepo, (String)"episodeRepo");
        Intrinsics.checkNotNullParameter((Object)playerRepo, (String)"playerRepo");
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        this.apiService = var1_1;
        this.animeRepo = var2_2;
        this.episodeRepo = var3_3;
        this.playerRepo = playerRepo;
        this.database = database;
        this.log = Logger.Companion.withTag("SyncRepository");
        this._syncState = StateFlowKt.MutableStateFlow((Object)SyncState.Idle.INSTANCE);
        this.syncMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    }

    @Override
    public final Flow<SyncState> observeSyncState() {
        return (Flow)FlowKt.asStateFlow(this._syncState);
    }

    /*
     * Exception decompiling
     */
    @Override
    public final Object performIncrementalSync-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 17[UNCONDITIONALDOLOOP]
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
    private final Object saveCatalogPage(SyncResponseDto response, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveCatalogPage.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ SyncRepositoryImpl this$0;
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
                    return SyncRepositoryImpl.access$saveCatalogPage(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (((Collection)response.getAnimes()).isEmpty() == false) {
                    this._syncState.setValue((Object)new SyncState.Syncing(SyncStep.SavingAnimes));
                    $result = response.getAnimes();
                    var5_5 = this.animeRepo;
                    var3_6 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                        item$iv$iv /* !! */  = (AnimeDto)item$iv$iv /* !! */ ;
                        var6_8 = destination$iv$iv;
                        var6_8.add(DtoMappersKt.toDomain((AnimeDto)it));
                    }
                    $continuation.L$0 = response;
                    $continuation.label = 1;
                    if (var5_5.upsertAnimes$b54a7a$83f29b((List)destination$iv$iv) == var8_4) {
                        return var8_4;
                    }
                }
                ** GOTO lbl34
            }
            case 1: {
                response = (SyncResponseDto)$continuation.L$0;
                ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl34:
                // 2 sources

                if (((Collection)response.getEpisodes()).isEmpty() == false) {
                    this._syncState.setValue((Object)new SyncState.Syncing(SyncStep.SavingEpisodes));
                    destination$iv$iv = response.getEpisodes();
                    var5_5 = this.episodeRepo;
                    $this$mapTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                        item$iv$iv /* !! */  = (EpisodeDto)item$iv$iv /* !! */ ;
                        var6_8 = destination$iv$iv;
                        var6_8.add(DtoMappersKt.toDomain((EpisodeDto)it));
                    }
                    $continuation.L$0 = response;
                    $continuation.label = 2;
                    if (var5_5.upsertEpisodes$b54a7a$83f29b((List)destination$iv$iv) == var8_4) {
                        return var8_4;
                    }
                }
                ** GOTO lbl56
            }
            case 2: {
                response = (SyncResponseDto)$continuation.L$0;
                ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl56:
                // 2 sources

                if (((Collection)response.getPlayers()).isEmpty() == false) {
                    this._syncState.setValue((Object)new SyncState.Syncing(SyncStep.SavingPlayers));
                    destination$iv$iv = response.getPlayers();
                    var5_5 = this.playerRepo;
                    $this$mapTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                        item$iv$iv /* !! */  = (PlayerDto)item$iv$iv /* !! */ ;
                        var6_8 = destination$iv$iv;
                        var6_8.add(DtoMappersKt.toDomain((PlayerDto)(response.getPlaybackVerified() != false ? it : PlayerDto.copy$default$4fbf53bd((PlayerDto)it, 0, null, null, 0, 0, "", 31))));
                    }
                    $continuation.L$0 = response;
                    $continuation.label = 3;
                    if (var5_5.upsertPlayers$b54a7a$83f29b((List)destination$iv$iv) == var8_4) {
                        return var8_4;
                    }
                }
                ** GOTO lbl78
            }
            case 3: {
                response = (SyncResponseDto)$continuation.L$0;
                ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl78:
                // 2 sources

                if (!(((Collection)response.getServers()).isEmpty() == false)) break;
                destination$iv$iv = response.getServers();
                var5_5 = this.playerRepo;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                var3_6 = var3_6.iterator();
                while (var3_6.hasNext()) {
                    item$iv$iv /* !! */  = var3_6.next();
                    item$iv$iv /* !! */  = (ServerDto)item$iv$iv /* !! */ ;
                    var6_8 = destination$iv$iv;
                    var6_8.add(DtoMappersKt.toDomain((ServerDto)it));
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 4;
                if (var5_5.upsertServers$b54a7a$83f29b((List)var2_2) == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl100
            }
            case 4: {
                (SyncResponseDto)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl100:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object performBulkSync-gIAlu-s$112073bb(Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof performBulkSync.1)) ** GOTO lbl-1000
        var17_2 = $completion /* !! */ ;
        if ((var17_2.label & -2147483648) != 0) {
            var17_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Function1 L$0$5f790d9c;
                SyncRepositoryImpl L$1$5f790d9c;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                SyncResponseDto L$6$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                /* synthetic */ Object result;
                private /* synthetic */ SyncRepositoryImpl this$0;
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
                    Object object = this.this$0.performBulkSync-gIAlu-s$112073bb((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                try {
                    (SyncRepositoryImpl)$completion /* !! */ ;
                    var4_6 = "La generaci\u00f3n de la prepoblada solo est\u00e1 disponible en Debug";
                    throw new IllegalStateException(var4_6.toString());
                }
                catch (Throwable $this$performBulkSync_gIAlu_s_u24lambda_u240) {
                    $this$performBulkSync_gIAlu_s_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$performBulkSync_gIAlu_s_u24lambda_u240));
                    ** GOTO lbl252
                }
            }
            case 1: {
                pageCount = $continuation.I$3;
                limit = $continuation.I$2;
                hasMore = $continuation.I$1;
                lastId = $continuation.I$0;
                msg = (String)$continuation.L$5;
                target = (String)$continuation.L$4;
                var4_7 = (Iterator)$continuation.L$3;
                targets = (List)$continuation.L$2;
                $this$performBulkSync_gIAlu_s_u24lambda_u240 = $continuation.L$1$5f790d9c;
                onProgress = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)this_$iv$iv);
                    v0 = this_$iv$iv;
                    while (true) {
                        response = (SyncResponseDto)v0;
                        if (((Collection)response.getAnimes()).isEmpty() == false) {
                            this_$iv$iv = response.getAnimes();
                            var16_21 = $this$performBulkSync_gIAlu_s_u24lambda_u240.animeRepo;
                            var13_18 = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                            while ($this$mapTo$iv$iv.hasNext()) {
                                item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                                item$iv$iv /* !! */  = (AnimeDto)item$iv$iv /* !! */ ;
                                var15_20 = destination$iv$iv;
                                var15_20.add(DtoMappersKt.toDomain((AnimeDto)it));
                            }
                            $continuation.L$0$5f790d9c = onProgress;
                            $continuation.L$1$5f790d9c = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)targets);
                            $continuation.L$3 = var4_7;
                            $continuation.L$4 = target;
                            $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)msg);
                            $continuation.L$6$5f790d9c = response;
                            $continuation.I$0 = lastId;
                            $continuation.I$1 = hasMore;
                            $continuation.I$2 = limit;
                            $continuation.I$3 = pageCount;
                            $continuation.label = 2;
                            if (var16_21.upsertAnimes$b54a7a$83f29b((List)destination$iv$iv) == var18_5) {
                                return var18_5;
                            }
                        }
                        ** GOTO lbl79
                        break;
                    }
                }
            }
            case 2: {
                pageCount = $continuation.I$3;
                limit = $continuation.I$2;
                hasMore = $continuation.I$1;
                lastId = $continuation.I$0;
                response = $continuation.L$6$5f790d9c;
                msg = (String)$continuation.L$5;
                target = (String)$continuation.L$4;
                var4_7 = (Iterator)$continuation.L$3;
                targets = (List)$continuation.L$2;
                $this$performBulkSync_gIAlu_s_u24lambda_u240 = $continuation.L$1$5f790d9c;
                onProgress = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl79:
                    // 2 sources

                    if (((Collection)response.getEpisodes()).isEmpty() == false) {
                        destination$iv$iv = response.getEpisodes();
                        var16_21 = $this$performBulkSync_gIAlu_s_u24lambda_u240.episodeRepo;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                        while ($this$mapTo$iv$iv.hasNext()) {
                            item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                            item$iv$iv /* !! */  = (EpisodeDto)item$iv$iv /* !! */ ;
                            var15_20 = destination$iv$iv;
                            var15_20.add(DtoMappersKt.toDomain((EpisodeDto)it));
                        }
                        $continuation.L$0$5f790d9c = onProgress;
                        $continuation.L$1$5f790d9c = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)targets);
                        $continuation.L$3 = var4_7;
                        $continuation.L$4 = target;
                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)msg);
                        $continuation.L$6$5f790d9c = response;
                        $continuation.I$0 = lastId;
                        $continuation.I$1 = hasMore;
                        $continuation.I$2 = limit;
                        $continuation.I$3 = pageCount;
                        $continuation.label = 3;
                        if (var16_21.upsertEpisodes$b54a7a$83f29b((List)destination$iv$iv) == var18_5) {
                            return var18_5;
                        }
                    }
                    ** GOTO lbl120
                }
            }
            case 3: {
                pageCount = $continuation.I$3;
                limit = $continuation.I$2;
                hasMore = $continuation.I$1;
                lastId = $continuation.I$0;
                response = $continuation.L$6$5f790d9c;
                msg = (String)$continuation.L$5;
                target = (String)$continuation.L$4;
                var4_7 = (Iterator)$continuation.L$3;
                targets = (List)$continuation.L$2;
                $this$performBulkSync_gIAlu_s_u24lambda_u240 = $continuation.L$1$5f790d9c;
                onProgress = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl120:
                    // 2 sources

                    if (((Collection)response.getPlayers()).isEmpty() == false) {
                        destination$iv$iv = response.getPlayers();
                        var16_21 = $this$performBulkSync_gIAlu_s_u24lambda_u240.playerRepo;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                        while ($this$mapTo$iv$iv.hasNext()) {
                            item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                            item$iv$iv /* !! */  = (PlayerDto)item$iv$iv /* !! */ ;
                            var15_20 = destination$iv$iv;
                            var15_20.add(DtoMappersKt.toDomain((PlayerDto)(response.getPlaybackVerified() != false ? it : PlayerDto.copy$default$4fbf53bd((PlayerDto)it, 0, null, null, 0, 0, "", 31))));
                        }
                        $continuation.L$0$5f790d9c = onProgress;
                        $continuation.L$1$5f790d9c = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)targets);
                        $continuation.L$3 = var4_7;
                        $continuation.L$4 = target;
                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)msg);
                        $continuation.L$6$5f790d9c = response;
                        $continuation.I$0 = lastId;
                        $continuation.I$1 = hasMore;
                        $continuation.I$2 = limit;
                        $continuation.I$3 = pageCount;
                        $continuation.label = 4;
                        if (var16_21.upsertPlayers$b54a7a$83f29b((List)destination$iv$iv) == var18_5) {
                            return var18_5;
                        }
                    }
                    ** GOTO lbl161
                }
            }
            case 4: {
                pageCount = $continuation.I$3;
                limit = $continuation.I$2;
                hasMore = $continuation.I$1;
                lastId = $continuation.I$0;
                response = $continuation.L$6$5f790d9c;
                msg = (String)$continuation.L$5;
                target = (String)$continuation.L$4;
                var4_7 = (Iterator)$continuation.L$3;
                targets = (List)$continuation.L$2;
                $this$performBulkSync_gIAlu_s_u24lambda_u240 = $continuation.L$1$5f790d9c;
                onProgress = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl161:
                    // 2 sources

                    if (((Collection)response.getServers()).isEmpty() == false) {
                        destination$iv$iv = response.getServers();
                        var16_21 = $this$performBulkSync_gIAlu_s_u24lambda_u240.playerRepo;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        var13_18 = $this$mapTo$iv$iv.iterator();
                        while (var13_18.hasNext()) {
                            item$iv$iv /* !! */  = var13_18.next();
                            item$iv$iv /* !! */  = (ServerDto)item$iv$iv /* !! */ ;
                            var15_20 = destination$iv$iv;
                            var15_20.add(DtoMappersKt.toDomain((ServerDto)it));
                        }
                        $continuation.L$0$5f790d9c = onProgress;
                        $continuation.L$1$5f790d9c = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)targets);
                        $continuation.L$3 = var4_7;
                        $continuation.L$4 = target;
                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)msg);
                        $continuation.L$6$5f790d9c = response;
                        $continuation.I$0 = lastId;
                        $continuation.I$1 = hasMore;
                        $continuation.I$2 = limit;
                        $continuation.I$3 = pageCount;
                        $continuation.label = 5;
                        if (var16_21.upsertServers$b54a7a$83f29b((List)destination$iv$iv) == var18_5) {
                            return var18_5;
                        }
                    }
                    ** GOTO lbl204
                }
            }
            case 5: {
                pageCount = $continuation.I$3;
                limit = $continuation.I$2;
                $continuation.I$1;
                lastId = $continuation.I$0;
                response = $continuation.L$6$5f790d9c;
                (String)$continuation.L$5;
                target = (String)$continuation.L$4;
                var4_7 = (Iterator)$continuation.L$3;
                targets = (List)$continuation.L$2;
                $this$performBulkSync_gIAlu_s_u24lambda_u240 = $continuation.L$1$5f790d9c;
                onProgress = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)destination$iv$iv);
lbl204:
                    // 2 sources

                    hasMore = (int)response.getHasMore();
                    v1 = response.getLastId();
                    respLastId = v1 != null ? v1 : 0;
                    if (respLastId > 0) {
                        lastId = respLastId;
                    } else {
                        hasMore = 0;
                    }
                    ++pageCount;
                    while (true) {
                        if (hasMore != 0) {
                            $this$performBulkSync_gIAlu_s_u24lambda_u240._syncState.setValue((Object)new SyncState.Syncing(SyncStep.FetchingCatalog));
                            msg = "\u27a1\ufe0f Descargando lote de " + target + " (p\u00e1gina " + pageCount + ", procesando desde ID=" + lastId + "...)";
                            onProgress.invoke(msg);
                            $this$iv = $this$performBulkSync_gIAlu_s_u24lambda_u240.log;
                            $this$iv.getTag();
                            $result = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            $this$performBulkSync_gIAlu_s_u24lambda_u240.apiService;
                            $continuation.L$0$5f790d9c = onProgress;
                            $continuation.L$1$5f790d9c = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)targets);
                            $continuation.L$3 = var4_7;
                            $continuation.L$4 = target;
                            $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)msg);
                            $continuation.L$6$5f790d9c = null;
                            $continuation.I$0 = lastId;
                            $continuation.I$1 = hasMore;
                            $continuation.I$2 = limit;
                            $continuation.I$3 = pageCount;
                            $continuation.label = 1;
                            if ((v0 = KawaiiApiService.bulkSync$76975761()) != var18_5) ** continue;
                            return var18_5;
                        }
                        onProgress.invoke((Object)("\u2705 Lote de " + target + " completado."));
                        if (!var4_7.hasNext()) break;
                        target = (String)var4_7.next();
                        lastId = 0;
                        hasMore = 1;
                        limit = Intrinsics.areEqual((Object)target, (Object)"episode") != false || Intrinsics.areEqual((Object)target, (Object)"player") != false ? 10000 : 5000;
                        pageCount = 1;
                    }
                    $this$performBulkSync_gIAlu_s_u24lambda_u240._syncState.setValue((Object)SyncState.Success.INSTANCE);
                    $this$performBulkSync_gIAlu_s_u24lambda_u240 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
lbl252:
                // 2 sources

                var1_1 = $this$performBulkSync_gIAlu_s_u24lambda_u240;
                v2 = Result.exceptionOrNull-impl((Object)var1_1);
                if (v2 == null) return var1_1;
                e = v2;
                e = v2;
                this._syncState.setValue((Object)new SyncState.Error(ApiErrorPolicyKt.toUserFacingMessage((Throwable)var2_8, "No se pudo completar la sincronizaci\u00f3n")));
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getCursors$72b156b5$6dd89667() {
        void var1_4;
        void var3_6;
        void var2_5;
        int lastAnimeId;
        int lastEpisodeId;
        Object object;
        block6: {
            block5: {
                object = (com.darkdeveloper.kawaiianimes.db.episode.GetMaxUpdatedAt)this.database.getEpisodeQueries().getMaxUpdatedAt().executeAsOneOrNull();
                if (object == null || (object = ((com.darkdeveloper.kawaiianimes.db.episode.GetMaxUpdatedAt)object).getMAX()) == null) break block5;
                Object object2 = object;
                Object object3 = object;
                if ((object = !StringsKt.isBlank((CharSequence)((CharSequence)object)) ? object2 : null) != null) break block6;
            }
            object = "1970-01-01";
        }
        Object lastEpisodeUpdatedAt = object;
        Object object4 = (com.darkdeveloper.kawaiianimes.db.episode.GetMaxIdAtUpdatedAt)this.database.getEpisodeQueries().getMaxIdAtUpdatedAt((String)lastEpisodeUpdatedAt).executeAsOneOrNull();
        int n = lastEpisodeId = object4 != null && (object4 = ((com.darkdeveloper.kawaiianimes.db.episode.GetMaxIdAtUpdatedAt)object4).getMAX()) != null ? (Integer)object4 : 0;
        Object object5 = (com.darkdeveloper.kawaiianimes.db.anime.GetMaxUpdatedAt)this.database.getAnimeQueries().getMaxUpdatedAt().executeAsOneOrNull();
        if (object5 == null || (object5 = ((com.darkdeveloper.kawaiianimes.db.anime.GetMaxUpdatedAt)object5).getMAX()) == null) {
            object5 = "1970-01-01";
        }
        Object lastAnimeUpdatedAt = object5;
        Object object6 = (GetMaxIdAtUpdatedAt)this.database.getAnimeQueries().getMaxIdAtUpdatedAt((String)lastAnimeUpdatedAt).executeAsOneOrNull();
        int n2 = lastAnimeId = object6 != null && (object6 = ((GetMaxIdAtUpdatedAt)object6).getMAX()) != null ? (Integer)object6 : 0;
        Object object7 = (GetMaxUpdatedAt)this.database.getPlayerQueries().getMaxUpdatedAt().executeAsOneOrNull();
        if (object7 == null || (object7 = ((GetMaxUpdatedAt)object7).getMAX()) == null) {
            object7 = "1970-01-01";
        }
        Object lastPlayerUpdatedAt = object7;
        Object object8 = (com.darkdeveloper.kawaiianimes.db.player.GetMaxIdAtUpdatedAt)this.database.getPlayerQueries().getMaxIdAtUpdatedAt((String)lastPlayerUpdatedAt).executeAsOneOrNull();
        int lastPlayerId = object8 != null && (object8 = ((com.darkdeveloper.kawaiianimes.db.player.GetMaxIdAtUpdatedAt)object8).getMAX()) != null ? (Integer)object8 : 0;
        return new SyncCursors((int)var2_5, (String)var3_6, lastAnimeId, (String)lastPlayerUpdatedAt, lastPlayerId, (String)var1_4);
    }

    @Override
    public final Object saveCursors$5c753323$447a550c() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$saveCatalogPage(SyncRepositoryImpl $this, SyncResponseDto response2, Continuation $completion) {
        void var2_2;
        return $this.saveCatalogPage(null, (Continuation<? super Unit>)var2_2);
    }
}

