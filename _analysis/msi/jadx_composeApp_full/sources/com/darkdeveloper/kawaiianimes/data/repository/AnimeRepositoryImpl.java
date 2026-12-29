package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import com.darkdeveloper.kawaiianimes.db.AnimeQueries;
import com.darkdeveloper.kawaiianimes.db.CountByAnimeIds;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.SelectLanguagesForAnimes;
import com.darkdeveloper.kawaiianimes.db.SelectSearchCandidates;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0011H\u0016J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0002JK\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\r0\u0011H\u0016J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00112\u0006\u0010%\u001a\u00020\u0017H\u0016J\u001c\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u001c\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J\u001c\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u00100\u001a\u00020\u0017H\u0016J \u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r020\u0011H\u0016J\u001c\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J$\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u00107\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0017H\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u00109\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010:J.\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0096@¢\u0006\u0002\u0010\u000fJ4\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u00109\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010@J\"\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u001e\u0010C\u001a\u00020D2\u0006\u00109\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010FJ\u001c\u0010G\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0003\u0010\u0000¨\u0006I"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;)V", "queries", "Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "getQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "withEpisodeCounts", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAnimes", "Lkotlinx/coroutines/flow/Flow;", "searchAnimes", "query", "", "loadOrderedAnimesByIds", "orderedIds", "", "searchAdvanced", "type", "status", "year", "genre", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "searchWithFilters", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimeById", "id", "getAnimesByGenre", "getAnimesByStatus", "getAnimesByType", "getRecentAnimes", "limit", "getNewAnimes", "getMostViewed", "getPopular", "getMovies", "getCalendar", "broadcastDay", "getCalendarWeek", "", "getWithLatino", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "getWithCastellano", "getWithLanguage", "language", "getLanguagesForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguagesForAnimes", "animeIds", "getRecommendations", "genre1", "genre2", "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelatedAnimes", "ids", "setViewsAnime", "", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertAnimes", "animes", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n49#2:429\n51#2:433\n49#2:434\n51#2:438\n49#2:439\n51#2:443\n49#2:470\n51#2:474\n49#2:475\n51#2:479\n49#2:480\n51#2:484\n49#2:485\n51#2:489\n49#2:490\n51#2:494\n49#2:495\n51#2:499\n49#2:500\n51#2:504\n49#2:505\n51#2:509\n49#2:510\n51#2:514\n49#2:515\n51#2:519\n49#2:520\n51#2:524\n49#2:525\n51#2:529\n49#2:530\n51#2:534\n49#2:535\n51#2:539\n45#3:430\n49#3:432\n45#3:435\n49#3:437\n45#3:440\n49#3:442\n45#3:471\n49#3:473\n45#3:476\n49#3:478\n45#3:481\n49#3:483\n45#3:486\n49#3:488\n45#3:491\n49#3:493\n45#3:496\n49#3:498\n45#3:501\n49#3:503\n45#3:506\n49#3:508\n45#3:511\n49#3:513\n45#3:516\n49#3:518\n45#3:521\n49#3:523\n45#3:526\n49#3:528\n45#3:531\n49#3:533\n45#3:536\n49#3:538\n105#4:431\n105#4:436\n105#4:441\n105#4:472\n105#4:477\n105#4:482\n105#4:487\n105#4:492\n105#4:497\n105#4:502\n105#4:507\n105#4:512\n105#4:517\n105#4:522\n105#4:527\n105#4:532\n105#4:537\n1550#5:444\n1639#5,5:445\n1379#5,2:450\n1408#5,4:452\n1801#5,10:456\n2199#5:466\n2200#5:468\n1811#5:469\n2199#5,2:540\n1#6:467\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n*L\n66#1:429\n66#1:433\n73#1:434\n73#1:438\n82#1:439\n82#1:443\n125#1:470\n125#1:474\n129#1:475\n129#1:479\n233#1:480\n233#1:484\n241#1:485\n241#1:489\n247#1:490\n247#1:494\n253#1:495\n253#1:499\n261#1:500\n261#1:504\n267#1:505\n267#1:509\n273#1:510\n273#1:514\n279#1:515\n279#1:519\n285#1:520\n285#1:524\n291#1:525\n291#1:529\n297#1:530\n297#1:534\n311#1:535\n311#1:539\n66#1:430\n66#1:432\n73#1:435\n73#1:437\n82#1:440\n82#1:442\n125#1:471\n125#1:473\n129#1:476\n129#1:478\n233#1:481\n233#1:483\n241#1:486\n241#1:488\n247#1:491\n247#1:493\n253#1:496\n253#1:498\n261#1:501\n261#1:503\n267#1:506\n267#1:508\n273#1:511\n273#1:513\n279#1:516\n279#1:518\n285#1:521\n285#1:523\n291#1:526\n291#1:528\n297#1:531\n297#1:533\n311#1:536\n311#1:538\n66#1:431\n73#1:436\n82#1:441\n125#1:472\n129#1:477\n233#1:482\n241#1:487\n247#1:492\n253#1:497\n261#1:502\n267#1:507\n273#1:512\n279#1:517\n285#1:522\n291#1:527\n297#1:532\n311#1:537\n105#1:444\n105#1:445,5\n106#1:450,2\n106#1:452,4\n107#1:456,10\n107#1:466\n107#1:468\n107#1:469\n402#1:540,2\n107#1:467\n*E\n"})
public final class AnimeRepositoryImpl implements AnimeRepository {
    private final KawaiiDatabase database;
    private final KawaiiApiService apiService;

    @JvmField
    private static int $stable;

    static {
        int i = KawaiiApiService.$stable;
    }

    public AnimeRepositoryImpl(KawaiiDatabase database, KawaiiApiService apiService) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.database = database;
        this.apiService = apiService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimeQueries getQueries() {
        return this.database.getAnimeQueries();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$withEpisodeCounts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$withEpisodeCounts$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$withEpisodeCounts$2", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$withEpisodeCounts$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n1745#2:429\n1820#2,3:430\n1550#2:433\n1639#2,5:434\n1364#2,2:439\n1441#2,4:441\n1745#2:445\n1820#2,3:446\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$withEpisodeCounts$2\n*L\n50#1:429\n50#1:430,3\n53#1:433\n53#1:434,5\n56#1:439,2\n56#1:441,4\n57#1:445\n57#1:446,3\n*E\n"})
    static final class C01372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object> {
        private int label;
        private /* synthetic */ List<Anime> $this_withEpisodeCounts;
        private /* synthetic */ AnimeRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01372(List<Anime> list, AnimeRepositoryImpl $receiver, Continuation<? super C01372> continuation) {
            super(2, continuation);
            this.$this_withEpisodeCounts = list;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C01372(this.$this_withEpisodeCounts, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (this.$this_withEpisodeCounts.isEmpty()) {
                return this.$this_withEpisodeCounts;
            }
            Iterable $this$map$iv = this.$this_withEpisodeCounts;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Anime p0 = (Anime) item$iv$iv;
                destination$iv$iv.add(Boxing.boxInt(p0.getId()));
            }
            Iterable<List> $this$flatMap$iv = CollectionsKt.chunked(CollectionsKt.distinct((List) destination$iv$iv), 500);
            AnimeRepositoryImpl animeRepositoryImpl = this.this$0;
            Collection destination$iv$iv2 = new ArrayList();
            for (List animeIds : $this$flatMap$iv) {
                Iterable list$iv$iv = animeRepositoryImpl.database.getEpisodeQueries().countByAnimeIds(animeIds).executeAsList();
                CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
            }
            Iterable $this$associate$iv = (List) destination$iv$iv2;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associate$iv) {
                CountByAnimeIds it = (CountByAnimeIds) element$iv$iv;
                Pair pair = TuplesKt.to(Boxing.boxInt(it.getAnime_id()), Boxing.boxInt((int) it.getEpisode_count()));
                destination$iv$iv3.put(pair.getFirst(), pair.getSecond());
            }
            Iterable $this$map$iv2 = this.$this_withEpisodeCounts;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Anime anime = (Anime) item$iv$iv2;
                Integer num = (Integer) destination$iv$iv3.get(Boxing.boxInt(anime.getId()));
                destination$iv$iv4.add(Anime.copy$default$2e12549b(anime, 0, null, null, null, null, null, null, null, null, null, null, 0.0d, null, 0, null, null, null, 0L, null, num != null ? num.intValue() : 0, 524287));
            }
            return (List) destination$iv$iv4;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final Object withEpisodeCounts(List<Anime> list, Continuation<? super List<Anime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C01372(list, this, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> observeAnimes() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectAll()), Dispatchers.getIO());
        return new AnimeRepositoryImpl$observeAnimes$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> searchAnimes(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (StringsKt.isBlank(query)) {
            Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().searchByName(query, query)), Dispatchers.getIO());
            return new AnimeRepositoryImpl$searchAnimes$$inlined$map$1($this$unsafeTransform$iv$iv, this);
        }
        Flow $this$unsafeTransform$iv$iv2 = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectSearchCandidates(null, null, null, null)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$searchAnimes$$inlined$map$2($this$unsafeTransform$iv$iv2, query, this);
    }

    private final List<Anime> loadOrderedAnimesByIds(List<Integer> orderedIds) {
        if (orderedIds.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable<List> $this$flatMapTo$iv$iv = CollectionsKt.chunked(CollectionsKt.distinct(orderedIds), 500);
        Collection destination$iv$iv = new ArrayList();
        for (List ids : $this$flatMapTo$iv$iv) {
            Iterable list$iv$iv = getQueries().selectByIds(ids).executeAsList();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$associateBy$iv = (List) destination$iv$iv;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            AnimeEntity it = (AnimeEntity) element$iv$iv;
            destination$iv$iv2.put(Integer.valueOf(it.getId()), element$iv$iv);
        }
        List<Integer> $this$mapNotNullTo$iv$iv = orderedIds;
        Collection destination$iv$iv3 = new ArrayList();
        Iterator it2 = $this$mapNotNullTo$iv$iv.iterator();
        while (it2.hasNext()) {
            int id = ((Number) it2.next()).intValue();
            AnimeEntity animeEntity = (AnimeEntity) destination$iv$iv2.get(Integer.valueOf(id));
            Anime domain = animeEntity != null ? EntityMappersKt.toDomain(animeEntity) : null;
            if (domain != null) {
                destination$iv$iv3.add(domain);
            }
        }
        return (List) destination$iv$iv3;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> searchAdvanced(String query, String type, Integer status, String year, String genre) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().searchAdvanced(query, type, status, year, genre)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$searchAdvanced$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<AnimeRecommendationCandidate>> observeRecommendationCandidates() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectRecommendationCandidates()), Dispatchers.getIO());
        return new AnimeRepositoryImpl$observeRecommendationCandidates$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchWithFilters$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchWithFilters$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {189, 221}, nl = {190, 223}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"}, n = {"firstGenre", "extraGenres", "candidateRows", "genreFilteredRows", "rankedIds", "firstGenre", "extraGenres", "baseResults", "afterGenres"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchWithFilters$2", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchWithFilters$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n777#2:429\n873#2:430\n1745#2:431\n1820#2,3:432\n777#2:435\n873#2,2:436\n1945#2,2:438\n2091#2,3:440\n1947#2:443\n874#2:444\n1745#2:445\n1820#2,3:446\n777#2:449\n873#2:450\n1945#2,3:451\n874#2:454\n1745#2:455\n1820#2,3:456\n777#2:459\n873#2:460\n1945#2,2:461\n2091#2,3:463\n1947#2:466\n874#2:467\n1745#2:468\n1820#2,3:469\n777#2:472\n873#2:473\n1945#2,3:474\n874#2:477\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchWithFilters$2\n*L\n159#1:429\n159#1:430\n162#1:431\n162#1:432,3\n163#1:435\n163#1:436,2\n165#1:438,2\n166#1:440,3\n165#1:443\n159#1:444\n175#1:445\n175#1:446,3\n190#1:449\n190#1:450\n192#1:451,3\n190#1:454\n205#1:455\n205#1:456,3\n208#1:459\n208#1:460\n209#1:461,2\n210#1:463,3\n209#1:466\n208#1:467\n221#1:468\n221#1:469,3\n223#1:472\n223#1:473\n225#1:474,3\n223#1:477\n*E\n"})
    static final class C01362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private int label;
        private /* synthetic */ FilterOptions $filters;
        private /* synthetic */ AnimeRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01362(FilterOptions $filters, AnimeRepositoryImpl $receiver, Continuation<? super C01362> continuation) {
            super(2, continuation);
            this.$filters = $filters;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C01362(this.$filters, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:162:0x0709  */
        /* JADX WARN: Code duplicated, block: B:164:0x072e  */
        /* JADX WARN: Code duplicated, block: B:165:0x0734  */
        /* JADX WARN: Code duplicated, block: B:170:0x075b  */
        /* JADX WARN: Code duplicated, block: B:173:0x076e  */
        /* JADX WARN: Code duplicated, block: B:203:0x045e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x03cf A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:208:0x045a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:209:0x0456 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:210:? A[LOOP:7: B:96:0x0433->B:210:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:227:0x078f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:229:0x06ff A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:231:0x078b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:232:0x0787 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:233:? A[LOOP:14: B:171:0x0764->B:233:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x03d9  */
        /* JADX WARN: Code duplicated, block: B:89:0x03fe  */
        /* JADX WARN: Code duplicated, block: B:90:0x0404  */
        /* JADX WARN: Code duplicated, block: B:95:0x042b  */
        /* JADX WARN: Code duplicated, block: B:98:0x043c  */
        public final Object invokeSuspend(Object $result) {
            List afterGenres;
            Object languagesForAnimes;
            List<Integer> list;
            Object languagesForAnimes2;
            Map languageMap;
            FilterOptions filterOptions;
            Collection destination$iv$iv;
            List list2;
            Set setEmptySet;
            Collection animeLanguages;
            Iterable $this$all$iv;
            Iterator it;
            String required;
            boolean z;
            Map languageMap2;
            FilterOptions filterOptions2;
            Collection destination$iv$iv2;
            List<Integer> list3;
            List list4;
            Set setEmptySet2;
            Collection animeLanguages2;
            Iterable $this$all$iv2;
            Iterator it2;
            String required2;
            boolean z2;
            List list5;
            boolean z3;
            boolean z4;
            Iterable iterable;
            Iterable iterableEmptyList;
            boolean z5;
            boolean z6;
            Iterable iterableSplit$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String firstGenre = (String) CollectionsKt.firstOrNull(this.$filters.getGenres());
                    Iterable extraGenres = this.$filters.getGenres().size() > 1 ? CollectionsKt.drop(this.$filters.getGenres(), 1) : CollectionsKt.emptyList();
                    if (!(!StringsKt.isBlank(this.$filters.getQuery()))) {
                        Iterable $this$map$iv = this.this$0.getQueries().searchAdvanced(null, this.$filters.getType(), this.$filters.getStatus(), this.$filters.getYear(), firstGenre).executeAsList();
                        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            AnimeEntity it3 = (AnimeEntity) item$iv$iv;
                            destination$iv$iv3.add(EntityMappersKt.toDomain(it3));
                        }
                        List baseResults = (List) destination$iv$iv3;
                        if (!((Collection) extraGenres).isEmpty()) {
                            List $this$filterTo$iv$iv = baseResults;
                            Collection destination$iv$iv4 = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                Anime anime = (Anime) element$iv$iv;
                                Iterable $this$all$iv3 = extraGenres;
                                if (($this$all$iv3 instanceof Collection) && ((Collection) $this$all$iv3).isEmpty()) {
                                    z4 = true;
                                } else {
                                    Iterator it4 = $this$all$iv3.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            String genre = (String) it4.next();
                                            Iterable $this$any$iv = anime.getGenres();
                                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                                z3 = false;
                                            } else {
                                                Iterator it5 = $this$any$iv.iterator();
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        z3 = false;
                                                    } else if (StringsKt.contains((String) it5.next(), genre, true)) {
                                                        z3 = true;
                                                    }
                                                }
                                            }
                                            if (!z3) {
                                                z4 = false;
                                            }
                                        } else {
                                            z4 = true;
                                        }
                                    }
                                }
                                if (z4) {
                                    destination$iv$iv4.add(element$iv$iv);
                                }
                            }
                            list5 = (List) destination$iv$iv4;
                        } else {
                            list5 = baseResults;
                        }
                        afterGenres = list5;
                        if (this.$filters.getLanguages().isEmpty() || afterGenres.isEmpty()) {
                            return afterGenres;
                        }
                        AnimeRepositoryImpl animeRepositoryImpl = this.this$0;
                        List $this$map$iv2 = afterGenres;
                        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            Anime it6 = (Anime) item$iv$iv2;
                            destination$iv$iv5.add(Boxing.boxInt(it6.getId()));
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(firstGenre);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(extraGenres);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(baseResults);
                        this.L$3 = afterGenres;
                        this.label = 2;
                        languagesForAnimes = animeRepositoryImpl.getLanguagesForAnimes((List) destination$iv$iv5, (Continuation) this);
                        if (languagesForAnimes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        languageMap = (Map) languagesForAnimes;
                        Iterable $this$filter$iv = afterGenres;
                        filterOptions = this.$filters;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv) {
                            Anime anime2 = (Anime) element$iv$iv2;
                            list2 = (List) languageMap.get(Boxing.boxInt(anime2.getId()));
                            if (list2 != null) {
                                setEmptySet = list2;
                            } else {
                                setEmptySet = SetsKt.emptySet();
                            }
                            animeLanguages = setEmptySet;
                            $this$all$iv = filterOptions.getLanguages();
                            if (($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                                it = $this$all$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        required = (String) it.next();
                                        if (!animeLanguages.contains(required)) {
                                            z = false;
                                        }
                                    } else {
                                        z = true;
                                    }
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        return (List) destination$iv$iv;
                    }
                    Iterable candidateRows = this.this$0.getQueries().selectSearchCandidates(this.$filters.getType(), this.$filters.getStatus(), this.$filters.getYear(), firstGenre).executeAsList();
                    if (!((Collection) extraGenres).isEmpty()) {
                        Iterable $this$filterTo$iv$iv2 = candidateRows;
                        Collection destination$iv$iv6 = new ArrayList();
                        for (Object element$iv$iv3 : $this$filterTo$iv$iv2) {
                            String genres = ((SelectSearchCandidates) element$iv$iv3).getGenres();
                            if (genres == null || (iterableSplit$default = StringsKt.split$default(genres, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                                iterableEmptyList = null;
                            } else {
                                Iterable $this$map$iv3 = iterableSplit$default;
                                Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                                for (Object item$iv$iv3 : $this$map$iv3) {
                                    String p0 = (String) item$iv$iv3;
                                    destination$iv$iv7.add(StringsKt.trim(p0).toString());
                                }
                                Iterable $this$filterTo$iv$iv3 = (List) destination$iv$iv7;
                                Collection destination$iv$iv8 = new ArrayList();
                                for (Object element$iv$iv4 : $this$filterTo$iv$iv3) {
                                    if (((String) element$iv$iv4).length() > 0) {
                                        destination$iv$iv8.add(element$iv$iv4);
                                    }
                                }
                                iterableEmptyList = (List) destination$iv$iv8;
                            }
                            if (iterableEmptyList == null) {
                                iterableEmptyList = CollectionsKt.emptyList();
                            }
                            Iterable rowGenres = iterableEmptyList;
                            Iterable $this$all$iv4 = extraGenres;
                            if (($this$all$iv4 instanceof Collection) && ((Collection) $this$all$iv4).isEmpty()) {
                                z6 = true;
                            } else {
                                Iterator it7 = $this$all$iv4.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        String requiredGenre = (String) it7.next();
                                        Iterable $this$any$iv2 = rowGenres;
                                        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                                            z5 = false;
                                        } else {
                                            Iterator it8 = $this$any$iv2.iterator();
                                            while (true) {
                                                if (!it8.hasNext()) {
                                                    z5 = false;
                                                } else if (StringsKt.contains((String) it8.next(), requiredGenre, true)) {
                                                    z5 = true;
                                                }
                                            }
                                        }
                                        if (!z5) {
                                            z6 = false;
                                        }
                                    } else {
                                        z6 = true;
                                    }
                                }
                            }
                            if (z6) {
                                destination$iv$iv6.add(element$iv$iv3);
                            }
                        }
                        iterable = (List) destination$iv$iv6;
                    } else {
                        iterable = candidateRows;
                    }
                    Iterable genreFilteredRows = iterable;
                    AnimeSearchMatcher animeSearchMatcher = AnimeSearchMatcher.INSTANCE;
                    String query = this.$filters.getQuery();
                    Iterable $this$map$iv4 = genreFilteredRows;
                    Collection destination$iv$iv9 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    for (Object item$iv$iv4 : $this$map$iv4) {
                        SelectSearchCandidates row = (SelectSearchCandidates) item$iv$iv4;
                        destination$iv$iv9.add(new AnimeSearchMatcher.SearchCandidate(row.getId(), row.getName(), row.getName_alternative(), row.getViews()));
                    }
                    List<Integer> listRankCandidates = animeSearchMatcher.rankCandidates(query, (List) destination$iv$iv9);
                    list = listRankCandidates;
                    if (listRankCandidates.isEmpty()) {
                        return CollectionsKt.emptyList();
                    }
                    if (this.$filters.getLanguages().isEmpty()) {
                        list3 = list;
                    } else {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(firstGenre);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(extraGenres);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(candidateRows);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(genreFilteredRows);
                        this.L$4 = list;
                        this.label = 1;
                        languagesForAnimes2 = this.this$0.getLanguagesForAnimes(list, (Continuation) this);
                        if (languagesForAnimes2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        languageMap2 = (Map) languagesForAnimes2;
                        Iterable $this$filter$iv2 = list;
                        filterOptions2 = this.$filters;
                        destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv5 : $this$filter$iv2) {
                            int id = ((Number) element$iv$iv5).intValue();
                            list4 = (List) languageMap2.get(Boxing.boxInt(id));
                            if (list4 != null) {
                                setEmptySet2 = list4;
                            } else {
                                setEmptySet2 = SetsKt.emptySet();
                            }
                            animeLanguages2 = setEmptySet2;
                            $this$all$iv2 = filterOptions2.getLanguages();
                            if (($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
                                it2 = $this$all$iv2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        required2 = (String) it2.next();
                                        if (!animeLanguages2.contains(required2)) {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = true;
                                    }
                                }
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                destination$iv$iv2.add(element$iv$iv5);
                            }
                        }
                        list3 = (List) destination$iv$iv2;
                    }
                    return AnimeRepositoryImpl.access$loadOrderedAnimesByIds(this.this$0, list3);
                case 1:
                    list = (List) this.L$4;
                    ResultKt.throwOnFailure($result);
                    languagesForAnimes2 = $result;
                    languageMap2 = (Map) languagesForAnimes2;
                    Iterable $this$filter$iv3 = list;
                    filterOptions2 = this.$filters;
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        int id2 = ((Number) element$iv$iv5).intValue();
                        list4 = (List) languageMap2.get(Boxing.boxInt(id2));
                        if (list4 != null) {
                            setEmptySet2 = list4;
                        } else {
                            setEmptySet2 = SetsKt.emptySet();
                        }
                        animeLanguages2 = setEmptySet2;
                        $this$all$iv2 = filterOptions2.getLanguages();
                        if ($this$all$iv2 instanceof Collection) {
                            it2 = $this$all$iv2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    required2 = (String) it2.next();
                                    if (!animeLanguages2.contains(required2)) {
                                        z2 = false;
                                    }
                                } else {
                                    z2 = true;
                                }
                            }
                        } else {
                            it2 = $this$all$iv2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    required2 = (String) it2.next();
                                    if (!animeLanguages2.contains(required2)) {
                                        z2 = false;
                                    }
                                } else {
                                    z2 = true;
                                }
                            }
                        }
                        if (z2) {
                            destination$iv$iv2.add(element$iv$iv5);
                        }
                    }
                    list3 = (List) destination$iv$iv2;
                    return AnimeRepositoryImpl.access$loadOrderedAnimesByIds(this.this$0, list3);
                case 2:
                    afterGenres = (List) this.L$3;
                    ResultKt.throwOnFailure($result);
                    languagesForAnimes = $result;
                    languageMap = (Map) languagesForAnimes;
                    Iterable $this$filter$iv4 = afterGenres;
                    filterOptions = this.$filters;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        Anime anime3 = (Anime) element$iv$iv2;
                        list2 = (List) languageMap.get(Boxing.boxInt(anime3.getId()));
                        if (list2 != null) {
                            setEmptySet = list2;
                        } else {
                            setEmptySet = SetsKt.emptySet();
                        }
                        animeLanguages = setEmptySet;
                        $this$all$iv = filterOptions.getLanguages();
                        if ($this$all$iv instanceof Collection) {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    required = (String) it.next();
                                    if (!animeLanguages.contains(required)) {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        } else {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    required = (String) it.next();
                                    if (!animeLanguages.contains(required)) {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    return (List) destination$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object searchWithFilters(FilterOptions filters, Continuation<? super List<Anime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C01362(filters, this, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<Anime> getAnimeById(int id) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToOneOrNull(FlowQuery.toFlow(getQueries().selectById(id)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getAnimeById$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getAnimesByGenre(String genre) {
        Intrinsics.checkNotNullParameter(genre, "genre");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectByGenre(genre)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getAnimesByGenre$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getAnimesByStatus(int status) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectByStatus(status)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getAnimesByStatus$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getAnimesByType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectByType(type)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getAnimesByType$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getRecentAnimes(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectRecent(limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getRecentAnimes$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getNewAnimes(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectNew(limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getNewAnimes$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getMostViewed(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectMostViewed(limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getMostViewed$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getPopular(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectPopular(limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getPopular$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getMovies(int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectMovies(limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getMovies$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<Anime>> getCalendar(int broadcastDay) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectByBroadcast(broadcastDay)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getCalendar$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<Map<Integer, List<Anime>>> getCalendarWeek() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectCalendarWeek()), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getCalendarWeek$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<AnimeWithCount>> getWithLatino(int limit) {
        return getWithLanguage("1", limit);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Flow<List<AnimeWithCount>> getWithCastellano(int limit) {
        return getWithLanguage("2", limit);
    }

    private final Flow<List<AnimeWithCount>> getWithLanguage(String language, int limit) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getQueries().selectWithLanguage(language, limit)), Dispatchers.getIO());
        return new AnimeRepositoryImpl$getWithLanguage$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getLanguagesForAnime$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getLanguagesForAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getLanguagesForAnime$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int $animeId, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeRepositoryImpl.this.new AnonymousClass2(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<String>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return AnimeRepositoryImpl.this.getQueries().selectLanguagesForAnime(this.$animeId).executeAsList();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object getLanguagesForAnime(int animeId, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(animeId, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getLanguagesForAnimes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getLanguagesForAnimes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getLanguagesForAnimes$2", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getLanguagesForAnimes$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,428:1\n1550#2:429\n1639#2,5:430\n1684#2:435\n1716#2,3:436\n1719#2,3:446\n460#3,7:439\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getLanguagesForAnimes$2\n*L\n358#1:429\n358#1:430,5\n359#1:435\n359#1:436,3\n359#1:446,3\n359#1:439,7\n*E\n"})
    static final class C01332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends List<? extends String>>>, Object> {
        private int label;
        private /* synthetic */ List<Integer> $animeIds;
        private /* synthetic */ AnimeRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01332(List<Integer> list, AnimeRepositoryImpl $receiver, Continuation<? super C01332> continuation) {
            super(2, continuation);
            this.$animeIds = list;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C01332(this.$animeIds, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Map<Integer, ? extends List<String>>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (this.$animeIds.isEmpty()) {
                return MapsKt.emptyMap();
            }
            Iterable<List> $this$flatMap$iv = CollectionsKt.chunked(CollectionsKt.distinct(this.$animeIds), 500);
            AnimeRepositoryImpl animeRepositoryImpl = this.this$0;
            Collection destination$iv$iv = new ArrayList();
            for (List ids : $this$flatMap$iv) {
                Iterable list$iv$iv = animeRepositoryImpl.getQueries().selectLanguagesForAnimes(ids).executeAsList();
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            Iterable $this$groupByTo$iv$iv = (List) destination$iv$iv;
            Map destination$iv$iv2 = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                Integer numBoxInt = Boxing.boxInt(((SelectLanguagesForAnimes) element$iv$iv).getAnime_id());
                Object obj = destination$iv$iv2.get(numBoxInt);
                Object value$iv$iv$iv = obj;
                if (obj == null) {
                    value$iv$iv$iv = new ArrayList();
                    destination$iv$iv2.put(numBoxInt, value$iv$iv$iv);
                }
                SelectLanguagesForAnimes it = (SelectLanguagesForAnimes) element$iv$iv;
                ((List) value$iv$iv$iv).add(it.getLanguage());
            }
            return destination$iv$iv2;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object getLanguagesForAnimes(List<Integer> list, Continuation<? super Map<Integer, ? extends List<String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C01332(list, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getRecommendations$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRecommendations$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getRecommendations$2", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRecommendations$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n1745#2:429\n1820#2,3:430\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRecommendations$2\n*L\n373#1:429\n373#1:430,3\n*E\n"})
    static final class C01342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ String $genre1;
        private /* synthetic */ String $genre2;
        private /* synthetic */ int $limit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01342(int $animeId, String $genre1, String $genre2, int $limit, Continuation<? super C01342> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$genre1 = $genre1;
            this.$genre2 = $genre2;
            this.$limit = $limit;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AnimeRepositoryImpl.this.new C01342(this.$animeId, this.$genre1, this.$genre2, this.$limit, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Iterable $this$map$iv = AnimeRepositoryImpl.this.getQueries().selectRecommendations(this.$animeId, this.$genre1, this.$genre2, this.$limit).executeAsList();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AnimeEntity it = (AnimeEntity) item$iv$iv;
                destination$iv$iv.add(EntityMappersKt.toDomain(it));
            }
            return (List) destination$iv$iv;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object getRecommendations(int animeId, String genre1, String genre2, int limit, Continuation<? super List<Anime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C01342(animeId, genre1, genre2, limit, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getRelatedAnimes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRelatedAnimes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getRelatedAnimes$2", v = 2)
    @SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRelatedAnimes$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n1745#2:429\n1820#2,3:430\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getRelatedAnimes$2\n*L\n381#1:429\n381#1:430,3\n*E\n"})
    static final class C01352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object> {
        private int label;
        private /* synthetic */ List<Integer> $ids;
        private /* synthetic */ AnimeRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01352(List<Integer> list, AnimeRepositoryImpl $receiver, Continuation<? super C01352> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C01352(this.$ids, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (this.$ids.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = this.this$0.getQueries().selectByIds(this.$ids).executeAsList();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AnimeEntity it = (AnimeEntity) item$iv$iv;
                destination$iv$iv.add(EntityMappersKt.toDomain(it));
            }
            return (List) destination$iv$iv;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object getRelatedAnimes(List<Integer> list, Continuation<? super List<Anime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C01352(list, this, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object setViewsAnime(int animeId, int episodeId, Continuation<? super Unit> continuation) {
        Object viewsAnime = this.apiService.setViewsAnime(animeId, episodeId, continuation);
        return viewsAnime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? viewsAnime : Unit.INSTANCE;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository
    public final Object upsertAnimes$b54a7a$83f29b(List<Anime> list) {
        Transacter.DefaultImpls.transaction$default(this.database, false, (v2) -> {
            return upsertAnimes$lambda$0(r2, r3, v2);
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit upsertAnimes$lambda$0(List $animes, AnimeRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        Iterator it = $animes.iterator();
        while (it.hasNext()) {
            Anime anime = (Anime) it.next();
            this$0.getQueries().upsert(Integer.valueOf(anime.getId()), anime.getName(), anime.getNameAlternative(), anime.getPoster(), anime.getBanner(), anime.getOverview(), anime.getAired(), anime.getType().getValue(), anime.getStatus().getValue(), CollectionsKt.joinToString$default(anime.getGenres(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), anime.getRating(), anime.getVoteAverage(), anime.getSeason(), anime.getBroadcast(), anime.getPrequel(), anime.getSequel(), CollectionsKt.joinToString$default(anime.getRelatedIds(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), anime.getViews(), anime.getUpdatedAt());
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$loadOrderedAnimesByIds(AnimeRepositoryImpl $this, List orderedIds) {
        if (orderedIds.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List listChunked = CollectionsKt.chunked(CollectionsKt.distinct(orderedIds), 500);
        ArrayList arrayList = new ArrayList();
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, $this.getQueries().selectByIds((List) it.next()).executeAsList());
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj : arrayList2) {
            linkedHashMap.put(Integer.valueOf(((AnimeEntity) obj).getId()), obj);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = orderedIds.iterator();
        while (it2.hasNext()) {
            AnimeEntity animeEntity = (AnimeEntity) linkedHashMap.get(Integer.valueOf(((Number) it2.next()).intValue()));
            Anime domain = animeEntity != null ? EntityMappersKt.toDomain(animeEntity) : null;
            if (domain != null) {
                arrayList3.add(domain);
            }
        }
        return arrayList3;
    }
}
