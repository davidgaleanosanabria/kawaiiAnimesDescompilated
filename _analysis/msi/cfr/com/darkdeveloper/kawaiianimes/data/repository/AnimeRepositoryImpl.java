/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Transacter
 *  app.cash.sqldelight.Transacter$DefaultImpls
 *  app.cash.sqldelight.TransactionWithoutReturn
 *  app.cash.sqldelight.coroutines.FlowQuery
 *  kotlin.Metadata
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getAnimeById$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getAnimesByGenre$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getAnimesByStatus$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getAnimesByType$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getCalendar$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getCalendarWeek$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getMostViewed$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getMovies$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getNewAnimes$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getPopular$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getRecentAnimes$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$observeAnimes$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$observeRecommendationCandidates$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAdvanced$;
import com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$;
import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import com.darkdeveloper.kawaiianimes.db.AnimeQueries;
import com.darkdeveloper.kawaiianimes.db.CountByAnimeIds;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.SelectLanguagesForAnimes;
import com.darkdeveloper.kawaiianimes.db.SelectRecommendationCandidates;
import com.darkdeveloper.kawaiianimes.db.SelectSearchCandidates;
import com.darkdeveloper.kawaiianimes.db.SelectWithLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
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
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0011H\u0016J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0002JK\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\r0\u0011H\u0016J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0018\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00112\u0006\u0010%\u001a\u00020\u0017H\u0016J\u001c\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u001c\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J\u001c\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00112\u0006\u00100\u001a\u00020\u0017H\u0016J \u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r020\u0011H\u0016J\u001c\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u0010*\u001a\u00020\u0017H\u0016J$\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\r0\u00112\u0006\u00107\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0017H\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u00109\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010:J.\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ4\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u00109\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010@J\"\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010C\u001a\u00020D2\u0006\u00109\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010FJ\u001c\u0010G\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006I"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;)V", "queries", "Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "getQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "withEpisodeCounts", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAnimes", "Lkotlinx/coroutines/flow/Flow;", "searchAnimes", "query", "", "loadOrderedAnimesByIds", "orderedIds", "", "searchAdvanced", "type", "status", "year", "genre", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeRecommendationCandidates", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "searchWithFilters", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimeById", "id", "getAnimesByGenre", "getAnimesByStatus", "getAnimesByType", "getRecentAnimes", "limit", "getNewAnimes", "getMostViewed", "getPopular", "getMovies", "getCalendar", "broadcastDay", "getCalendarWeek", "", "getWithLatino", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "getWithCastellano", "getWithLanguage", "language", "getLanguagesForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguagesForAnimes", "animeIds", "getRecommendations", "genre1", "genre2", "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelatedAnimes", "ids", "setViewsAnime", "", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertAnimes", "animes", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n49#2:429\n51#2:433\n49#2:434\n51#2:438\n49#2:439\n51#2:443\n49#2:470\n51#2:474\n49#2:475\n51#2:479\n49#2:480\n51#2:484\n49#2:485\n51#2:489\n49#2:490\n51#2:494\n49#2:495\n51#2:499\n49#2:500\n51#2:504\n49#2:505\n51#2:509\n49#2:510\n51#2:514\n49#2:515\n51#2:519\n49#2:520\n51#2:524\n49#2:525\n51#2:529\n49#2:530\n51#2:534\n49#2:535\n51#2:539\n45#3:430\n49#3:432\n45#3:435\n49#3:437\n45#3:440\n49#3:442\n45#3:471\n49#3:473\n45#3:476\n49#3:478\n45#3:481\n49#3:483\n45#3:486\n49#3:488\n45#3:491\n49#3:493\n45#3:496\n49#3:498\n45#3:501\n49#3:503\n45#3:506\n49#3:508\n45#3:511\n49#3:513\n45#3:516\n49#3:518\n45#3:521\n49#3:523\n45#3:526\n49#3:528\n45#3:531\n49#3:533\n45#3:536\n49#3:538\n105#4:431\n105#4:436\n105#4:441\n105#4:472\n105#4:477\n105#4:482\n105#4:487\n105#4:492\n105#4:497\n105#4:502\n105#4:507\n105#4:512\n105#4:517\n105#4:522\n105#4:527\n105#4:532\n105#4:537\n1550#5:444\n1639#5,5:445\n1379#5,2:450\n1408#5,4:452\n1801#5,10:456\n2199#5:466\n2200#5:468\n1811#5:469\n2199#5,2:540\n1#6:467\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n*L\n66#1:429\n66#1:433\n73#1:434\n73#1:438\n82#1:439\n82#1:443\n125#1:470\n125#1:474\n129#1:475\n129#1:479\n233#1:480\n233#1:484\n241#1:485\n241#1:489\n247#1:490\n247#1:494\n253#1:495\n253#1:499\n261#1:500\n261#1:504\n267#1:505\n267#1:509\n273#1:510\n273#1:514\n279#1:515\n279#1:519\n285#1:520\n285#1:524\n291#1:525\n291#1:529\n297#1:530\n297#1:534\n311#1:535\n311#1:539\n66#1:430\n66#1:432\n73#1:435\n73#1:437\n82#1:440\n82#1:442\n125#1:471\n125#1:473\n129#1:476\n129#1:478\n233#1:481\n233#1:483\n241#1:486\n241#1:488\n247#1:491\n247#1:493\n253#1:496\n253#1:498\n261#1:501\n261#1:503\n267#1:506\n267#1:508\n273#1:511\n273#1:513\n279#1:516\n279#1:518\n285#1:521\n285#1:523\n291#1:526\n291#1:528\n297#1:531\n297#1:533\n311#1:536\n311#1:538\n66#1:431\n73#1:436\n82#1:441\n125#1:472\n129#1:477\n233#1:482\n241#1:487\n247#1:492\n253#1:497\n261#1:502\n267#1:507\n273#1:512\n279#1:517\n285#1:522\n291#1:527\n297#1:532\n311#1:537\n105#1:444\n105#1:445,5\n106#1:450,2\n106#1:452,4\n107#1:456,10\n107#1:466\n107#1:468\n107#1:469\n402#1:540,2\n107#1:467\n*E\n"})
public final class AnimeRepositoryImpl
implements AnimeRepository {
    private final KawaiiDatabase database;
    private final KawaiiApiService apiService;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AnimeRepositoryImpl(KawaiiDatabase database, KawaiiApiService apiService) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        Intrinsics.checkNotNullParameter((Object)apiService, (String)"apiService");
        this.database = var1_1;
        this.apiService = var2_2;
    }

    private final AnimeQueries getQueries() {
        return this.database.getAnimeQueries();
    }

    /*
     * WARNING - void declaration
     */
    private final Object withEpisodeCounts(List<Anime> $this$withEpisodeCounts, Continuation<? super List<Anime>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object>((List<Anime>)var1_1, this, null){
            private int label;
            private /* synthetic */ List<Anime> $this_withEpisodeCounts;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$this_withEpisodeCounts = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var2_2;
                Iterator<T> iterator;
                Object element$iv$iv;
                Map $this$associateTo$iv$iv;
                void $this$flatMapTo$iv$iv;
                Object item$iv$iv;
                Iterator<T> $this$mapTo$iv$iv;
                Iterable $this$map$iv;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (this.$this_withEpisodeCounts.isEmpty()) {
                    return this.$this_withEpisodeCounts;
                }
                Iterable iterable = $this$map$iv = (Iterable)this.$this_withEpisodeCounts;
                Iterable<Anime> destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    E p0;
                    item$iv$iv = $this$mapTo$iv$iv.next();
                    Anime anime = (Anime)item$iv$iv;
                    item$iv$iv = destination$iv$iv;
                    item$iv$iv.add((Integer)Boxing.boxInt((int)((Anime)p0).getId()));
                }
                destination$iv$iv = CollectionsKt.chunked((Iterable)CollectionsKt.distinct((Iterable)((List)destination$iv$iv)), (int)500);
                $result = this.this$0;
                Collection destination$iv$iv2 = new ArrayList<E>();
                for (E p0 : $this$flatMapTo$iv$iv) {
                    List animeIds = (List)p0;
                    Iterable list$iv$iv = AnimeRepositoryImpl.access$getDatabase$p((AnimeRepositoryImpl)$result).getEpisodeQueries().countByAnimeIds(animeIds).executeAsList();
                    CollectionsKt.addAll((Collection)destination$iv$iv2, (Iterable)list$iv$iv);
                }
                Iterable $this$associate$iv = (List)destination$iv$iv2;
                int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                Object destination$iv$iv22 = new LinkedHashMap<K, V>(capacity$iv);
                item$iv$iv = $this$associateTo$iv$iv.iterator();
                while (item$iv$iv.hasNext()) {
                    element$iv$iv = item$iv$iv.next();
                    $this$associateTo$iv$iv = destination$iv$iv22;
                    CountByAnimeIds it = (CountByAnimeIds)element$iv$iv;
                    it = TuplesKt.to((Object)Boxing.boxInt((int)it.getAnime_id()), (Object)Boxing.boxInt((int)((int)it.getEpisode_count())));
                    $this$associateTo$iv$iv.put(it.getFirst(), it.getSecond());
                }
                Map counts = destination$iv$iv22;
                $this$map$iv = this.$this_withEpisodeCounts;
                destination$iv$iv22 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    void anime;
                    item$iv$iv = iterator.next();
                    element$iv$iv = (Anime)item$iv$iv;
                    Iterable<Anime> iterable2 = destination$iv$iv;
                    Integer n = (Integer)counts.get(Boxing.boxInt((int)anime.getId()));
                    iterable2.add(Anime.copy$default$2e12549b((Anime)anime, 0, null, null, null, null, null, null, null, null, null, null, 0.0, null, 0, null, null, null, 0L, null, n != null ? n : 0, 524287));
                }
                return (List)var2_2;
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> p2) {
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
    public final Flow<List<Anime>> observeAnimes() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectAll()), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof observeAnimes$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ observeAnimes$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof observeAnimes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ observeAnimes$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> searchAnimes(String query) {
        void var1_1;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        if (StringsKt.isBlank((CharSequence)query)) {
            String string2 = query;
            Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().searchByName(string2, string2)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
            return (Flow)new Flow<List<? extends Anime>>($this$unsafeTransform$iv$iv, this){
                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                private /* synthetic */ AnimeRepositoryImpl this$0;
                {
                    this.$this_unsafeTransform$inlined = flow;
                    this.this$0 = animeRepositoryImpl;
                }

                /*
                 * Unable to fully structure code
                 * Could not resolve type clashes
                 */
                public final Object collect(FlowCollector collector, Continuation $completion) {
                    if (!($completion instanceof searchAnimes$$inlined$map$1$1)) ** GOTO lbl-1000
                    var3_3 = $completion;
                    if ((var3_3.label & -2147483648) != 0) {
                        var3_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
                            /* synthetic */ Object result;
                            int label;
                            private /* synthetic */ searchAnimes$$inlined$map$1 this$0;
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
                            if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                                private /* synthetic */ FlowCollector $this_unsafeFlow;
                                private /* synthetic */ AnimeRepositoryImpl this$0;
                                {
                                    void var1_1;
                                    this.$this_unsafeFlow = var1_1;
                                    this.this$0 = animeRepositoryImpl;
                                }

                                /*
                                 * Unable to fully structure code
                                 * Could not resolve type clashes
                                 */
                                public final Object emit(Object value, Continuation $completion) {
                                    if (!($completion instanceof searchAnimes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                            private /* synthetic */ searchAnimes$$inlined$map$1$2 this$0;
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
                                            entities = (List)value;
                                            var10_10 = entities;
                                            var11_11 = this.this$0;
                                            var12_12 = $this$map$iv;
                                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                                var14_14 = destination$iv$iv;
                                                var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                            }
                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                            $continuation.L$4$5f790d9c = var8_8;
                                            $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                            $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                            $continuation.label = 1;
                                            v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                            if (v0 == var4_4) {
                                                return var4_4;
                                            }
                                            ** GOTO lbl51
                                        }
                                        case 1: {
                                            (List)$continuation.L$6;
                                            (Continuation)$continuation.L$5;
                                            var8_8 = $continuation.L$4$5f790d9c;
                                            $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                            value = $continuation.L$2;
                                            $completion = $continuation.L$1;
                                            value = $continuation.L$0;
                                            ResultKt.throwOnFailure((Object)var2_2);
                                            v0 = var2_2;
lbl51:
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
                                            ** GOTO lbl72
                                        }
                                        case 2: {
                                            (FlowCollector)$continuation.L$3;
                                            $continuation.L$2;
                                            $continuation.L$1;
                                            var3_3.L$0;
                                            ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectSearchCandidates(null, null, null, null)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var2_3, (String)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ String $query$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$query$inlined = string2;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof searchAnimes$$inlined$map$2$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ searchAnimes$$inlined$map$2 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.$query$inlined, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ String $query$inlined;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.$query$inlined = string2;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof searchAnimes$$inlined$map$2$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ searchAnimes$$inlined$map$2$2 this$0;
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
                                        rows = (List)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)rows);
                                        $continuation.label = 1;
                                        v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object>(this.$query$inlined, (List<SelectSearchCandidates>)rows, this.this$0, null){
                                            private Object L$0;
                                            private int label;
                                            private /* synthetic */ String $query;
                                            private /* synthetic */ List<SelectSearchCandidates> $rows;
                                            private /* synthetic */ AnimeRepositoryImpl this$0;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$query = var1_1;
                                                this.$rows = var2_2;
                                                this.this$0 = var3_3;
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
                                                        void var1_1;
                                                        Collection<AnimeSearchMatcher.SearchCandidate> collection;
                                                        void $this$map$iv;
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        $result = this.$rows;
                                                        String string2 = this.$query;
                                                        AnimeSearchMatcher animeSearchMatcher = AnimeSearchMatcher.INSTANCE;
                                                        Iterator<T> iterator = $this$map$iv;
                                                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        iterator = iterator.iterator();
                                                        while (iterator.hasNext()) {
                                                            T t = iterator.next();
                                                            SelectSearchCandidates selectSearchCandidates2 = (SelectSearchCandidates)t;
                                                            collection = destination$iv$iv;
                                                            collection.add(new AnimeSearchMatcher.SearchCandidate(selectSearchCandidates2.getId(), selectSearchCandidates2.getName(), selectSearchCandidates2.getName_alternative(), selectSearchCandidates2.getViews()));
                                                        }
                                                        collection = (List)destination$iv$iv;
                                                        List<Integer> rankedIds = animeSearchMatcher.rankCandidates(string2, (List<AnimeSearchMatcher.SearchCandidate>)collection);
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        this.label = 1;
                                                        Object object2 = AnimeRepositoryImpl.access$withEpisodeCounts(this.this$0, AnimeRepositoryImpl.access$loadOrderedAnimesByIds(this.this$0, rankedIds), (Continuation)this);
                                                        if (object2 != object) return object2;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        List cfr_ignored_0 = (List)this.L$0;
                                                        ResultKt.throwOnFailure((Object)var1_1);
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
                                            private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> p2) {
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
                                        (List)$continuation.L$6;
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
        };
    }

    /*
     * WARNING - void declaration
     */
    private final List<Anime> loadOrderedAnimesByIds(List<Integer> orderedIds) {
        void $this$mapNotNullTo$iv$iv;
        Object $this$associateByTo$iv$iv;
        Object object;
        Iterator $this$flatMapTo$iv$iv;
        Iterable iterable;
        if (orderedIds.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable2 = iterable = (Iterable)CollectionsKt.chunked((Iterable)CollectionsKt.distinct((Iterable)orderedIds), (int)500);
        Collection destination$iv$iv = new ArrayList();
        $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv.iterator();
        while ($this$flatMapTo$iv$iv.hasNext()) {
            object = $this$flatMapTo$iv$iv.next();
            List ids = (List)object;
            Iterable list$iv$iv = this.getQueries().selectByIds(ids).executeAsList();
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        Iterable $this$associateBy$iv = (List)destination$iv$iv;
        int capacity$iv2 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        object = $this$associateByTo$iv$iv.iterator();
        while (object.hasNext()) {
            void it;
            Object element$iv$iv = object.next();
            AnimeEntity capacity$iv2 = (AnimeEntity)element$iv$iv;
            $this$associateByTo$iv$iv = destination$iv$iv2;
            $this$associateByTo$iv$iv.put(it.getId(), element$iv$iv);
        }
        $this$associateByTo$iv$iv = orderedIds;
        Iterable it = $this$associateByTo$iv$iv;
        destination$iv$iv = new ArrayList();
        Object t2 = $this$mapNotNullTo$iv$iv;
        for (Object t2 : t2) {
            void var1_3;
            Anime it$iv$iv;
            void byId;
            orderedIds = t2;
            int id = ((Number)t2).intValue();
            AnimeEntity animeEntity = (AnimeEntity)byId.get(id);
            if ((animeEntity != null ? EntityMappersKt.toDomain(animeEntity) : null) == null) continue;
            it$iv$iv = it$iv$iv;
            destination$iv$iv.add(var1_3);
        }
        return (List)iterable;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> searchAdvanced(String query, String type, Integer status, String year, String genre) {
        void var1_1;
        void var3_3;
        void var2_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().searchAdvanced(query, (String)var2_2, (Integer)var3_3, year, genre)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof searchAdvanced$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ searchAdvanced$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof searchAdvanced$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ searchAdvanced$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<AnimeRecommendationCandidate>> observeRecommendationCandidates() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectRecommendationCandidates()), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends AnimeRecommendationCandidate>>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof observeRecommendationCandidates$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ observeRecommendationCandidates$$inlined$map$1 this$0;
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
                                if (!($completion instanceof observeRecommendationCandidates$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ observeRecommendationCandidates$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (SelectRecommendationCandidates)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            v0 = it /* !! */ .getId();
                                            v1 = it /* !! */ .getName();
                                            v2 = it /* !! */ .getGenres();
                                            if (v2 == null) ** GOTO lbl-1000
                                            v3 = new String[1];
                                            it /* !! */  = v3;
                                            v3[0] = ",";
                                            if ((v2 = StringsKt.split$default((CharSequence)((CharSequence)v2), (String[])it /* !! */ , (boolean)false, (int)0, (int)6, null)) != null) {
                                                it /* !! */  = (Iterable)v2;
                                                var12_12 = v1;
                                                var13_13 = v0;
                                                var14_14 = $this$map$iv;
                                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                                while ($this$mapTo$iv$iv.hasNext()) {
                                                    item$iv$iv = $this$mapTo$iv$iv.next();
                                                    var16_16 = (String)item$iv$iv;
                                                    item$iv$iv = destination$iv$iv;
                                                    item$iv$iv.add((String)StringsKt.trim((CharSequence)((CharSequence)p0)).toString());
                                                }
                                                item$iv$iv = (List)destination$iv$iv;
                                                destination$iv$iv = (Iterable)item$iv$iv;
                                                $this$mapTo$iv$iv = $this$filter$iv;
                                                destination$iv$iv = new ArrayList<E>();
                                                for (T element$iv$iv : $this$filterTo$iv$iv) {
                                                    var16_16 = (String)element$iv$iv;
                                                    if (!(((CharSequence)var16_16).length() > 0)) continue;
                                                    destination$iv$iv.add(element$iv$iv);
                                                }
                                                var15_15 = (List)destination$iv$iv;
                                                v0 = var13_13;
                                                v1 = var12_12;
                                                v4 = var15_15;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                v4 = v5 = null;
                                            }
                                            if (v4 == null) {
                                                v5 = CollectionsKt.emptyList();
                                            }
                                            var10_10 = v5;
                                            var12_12 = v1;
                                            var13_13 = v0;
                                            var11_11.add(new AnimeRecommendationCandidate(var13_13, var12_12, var10_10));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl87
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl87:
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
     * WARNING - void declaration
     */
    @Override
    public final Object searchWithFilters(FilterOptions filters, Continuation<? super List<Anime>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object>((FilterOptions)var1_1, this, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private int label;
            private /* synthetic */ FilterOptions $filters;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$filters = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var16_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        firstGenre = (String)CollectionsKt.firstOrNull(this.$filters.getGenres());
                        extraGenres = this.$filters.getGenres().size() > 1 ? CollectionsKt.drop((Iterable)this.$filters.getGenres(), (int)1) : CollectionsKt.emptyList();
                        if (!(StringsKt.isBlank((CharSequence)this.$filters.getQuery()) == false)) break;
                        candidateRows = AnimeRepositoryImpl.access$getQueries(this.this$0).selectSearchCandidates(this.$filters.getType(), this.$filters.getStatus(), this.$filters.getYear(), firstGenre).executeAsList();
                        if (!(((Collection)extraGenres).isEmpty() == false)) ** GOTO lbl72
                        var4_8 = var5_6 = (Iterable)candidateRows;
                        destination$iv$iv = new ArrayList<E>();
                        var7_10 = $this$filterTo$iv$iv.iterator();
                        while (var7_10.hasNext()) {
                            element$iv$iv /* !! */  = var7_10.next();
                            var9_16 = (SelectSearchCandidates)element$iv$iv /* !! */ ;
                            var11_20 = var9_16.getGenres();
                            if (var11_20 == null) ** GOTO lbl-1000
                            v0 = new String[1];
                            var10_18 = v0;
                            v0[0] = ",";
                            var12_22 = StringsKt.split$default((CharSequence)var11_20, (String[])var10_18, (boolean)false, (int)0, (int)6, null);
                            if (var12_22 != null) {
                                $this$map$iv = var12_22;
                                var14_27 /* !! */  = $this$map$iv;
                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                while ($this$mapTo$iv$iv.hasNext()) {
                                    item$iv$iv = $this$mapTo$iv$iv.next();
                                    $this$filterTo$iv$iv = (String)item$iv$iv;
                                    var9_16 = destination$iv$iv;
                                    var9_16.add(StringsKt.trim((CharSequence)p0).toString());
                                }
                                $this$mapTo$iv$iv = destination$iv$iv = (Iterable)((List)destination$iv$iv);
                                destination$iv$iv = new ArrayList<E>();
                                $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
                                while ($this$filterTo$iv$iv.hasNext()) {
                                    element$iv$iv = $this$filterTo$iv$iv.next();
                                    p0 = (String)element$iv$iv;
                                    if (!(((CharSequence)p0).length() > 0)) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                v1 = (List)destination$iv$iv;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v1 = v2 = null;
                            }
                            if (v1 == null) {
                                v2 = rowGenres = CollectionsKt.emptyList();
                            }
                            if (!(($this$all$iv = (Iterable)extraGenres) instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                                var10_18 = $this$all$iv.iterator();
                                while (var10_18.hasNext()) {
                                    destination$iv$iv = var10_18.next();
                                    requiredGenre = (String)destination$iv$iv;
                                    $this$any$iv = rowGenres;
                                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                                        for (T element$iv$iv : $this$any$iv) {
                                            p0 = (String)element$iv$iv;
                                            if (!StringsKt.contains((CharSequence)p0, (CharSequence)requiredGenre, (boolean)true)) continue;
                                            v3 = true;
                                            break;
                                        }
                                    } else {
                                        v3 = false;
                                    }
                                    if (v3) continue;
                                    v4 = false;
                                    break;
                                }
                            } else {
                                v4 = true;
                            }
                            if (!v4) continue;
                            destination$iv$iv.add(element$iv$iv /* !! */ );
                        }
                        v5 = (List)destination$iv$iv;
                        ** GOTO lbl73
lbl72:
                        // 1 sources

                        v5 = candidateRows;
lbl73:
                        // 2 sources

                        genreFilteredRows = v5;
                        $this$any$iv = genreFilteredRows;
                        $this$all$iv = this.$filters.getQuery();
                        var7_10 = AnimeSearchMatcher.INSTANCE;
                        destination$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        element$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
                        while (element$iv$iv /* !! */ .hasNext()) {
                            item$iv$iv = element$iv$iv /* !! */ .next();
                            var10_18 = (SelectSearchCandidates)item$iv$iv;
                            $this$mapTo$iv$iv = destination$iv$iv;
                            $this$mapTo$iv$iv.add(new AnimeSearchMatcher.SearchCandidate(row.getId(), row.getName(), row.getName_alternative(), row.getViews()));
                        }
                        $this$mapTo$iv$iv = (List)destination$iv$iv;
                        rankedIds = var7_10.rankCandidates((String)$this$all$iv, (List<AnimeSearchMatcher.SearchCandidate>)$this$mapTo$iv$iv);
                        if (rankedIds.isEmpty()) {
                            return CollectionsKt.emptyList();
                        }
                        if (!this.$filters.getLanguages().isEmpty()) ** GOTO lbl94
                        v6 = rankedIds;
                        ** GOTO lbl138
lbl94:
                        // 1 sources

                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)firstGenre);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)extraGenres);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)candidateRows);
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)genreFilteredRows);
                        this.L$4 = rankedIds;
                        this.label = 1;
                        v7 = this.this$0.getLanguagesForAnimes(rankedIds, (Continuation<? super Map<Integer, ? extends List<String>>>)((Continuation)this));
                        if (v7 == var16_2) {
                            return var16_2;
                        }
                        ** GOTO lbl116
                    }
                    case 1: {
                        rankedIds = (List)this.L$4;
                        (List)this.L$3;
                        (List)this.L$2;
                        (List)this.L$1;
                        (String)this.L$0;
                        ResultKt.throwOnFailure((Object)firstGenre);
                        v7 = firstGenre;
lbl116:
                        // 2 sources

                        languageMap = (Map)v7;
                        rankedIds = rankedIds;
                        destination$iv$iv = this.$filters;
                        element$iv$iv /* !! */  = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            id = ((Number)element$iv$iv).intValue();
                            v8 = (List)languageMap.get(Boxing.boxInt((int)id));
                            animeLanguages = v8 != null ? (Collection)v8 : (Collection)SetsKt.emptySet();
                            $this$all$iv = destination$iv$iv.getLanguages();
                            if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                                for (E var14_27 : $this$all$iv) {
                                    required = (String)var14_27 /* !! */ ;
                                    if (animeLanguages.contains(required)) continue;
                                    v9 = false;
                                    break;
                                }
                            } else {
                                v9 = true;
                            }
                            if (!v9) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        v6 = (List<Integer>)destination$iv$iv;
lbl138:
                        // 2 sources

                        finalIds = v6;
                        return AnimeRepositoryImpl.access$loadOrderedAnimesByIds(this.this$0, finalIds);
                    }
                }
                finalIds = $this$map$iv = (Iterable)AnimeRepositoryImpl.access$getQueries(this.this$0).searchAdvanced(null, this.$filters.getType(), this.$filters.getStatus(), this.$filters.getYear(), firstGenre).executeAsList();
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv /* !! */  = $this$mapTo$iv$iv /* !! */ .iterator();
                while ($this$mapTo$iv$iv /* !! */ .hasNext()) {
                    item$iv$iv = $this$mapTo$iv$iv /* !! */ .next();
                    $this$filterTo$iv$iv = (AnimeEntity)item$iv$iv;
                    item$iv$iv = destination$iv$iv /* !! */ ;
                    item$iv$iv.add((Anime)EntityMappersKt.toDomain((AnimeEntity)it));
                }
                baseResults = (List)destination$iv$iv /* !! */ ;
                if (((Collection)extraGenres).isEmpty() == false) {
                    $this$filter$iv = baseResults;
                    destination$iv$iv /* !! */  = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    item$iv$iv = $this$filterTo$iv$iv.iterator();
                    while (item$iv$iv.hasNext()) {
                        element$iv$iv = item$iv$iv.next();
                        anime = (Anime)element$iv$iv;
                        $this$all$iv = extraGenres;
                        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                            for (Iterator<T> $this$mapTo$iv$iv : $this$all$iv) {
                                genre = (String)$this$mapTo$iv$iv /* !! */ ;
                                $this$any$iv = anime.getGenres();
                                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                                    for (T var15_30 : $this$any$iv) {
                                        $this$filterTo$iv$iv = (String)var15_30;
                                        if (!StringsKt.contains((CharSequence)$this$filterTo$iv$iv, (CharSequence)genre, (boolean)true)) continue;
                                        v10 = true;
                                        break;
                                    }
                                } else {
                                    v10 = false;
                                }
                                if (v10) continue;
                                v11 = false;
                                break;
                            }
                        } else {
                            v11 = true;
                        }
                        if (!v11) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v12 = (List)destination$iv$iv;
                } else {
                    v12 = afterGenres = baseResults;
                }
                if (this.$filters.getLanguages().isEmpty() || afterGenres.isEmpty()) {
                    return afterGenres;
                }
                $this$any$iv = afterGenres;
                item$iv$iv = this.this$0;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    element$iv$iv /* !! */  = (Anime)item$iv$iv;
                    $this$all$iv = destination$iv$iv;
                    $this$all$iv.add(Boxing.boxInt((int)it.getId()));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)firstGenre);
                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                this.L$3 = afterGenres;
                this.label = 2;
                v13 = item$iv$iv.getLanguagesForAnimes((List)destination$iv$iv, (Continuation<? super Map<Integer, ? extends List<String>>>)((Continuation)this));
                if (v13 == var16_2) {
                    return var16_2;
                }
                ** GOTO lbl213
                {
                    case 2: {
                        afterGenres = (List)this.L$3;
                        (List)this.L$2;
                        (List)this.L$1;
                        (String)this.L$0;
                        ResultKt.throwOnFailure((Object)firstGenre);
                        v13 = firstGenre;
lbl213:
                        // 2 sources

                        languageMap = (Map)v13;
                        destination$iv$iv = afterGenres;
                        var4_9 = this.$filters;
                        destination$iv$iv = new ArrayList<E>();
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            anime = (Anime)element$iv$iv /* !! */ ;
                            v14 = (List)languageMap.get(Boxing.boxInt((int)anime.getId()));
                            animeLanguages = v14 != null ? (Collection)v14 : (Collection)SetsKt.emptySet();
                            $this$all$iv = var4_9.getLanguages();
                            if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                                for (T var6_13 : $this$all$iv) {
                                    required = (String)var6_13;
                                    if (animeLanguages.contains(var1_1)) continue;
                                    v15 = false;
                                    break;
                                }
                            } else {
                                v15 = true;
                            }
                            if (!v15) continue;
                            destination$iv$iv.add(element$iv$iv /* !! */ );
                        }
                        return (List)destination$iv$iv;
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> p2) {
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
    public final Flow<Anime> getAnimeById(int id) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToOneOrNull((Flow)FlowQuery.toFlow(this.getQueries().selectById(id)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<Anime>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getAnimeById$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getAnimeById$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getAnimeById$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getAnimeById$$inlined$map$1$2 this$0;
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
                                        var8_8 = (AnimeEntity)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)(var8_8 != null ? EntityMappersKt.toDomain(var8_8) : null), (Continuation)$continuation) == var4_4) {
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
        };
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getAnimesByGenre(String genre) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)genre, (String)"genre");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectByGenre(genre)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getAnimesByGenre$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getAnimesByGenre$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getAnimesByGenre$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getAnimesByGenre$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getAnimesByStatus(int status) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectByStatus(status)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getAnimesByStatus$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getAnimesByStatus$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getAnimesByStatus$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getAnimesByStatus$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getAnimesByType(String type) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectByType(type)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getAnimesByType$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getAnimesByType$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getAnimesByType$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getAnimesByType$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getRecentAnimes(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectRecent(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getRecentAnimes$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getRecentAnimes$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getRecentAnimes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getRecentAnimes$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getNewAnimes(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectNew(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getNewAnimes$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getNewAnimes$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getNewAnimes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getNewAnimes$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getMostViewed(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectMostViewed(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getMostViewed$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getMostViewed$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getMostViewed$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getMostViewed$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getPopular(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectPopular(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getPopular$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getPopular$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getPopular$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getPopular$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getMovies(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectMovies(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getMovies$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getMovies$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getMovies$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getMovies$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Anime>> getCalendar(int broadcastDay) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectByBroadcast(broadcastDay)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Anime>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getCalendar$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getCalendar$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getCalendar$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getCalendar$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            item$iv$iv /* !! */  = (AnimeEntity)item$iv$iv /* !! */ ;
                                            var14_14 = destination$iv$iv;
                                            var14_14.add(EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl51
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
                                        v0 = var2_2;
lbl51:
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
                                        ** GOTO lbl72
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl72:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<Map<Integer, List<Anime>>> getCalendarWeek() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectCalendarWeek()), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<Map<Integer, ? extends List<? extends Anime>>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = animeRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getCalendarWeek$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getCalendarWeek$$inlined$map$1 this$0;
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
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ AnimeRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = animeRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getCalendarWeek$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getCalendarWeek$$inlined$map$1$2 this$0;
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
                                        entities = (List)value;
                                        var10_10 = (Iterable)entities;
                                        var11_11 = this.this$0;
                                        var12_12 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                        while ($this$mapTo$iv$iv.hasNext()) {
                                            item$iv$iv = $this$mapTo$iv$iv.next();
                                            var14_14 = (AnimeEntity)item$iv$iv;
                                            item$iv$iv = destination$iv$iv;
                                            item$iv$iv.add((Anime)EntityMappersKt.toDomain((AnimeEntity)it));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = var8_8;
                                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)entities);
                                        $continuation.label = 1;
                                        v0 /* !! */  = AnimeRepositoryImpl.access$withEpisodeCounts(var11_11, (List)destination$iv$iv, (Continuation)$continuation);
                                        if (v0 /* !! */  == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl53
                                    }
                                    case 1: {
                                        (List)$continuation.L$6;
                                        (Continuation)$continuation.L$5;
                                        var8_8 = $continuation.L$4$5f790d9c;
                                        $this$map_u24lambda_u240 = (FlowCollector)$continuation.L$3;
                                        value = $continuation.L$2;
                                        $completion = $continuation.L$1;
                                        value = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$completion);
                                        v0 /* !! */  = $completion;
lbl53:
                                        // 2 sources

                                        $this$mapTo$iv$iv = destination$iv$iv = (Iterable)v0 /* !! */ ;
                                        destination$iv$iv = new LinkedHashMap<K, V>();
                                        for (T element$iv$iv : $this$groupByTo$iv$iv) {
                                            var14_14 = (Anime)element$iv$iv;
                                            key$iv$iv = Boxing.boxInt((int)var14_14.getBroadcast());
                                            entities = destination$iv$iv;
                                            value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv$iv);
                                            if (value$iv$iv$iv == null) {
                                                answer$iv$iv$iv = new ArrayList<E>();
                                                $this$getOrPut$iv$iv$iv.put(var2_2, answer$iv$iv$iv);
                                                v1 = answer$iv$iv$iv;
                                            } else {
                                                v1 = var11_11;
                                            }
                                            var14_14 = (List)v1;
                                            var14_14.add(element$iv$iv);
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.L$4$5f790d9c = null;
                                        $continuation.L$5 = null;
                                        $continuation.L$6 = null;
                                        $continuation.label = 2;
                                        if (var8_8.emit(destination$iv$iv, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl92
                                    }
                                    case 2: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl92:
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<AnimeWithCount>> getWithLatino(int limit) {
        void var1_1;
        return this.getWithLanguage("1", (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<AnimeWithCount>> getWithCastellano(int limit) {
        void var1_1;
        return this.getWithLanguage("2", (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final Flow<List<AnimeWithCount>> getWithLanguage(String language, int limit) {
        void var1_1;
        void var2_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getQueries().selectWithLanguage(language, (long)var2_2)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends AnimeWithCount>>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getWithLanguage$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getWithLanguage$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getWithLanguage$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getWithLanguage$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (SelectWithLanguage)item$iv$iv /* !! */ ;
                                            var11_20 = destination$iv$iv;
                                            v0 = row.getId();
                                            v1 = row.getName();
                                            v2 = row.getName_alternative();
                                            v3 = row.getBanner();
                                            v4 = row.getPoster();
                                            v5 = row.getOverview();
                                            v6 = row.getAired();
                                            v7 = AnimeType.Companion.fromString(row.getType());
                                            v8 = AnimeStatus.Companion.fromInt(row.getStatus());
                                            v9 = row.getGenres();
                                            if (v9 == null) ** GOTO lbl-1000
                                            v10 = new String[1];
                                            var12_22 /* !! */  = v10;
                                            v10[0] = ",";
                                            if ((v9 = StringsKt.split$default((CharSequence)((CharSequence)v9), (String[])var12_22 /* !! */ , (boolean)false, (int)0, (int)6, null)) != null) {
                                                var12_22 /* !! */  = (Iterable)v9;
                                                var13_23 /* !! */  = v8;
                                                var14_24 /* !! */  = v7;
                                                var15_25 = v6;
                                                var16_26 = v5;
                                                var17_28 = v4;
                                                var18_29 = v3;
                                                var19_30 = v2;
                                                var20_31 = v1;
                                                var21_33 = v0;
                                                var22_34 = $this$map$iv;
                                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                                while ($this$mapTo$iv$iv.hasNext()) {
                                                    item$iv$iv = $this$mapTo$iv$iv.next();
                                                    var24_36 = (String)item$iv$iv;
                                                    var23_35 = destination$iv$iv;
                                                    var23_35.add(StringsKt.trim((CharSequence)((CharSequence)it)).toString());
                                                }
                                                var23_35 = (List)destination$iv$iv;
                                                destination$iv$iv = (Iterable)var23_35;
                                                destination$iv$iv = new ArrayList<E>();
                                                var23_35 = $this$filterTo$iv$iv.iterator();
                                                while (var23_35.hasNext()) {
                                                    element$iv$iv = var23_35.next();
                                                    var25_37 /* !! */  = (String)element$iv$iv;
                                                    if (!(((CharSequence)var25_37 /* !! */ ).length() > 0)) continue;
                                                    destination$iv$iv.add(element$iv$iv);
                                                }
                                                var23_35 = (List)destination$iv$iv;
                                                v0 = var21_33;
                                                v1 = var20_31;
                                                v2 = var19_30;
                                                v3 = var18_29;
                                                v4 = var17_28;
                                                v5 = var16_26;
                                                v6 = var15_25;
                                                v7 = var14_24 /* !! */ ;
                                                v8 = var13_23 /* !! */ ;
                                                v11 = var23_35;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                v11 = CollectionsKt.emptyList();
                                            }
                                            v12 = row.getRating();
                                            v13 = row.getVote_average();
                                            v14 = row.getSeason();
                                            v15 = row.getBroadcast();
                                            v16 = row.getPrequel();
                                            v17 = row.getSequel();
                                            v18 = row.getRelated();
                                            if (v18 == null) ** GOTO lbl-1000
                                            v19 = new String[1];
                                            $this$filterTo$iv$iv = v19;
                                            v19[0] = ",";
                                            if ((v18 = StringsKt.split$default((CharSequence)((CharSequence)v18), (String[])$this$filterTo$iv$iv, (boolean)false, (int)0, (int)6, null)) != null) {
                                                $this$filterTo$iv$iv = (Iterable)v18;
                                                var26_38 = v17;
                                                var27_39 = v16;
                                                var28_40 = v15;
                                                var29_41 = v14;
                                                var43_43 = v13;
                                                var30_42 = v12;
                                                var23_35 = v11;
                                                var13_23 /* !! */  = v8;
                                                var14_24 /* !! */  = v7;
                                                var15_25 = v6;
                                                var16_26 = v5;
                                                var17_28 = v4;
                                                var18_29 = v3;
                                                var19_30 = v2;
                                                var20_31 = v1;
                                                var21_33 = v0;
                                                destination$iv$iv = $this$mapNotNull$iv;
                                                destination$iv$iv = new ArrayList<E>();
                                                var24_36 = $this$mapNotNullTo$iv$iv /* !! */ .iterator();
                                                while (var24_36.hasNext()) {
                                                    $this$mapNotNullTo$iv$iv /* !! */  = var25_37 /* !! */  = var24_36.next();
                                                    $this$mapNotNullTo$iv$iv /* !! */  = (String)var25_37 /* !! */ ;
                                                    if (StringsKt.toIntOrNull((String)StringsKt.trim((CharSequence)((CharSequence)$this$mapNotNullTo$iv$iv /* !! */ )).toString()) == null) continue;
                                                    destination$iv$iv.add(it$iv$iv);
                                                }
                                                var12_22 /* !! */  = (List)destination$iv$iv;
                                                v0 = var21_33;
                                                v1 = var20_31;
                                                v2 = var19_30;
                                                v3 = var18_29;
                                                v4 = var17_28;
                                                v5 = var16_26;
                                                v6 = var15_25;
                                                v7 = var14_24 /* !! */ ;
                                                v8 = var13_23 /* !! */ ;
                                                v11 = var23_35;
                                                v12 = var30_42;
                                                v13 = var43_43;
                                                v14 = var29_41;
                                                v15 = var28_40;
                                                v16 = var27_39;
                                                v17 = var26_38;
                                                v20 /* !! */  = var12_22 /* !! */ ;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                v20 /* !! */  = CollectionsKt.emptyList();
                                            }
                                            var12_21 = (int)row.getEpisode_count();
                                            var13_23 /* !! */  = row.getUpdated_at();
                                            var51_44 = row.getViews();
                                            var14_24 /* !! */  = v20 /* !! */ ;
                                            var15_25 = v17;
                                            var16_26 = v16;
                                            var17_27 = v15;
                                            var18_29 = v14;
                                            var58_45 = v13;
                                            var19_30 = v12;
                                            var20_31 = v11;
                                            var21_32 = v8;
                                            var22_34 = v7;
                                            var64_10 = v6;
                                            var65_11 = v5;
                                            var66_12 = v4;
                                            var67_13 = v3;
                                            var68_14 = v2;
                                            var69_15 = v1;
                                            var70_16 = v0;
                                            var71_17 = (int)row.getEpisode_count();
                                            var72_18 = new Anime(var70_16, var69_15, var68_14, var67_13, var66_12, var65_11, var64_10, var22_34, var21_32, (List<String>)var20_31, var19_30, var58_45, var18_29, var17_27, (Integer)var16_26, (Integer)var15_25, (List<Integer>)var14_24 /* !! */ , var51_44, (String)var13_23 /* !! */ , var12_21);
                                            var11_20.add(new AnimeWithCount(var72_18, var71_17));
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl187
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl187:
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
     * WARNING - void declaration
     */
    @Override
    public final Object getLanguagesForAnime(int animeId, Continuation<? super List<String>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ AnimeRepositoryImpl this$0;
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
                return AnimeRepositoryImpl.access$getQueries(this.this$0).selectLanguagesForAnime(this.$animeId).executeAsList();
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<String>> p2) {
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
    public final Object getLanguagesForAnimes(List<Integer> animeIds, Continuation<? super Map<Integer, ? extends List<String>>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends List<? extends String>>>, Object>((List<Integer>)var1_1, this, null){
            private int label;
            private /* synthetic */ List<Integer> $animeIds;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$animeIds = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                Iterator<T> iterator;
                Object list$iv$iv;
                void $this$flatMapTo$iv$iv;
                void $this$flatMap$iv;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (this.$animeIds.isEmpty()) {
                    return MapsKt.emptyMap();
                }
                $result = CollectionsKt.chunked((Iterable)CollectionsKt.distinct((Iterable)this.$animeIds), (int)500);
                Object object = this.this$0;
                void var3_3 = $this$flatMap$iv;
                Iterable<E> destination$iv$iv = new ArrayList<E>();
                for (T t : $this$flatMapTo$iv$iv) {
                    List ids = (List)t;
                    list$iv$iv = AnimeRepositoryImpl.access$getQueries((AnimeRepositoryImpl)object).selectLanguagesForAnimes(ids).executeAsList();
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                destination$iv$iv = (List)destination$iv$iv;
                Map destination$iv$iv2 = new LinkedHashMap<K, V>();
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    void it;
                    List list;
                    void key$iv$iv$iv;
                    Object $this$getOrPut$iv$iv$iv;
                    T element$iv$iv = iterator.next();
                    list$iv$iv = (SelectLanguagesForAnimes)element$iv$iv;
                    Integer key$iv$iv = Boxing.boxInt((int)((SelectLanguagesForAnimes)list$iv$iv).getAnime_id());
                    list$iv$iv = destination$iv$iv2;
                    V value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv$iv);
                    if (value$iv$iv$iv == null) {
                        List answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(object, answer$iv$iv$iv);
                        list = answer$iv$iv$iv;
                    } else {
                        void var6_6;
                        list = var6_6;
                    }
                    List list2 = list;
                    $this$getOrPut$iv$iv$iv = list2;
                    $this$getOrPut$iv$iv$iv = (SelectLanguagesForAnimes)element$iv$iv;
                    object = list2;
                    object.add(it.getLanguage());
                }
                return var3_3;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Map<Integer, ? extends List<String>>> p2) {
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
    public final Object getRecommendations(int animeId, String genre1, String genre2, int limit, Continuation<? super List<Anime>> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object>(this, (int)var1_1, (String)var2_2, (String)var3_3, limit, null){
            private int label;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ String $genre1;
            private /* synthetic */ String $genre2;
            private /* synthetic */ int $limit;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$genre1 = var3_3;
                this.$genre2 = $genre2;
                this.$limit = $limit;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Iterable $this$map$iv = AnimeRepositoryImpl.access$getQueries(this.this$0).selectRecommendations(this.$animeId, this.$genre1, this.$genre2, this.$limit).executeAsList();
                Object object = $this$map$iv;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                object = object.iterator();
                while (object.hasNext()) {
                    void var3_3;
                    Object item$iv$iv = object.next();
                    item$iv$iv = (AnimeEntity)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    collection.add(EntityMappersKt.toDomain((AnimeEntity)var3_3));
                }
                return (List)var1_1;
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> p2) {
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
    public final Object getRelatedAnimes(List<Integer> ids, Continuation<? super List<Anime>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object>((List<Integer>)var1_1, this, null){
            private int label;
            private /* synthetic */ List<Integer> $ids;
            private /* synthetic */ AnimeRepositoryImpl this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$ids = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (this.$ids.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                Iterable $this$map$iv = AnimeRepositoryImpl.access$getQueries(this.this$0).selectByIds((Collection<Integer>)this.$ids).executeAsList();
                Object object = $this$map$iv;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                object = object.iterator();
                while (object.hasNext()) {
                    void var3_3;
                    Object item$iv$iv = object.next();
                    item$iv$iv = (AnimeEntity)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    collection.add(EntityMappersKt.toDomain((AnimeEntity)var3_3));
                }
                return (List)var1_1;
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> p2) {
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
    public final Object setViewsAnime(int animeId, int episodeId, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.apiService.setViewsAnime((int)var1_1, (int)var2_2, (Continuation<? super Unit>)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object upsertAnimes$b54a7a$83f29b(List<Anime> animes) {
        void var1_1;
        Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, arg_0 -> AnimeRepositoryImpl.upsertAnimes$lambda$0((List)var1_1, this, arg_0), (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsertAnimes$lambda$0(List $animes, AnimeRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            $this$transaction = object.next();
            Anime anime = (Anime)$this$transaction;
            this$0.getQueries().upsert(anime.getId(), anime.getName(), anime.getNameAlternative(), anime.getPoster(), anime.getBanner(), anime.getOverview(), anime.getAired(), anime.getType().getValue(), anime.getStatus().getValue(), CollectionsKt.joinToString$default((Iterable)anime.getGenres(), (CharSequence)",", null, null, (int)0, null, null, (int)62, null), anime.getRating(), anime.getVoteAverage(), anime.getSeason(), anime.getBroadcast(), anime.getPrequel(), anime.getSequel(), CollectionsKt.joinToString$default((Iterable)anime.getRelatedIds(), (CharSequence)",", null, null, (int)0, null, null, (int)62, null), anime.getViews(), var2_2.getUpdatedAt());
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$withEpisodeCounts(AnimeRepositoryImpl $this, List $receiver, Continuation $completion) {
        void var2_2;
        void var1_1;
        AnimeRepositoryImpl animeRepositoryImpl = $this;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (Continuation)var2_2);
    }

    public static final /* synthetic */ KawaiiDatabase access$getDatabase$p(AnimeRepositoryImpl $this) {
        return $this.database;
    }

    public static final /* synthetic */ List access$loadOrderedAnimesByIds(AnimeRepositoryImpl $this, List orderedIds) {
        Object object;
        Object object2;
        Object object3;
        Object e;
        Object object4 = $this;
        if (e.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Object object5 = object3 = (Iterable)CollectionsKt.chunked((Iterable)CollectionsKt.distinct((Iterable)((Iterable)e)), (int)500);
        object3 = new ArrayList();
        object5 = object5.iterator();
        while (object5.hasNext()) {
            object2 = object5.next();
            object = (List)object2;
            object = ((AnimeRepositoryImpl)object4).getQueries().selectByIds((Collection)object).executeAsList();
            CollectionsKt.addAll((Collection)object3, (Iterable)object);
        }
        object3 = (List)object3;
        int n = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)object3, (int)10)), (int)16);
        object4 = new LinkedHashMap(n);
        object2 = object3.iterator();
        while (object2.hasNext()) {
            object = object2.next();
            AnimeEntity animeEntity = (AnimeEntity)object;
            object3 = object4;
            object3.put(animeEntity.getId(), object);
        }
        object3 = (Iterable)e;
        Iterable<Object> iterable2 = object3;
        object3 = new ArrayList();
        for (Iterable<Object> iterable2 : iterable2) {
            Anime anime;
            e = iterable2;
            int n2 = ((Number)((Object)iterable2)).intValue();
            AnimeEntity animeEntity = (AnimeEntity)object4.get(n2);
            if ((animeEntity != null ? EntityMappersKt.toDomain(animeEntity) : null) == null) continue;
            anime = anime;
            object3.add(anime);
        }
        return (List)object3;
    }

    public static final /* synthetic */ AnimeQueries access$getQueries(AnimeRepositoryImpl $this) {
        return $this.getQueries();
    }
}

