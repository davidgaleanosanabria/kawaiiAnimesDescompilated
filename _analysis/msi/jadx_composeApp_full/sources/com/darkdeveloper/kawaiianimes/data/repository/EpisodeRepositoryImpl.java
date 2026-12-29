package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import app.cash.sqldelight.db.QueryResult;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.PointUnlockedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.SelectByAnimeAndNumberWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Clock;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000fH\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00140\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140\u000f2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J \u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ \u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00142\u0006\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\"J \u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010$\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\"J\u001c\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0096@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010+\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010,\u001a\u00020-2\u0006\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rÊ\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000¨\u0006."}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;)V", "episodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "getEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "pointUnlockedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getPointUnlockedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getCalendarLatestEpisodes", "Lkotlinx/coroutines/flow/Flow;", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getEpisodesForAnime", "", "animeId", "getRecentEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "limit", "getEpisode", "number", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreviousEpisode", "currentNumber", "getNextEpisode", "getLanguagesForEpisode", "", "episodeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEpisodeWithAnime", "countEpisodesForAnime", "", "upsertEpisodes", "", "episodes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAdRewarded", "markPointUnlocked", "isPointUnlocked", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n49#2:169\n51#2:173\n49#2:174\n51#2:178\n49#2:179\n51#2:183\n45#3:170\n49#3:172\n45#3:175\n49#3:177\n45#3:180\n49#3:182\n105#4:171\n105#4:176\n105#4:181\n2199#5,2:184\n*S KotlinDebug\n*F\n+ 1 EpisodeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl\n*L\n33#1:169\n33#1:173\n39#1:174\n39#1:178\n51#1:179\n51#1:183\n33#1:170\n33#1:172\n39#1:175\n39#1:177\n51#1:180\n51#1:182\n33#1:171\n39#1:176\n51#1:181\n134#1:184,2\n*E\n"})
public final class EpisodeRepositoryImpl implements EpisodeRepository {
    private final KawaiiDatabase database;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markAdRewarded$1, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$markAdRewarded$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {147}, nl = {150}, i = {0}, s = {"I$0"}, n = {"episodeId"}, m = "markAdRewarded", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return EpisodeRepositoryImpl.this.markAdRewarded(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markPointUnlocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$markPointUnlocked$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {153}, nl = {159}, i = {0}, s = {"I$0"}, n = {"episodeId"}, m = "markPointUnlocked", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl", v = 2)
    static final class C02411 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C02411(Continuation<? super C02411> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return EpisodeRepositoryImpl.this.markPointUnlocked(0, (Continuation) this);
        }
    }

    public EpisodeRepositoryImpl(KawaiiDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.database = database;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EpisodeQueries getEpisodeQueries() {
        return this.database.getEpisodeQueries();
    }

    private final PointUnlockedEpisodeQueries getPointUnlockedEpisodeQueries() {
        return this.database.getPointUnlockedEpisodeQueries();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Flow<Map<Integer, Episode>> getCalendarLatestEpisodes() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getEpisodeQueries().selectCalendarLatestEpisodes()), Dispatchers.getIO());
        return new EpisodeRepositoryImpl$getCalendarLatestEpisodes$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Flow<List<Episode>> getEpisodesForAnime(int animeId) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getEpisodeQueries().selectByAnimeId(animeId)), Dispatchers.getIO());
        return new EpisodeRepositoryImpl$getEpisodesForAnime$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Flow<List<EpisodeWithAnime>> getRecentEpisodes(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getEpisodeQueries().selectRecentWithAnime(limit)), Dispatchers.getIO());
        return new EpisodeRepositoryImpl$getRecentEpisodes$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$getEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getEpisode$2", v = 2)
    static final class C02352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Episode>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02352(int $animeId, int $number, Continuation<? super C02352> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$number = $number;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02352(this.$animeId, this.$number, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Episode> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            EpisodeEntity episodeEntity = (EpisodeEntity) EpisodeRepositoryImpl.this.getEpisodeQueries().selectByAnimeAndNumber(this.$animeId, this.$number).executeAsOneOrNull();
            if (episodeEntity != null) {
                return EntityMappersKt.toDomain(episodeEntity);
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object getEpisode(int animeId, int number, Continuation<? super Episode> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02352(animeId, number, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getPreviousEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$getPreviousEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getPreviousEpisode$2", v = 2)
    static final class C02392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Episode>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $currentNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02392(int $animeId, int $currentNumber, Continuation<? super C02392> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$currentNumber = $currentNumber;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02392(this.$animeId, this.$currentNumber, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Episode> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            EpisodeEntity episodeEntity = (EpisodeEntity) EpisodeRepositoryImpl.this.getEpisodeQueries().selectPrevious(this.$animeId, this.$currentNumber).executeAsOneOrNull();
            if (episodeEntity != null) {
                return EntityMappersKt.toDomain(episodeEntity);
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object getPreviousEpisode(int animeId, int currentNumber, Continuation<? super Episode> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02392(animeId, currentNumber, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getNextEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$getNextEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getNextEpisode$2", v = 2)
    static final class C02382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Episode>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $currentNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02382(int $animeId, int $currentNumber, Continuation<? super C02382> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$currentNumber = $currentNumber;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02382(this.$animeId, this.$currentNumber, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Episode> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            EpisodeEntity episodeEntity = (EpisodeEntity) EpisodeRepositoryImpl.this.getEpisodeQueries().selectNext(this.$animeId, this.$currentNumber).executeAsOneOrNull();
            if (episodeEntity != null) {
                return EntityMappersKt.toDomain(episodeEntity);
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object getNextEpisode(int animeId, int currentNumber, Continuation<? super Episode> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02382(animeId, currentNumber, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getLanguagesForEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$getLanguagesForEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getLanguagesForEpisode$2", v = 2)
    static final class C02372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02372(int $episodeId, Continuation<? super C02372> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02372(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<String>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return EpisodeRepositoryImpl.this.getEpisodeQueries().selectLanguagesForEpisode(this.$episodeId).executeAsList();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object getLanguagesForEpisode(int episodeId, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02372(episodeId, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getEpisodeWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$getEpisodeWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getEpisodeWithAnime$2", v = 2)
    static final class C02362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EpisodeWithAnime>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02362(int $animeId, int $number, Continuation<? super C02362> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$number = $number;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02362(this.$animeId, this.$number, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super EpisodeWithAnime> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            SelectByAnimeAndNumberWithAnime row = (SelectByAnimeAndNumberWithAnime) EpisodeRepositoryImpl.this.getEpisodeQueries().selectByAnimeAndNumberWithAnime(this.$animeId, this.$number).executeAsOneOrNull();
            if (row != null) {
                return new EpisodeWithAnime(new Episode(row.getId(), row.getNumber(), row.getAnime_id(), row.getCreated_at(), false, row.getUpdated_at(), 16), row.getAnime_name(), row.getAnime_poster(), row.getAnime_banner());
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object getEpisodeWithAnime(int animeId, int number, Continuation<? super EpisodeWithAnime> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02362(animeId, number, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$countEpisodesForAnime$2, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$countEpisodesForAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$countEpisodesForAnime$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int $animeId, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new AnonymousClass2(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Long> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return EpisodeRepositoryImpl.this.getEpisodeQueries().countByAnime(this.$animeId).executeAsOne();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object countEpisodesForAnime(int animeId, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(animeId, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object upsertEpisodes$b54a7a$83f29b(List<Episode> list) {
        Transacter.DefaultImpls.transaction$default(this.database, false, (v2) -> {
            return upsertEpisodes$lambda$0(r2, r3, v2);
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit upsertEpisodes$lambda$0(List $episodes, EpisodeRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        Iterator it = $episodes.iterator();
        while (it.hasNext()) {
            Episode episode = (Episode) it.next();
            this$0.getEpisodeQueries().upsert(episode.getNumber(), episode.getAnimeId(), episode.getCreatedAt(), episode.getUpdatedAt(), episode.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markAdRewarded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$markAdRewarded$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lapp/cash/sqldelight/db/QueryResult;", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markAdRewarded$2", v = 2)
    static final class C02402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object> {
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02402(int $episodeId, Continuation<? super C02402> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02402(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return EpisodeRepositoryImpl.this.getEpisodeQueries().markAdRewarded(this.$episodeId);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object markAdRewarded(int episodeId, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
                CoroutineContext io = Dispatchers.getIO();
                C02402 c02402 = new C02402(episodeId, null);
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                anonymousClass3.I$0 = episodeId;
                anonymousClass1.label = 1;
                if (BuildersKt.withContext(io, c02402, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markPointUnlocked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$markPointUnlocked$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lapp/cash/sqldelight/db/QueryResult;", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$markPointUnlocked$2", v = 2)
    static final class C02422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object> {
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02422(int $episodeId, Continuation<? super C02422> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeRepositoryImpl.this.new C02422(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return EpisodeRepositoryImpl.access$getPointUnlockedEpisodeQueries(EpisodeRepositoryImpl.this).markPointUnlocked(Boxing.boxLong(this.$episodeId), Clock.System.INSTANCE.now().toEpochMilliseconds());
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object markPointUnlocked(int episodeId, Continuation<? super Unit> continuation) {
        C02411 c02411;
        if (continuation instanceof C02411) {
            C02411 c02412 = (C02411) continuation;
            c02411 = c02412;
            if ((c02412.label & Integer.MIN_VALUE) != 0) {
                c02411.label -= Integer.MIN_VALUE;
            } else {
                c02411 = new C02411(continuation);
            }
        } else {
            c02411 = new C02411(continuation);
        }
        Object $result = c02411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02411.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                C02422 c02422 = new C02422(episodeId, null);
                C02411 c02413 = c02411;
                c02413.I$0 = episodeId;
                c02411.label = 1;
                if (BuildersKt.withContext(io, c02422, c02413) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c02411.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository
    public final Object isPointUnlocked$7899b44e(int episodeId, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new EpisodeRepositoryImpl$isPointUnlocked$2(this, episodeId, null), continuation);
    }

    public static final /* synthetic */ PointUnlockedEpisodeQueries access$getPointUnlockedEpisodeQueries(EpisodeRepositoryImpl $this) {
        return $this.database.getPointUnlockedEpisodeQueries();
    }
}
