/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Transacter
 *  app.cash.sqldelight.Transacter$DefaultImpls
 *  app.cash.sqldelight.TransactionWithoutReturn
 *  app.cash.sqldelight.coroutines.FlowQuery
 *  app.cash.sqldelight.db.QueryResult
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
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
 *  kotlin.time.Clock$System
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
import app.cash.sqldelight.db.QueryResult;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getCalendarLatestEpisodes$;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getEpisodesForAnime$;
import com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$getRecentEpisodes$;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.PointUnlockedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.SelectByAnimeAndNumberWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectRecentWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlin.time.Clock;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000fH\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00140\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140\u000f2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J \u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001bJ \u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00142\u0006\u0010!\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\"J \u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010$\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\"J\u001c\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\"J\u0016\u0010+\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\"J\u0016\u0010,\u001a\u00020-2\u0006\u0010!\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006."}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;)V", "episodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "getEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "pointUnlockedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getPointUnlockedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getCalendarLatestEpisodes", "Lkotlinx/coroutines/flow/Flow;", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getEpisodesForAnime", "", "animeId", "getRecentEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "limit", "getEpisode", "number", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreviousEpisode", "currentNumber", "getNextEpisode", "getLanguagesForEpisode", "", "episodeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEpisodeWithAnime", "countEpisodesForAnime", "", "upsertEpisodes", "", "episodes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAdRewarded", "markPointUnlocked", "isPointUnlocked", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nEpisodeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n49#2:169\n51#2:173\n49#2:174\n51#2:178\n49#2:179\n51#2:183\n45#3:170\n49#3:172\n45#3:175\n49#3:177\n45#3:180\n49#3:182\n105#4:171\n105#4:176\n105#4:181\n2199#5,2:184\n*S KotlinDebug\n*F\n+ 1 EpisodeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl\n*L\n33#1:169\n33#1:173\n39#1:174\n39#1:178\n51#1:179\n51#1:183\n33#1:170\n33#1:172\n39#1:175\n39#1:177\n51#1:180\n51#1:182\n33#1:171\n39#1:176\n51#1:181\n134#1:184,2\n*E\n"})
public final class EpisodeRepositoryImpl
implements EpisodeRepository {
    private final KawaiiDatabase database;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeRepositoryImpl(KawaiiDatabase database) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        this.database = var1_1;
    }

    private final EpisodeQueries getEpisodeQueries() {
        return this.database.getEpisodeQueries();
    }

    private final PointUnlockedEpisodeQueries getPointUnlockedEpisodeQueries() {
        return this.database.getPointUnlockedEpisodeQueries();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<Map<Integer, Episode>> getCalendarLatestEpisodes() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getEpisodeQueries().selectCalendarLatestEpisodes()), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<Map<Integer, ? extends Episode>>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getCalendarLatestEpisodes$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getCalendarLatestEpisodes$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getCalendarLatestEpisodes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getCalendarLatestEpisodes$$inlined$map$1$2 this$0;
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
                                        $this$associate$iv = var8_8;
                                        capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                                        destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                                        for (E element$iv$iv : $this$associateTo$iv$iv) {
                                            var11_12 = destination$iv$iv;
                                            it = (EpisodeEntity)element$iv$iv;
                                            var10_11 = TuplesKt.to((Object)Boxing.boxInt((int)it.getAnime_id()), (Object)EntityMappersKt.toDomain(it));
                                            var11_12.put(var10_11.getFirst(), var10_11.getSecond());
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)destination$iv$iv, (Continuation)$continuation) == var4_4) {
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
        };
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Episode>> getEpisodesForAnime(int animeId) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getEpisodeQueries().selectByAnimeId(animeId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Episode>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getEpisodesForAnime$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getEpisodesForAnime$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getEpisodesForAnime$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getEpisodesForAnime$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (EpisodeEntity)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(EntityMappersKt.toDomain((EpisodeEntity)it));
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
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<EpisodeWithAnime>> getRecentEpisodes(int limit) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getEpisodeQueries().selectRecentWithAnime(limit)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends EpisodeWithAnime>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getRecentEpisodes$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getRecentEpisodes$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getRecentEpisodes$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getRecentEpisodes$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (SelectRecentWithAnime)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(new EpisodeWithAnime(new Episode(row.getId(), row.getNumber(), row.getAnime_id(), row.getCreated_at(), false, row.getUpdated_at(), 16), row.getAnime_name(), row.getAnime_poster(), row.getAnime_banner()));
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
     * WARNING - void declaration
     */
    @Override
    public final Object getEpisode(int animeId, int number, Continuation<? super Episode> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Episode>, Object>(this, (int)var1_1, (int)var2_2, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $number;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$number = var3_3;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                EpisodeEntity episodeEntity;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)episodeEntity);
                episodeEntity = (EpisodeEntity)EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).selectByAnimeAndNumber(this.$animeId, this.$number).executeAsOneOrNull();
                if (episodeEntity != null) {
                    return EntityMappersKt.toDomain(episodeEntity);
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
            private Object invoke(CoroutineScope p1, Continuation<? super Episode> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getPreviousEpisode(int animeId, int currentNumber, Continuation<? super Episode> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Episode>, Object>(this, (int)var1_1, (int)var2_2, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $currentNumber;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$currentNumber = var3_3;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                EpisodeEntity episodeEntity;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)episodeEntity);
                episodeEntity = (EpisodeEntity)EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).selectPrevious(this.$animeId, this.$currentNumber).executeAsOneOrNull();
                if (episodeEntity != null) {
                    return EntityMappersKt.toDomain(episodeEntity);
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
            private Object invoke(CoroutineScope p1, Continuation<? super Episode> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getNextEpisode(int animeId, int currentNumber, Continuation<? super Episode> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Episode>, Object>(this, (int)var1_1, (int)var2_2, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $currentNumber;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$currentNumber = var3_3;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                EpisodeEntity episodeEntity;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)episodeEntity);
                episodeEntity = (EpisodeEntity)EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).selectNext(this.$animeId, this.$currentNumber).executeAsOneOrNull();
                if (episodeEntity != null) {
                    return EntityMappersKt.toDomain(episodeEntity);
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
            private Object invoke(CoroutineScope p1, Continuation<? super Episode> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getLanguagesForEpisode(int episodeId, Continuation<? super List<String>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                return EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).selectLanguagesForEpisode(this.$episodeId).executeAsList();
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
    public final Object getEpisodeWithAnime(int animeId, int number, Continuation<? super EpisodeWithAnime> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EpisodeWithAnime>, Object>(this, (int)var1_1, (int)var2_2, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $number;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$number = var3_3;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                $result = (SelectByAnimeAndNumberWithAnime)EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).selectByAnimeAndNumberWithAnime(this.$animeId, this.$number).executeAsOneOrNull();
                if ($result != null) {
                    void var1_1;
                    void row;
                    return new EpisodeWithAnime(new Episode(row.getId(), row.getNumber(), row.getAnime_id(), row.getCreated_at(), false, row.getUpdated_at(), 16), row.getAnime_name(), row.getAnime_poster(), var1_1.getAnime_banner());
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
            private Object invoke(CoroutineScope p1, Continuation<? super EpisodeWithAnime> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object countEpisodesForAnime(int animeId, Continuation<? super Long> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Long>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                return EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).countByAnime(this.$animeId).executeAsOne();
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
        }), (Continuation)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object upsertEpisodes$b54a7a$83f29b(List<Episode> episodes) {
        void var1_1;
        Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, arg_0 -> EpisodeRepositoryImpl.upsertEpisodes$lambda$0((List)var1_1, this, arg_0), (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object markAdRewarded(int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof markAdRewarded.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                    return this.this$0.markAdRewarded(0, (Continuation<? super Unit>)((Continuation)this));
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
                    private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                        return EpisodeRepositoryImpl.access$getEpisodeQueries(this.this$0).markAdRewarded(this.$episodeId);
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
    public final Object markPointUnlocked(int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof markPointUnlocked.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                    return this.this$0.markPointUnlocked(0, (Continuation<? super Unit>)((Continuation)this));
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
                    private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                        return EpisodeRepositoryImpl.access$getPointUnlockedEpisodeQueries(this.this$0).markPointUnlocked(Boxing.boxLong((long)this.$episodeId), Clock.System.INSTANCE.now().toEpochMilliseconds());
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
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    @Override
    public final Object isPointUnlocked$7899b44e(int episodeId, ContinuationImpl $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ EpisodeRepositoryImpl this$0;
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
                return EpisodeRepositoryImpl.access$getPointUnlockedEpisodeQueries(this.this$0).isPointUnlocked(this.$episodeId).executeAsOne();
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

    private static final Unit upsertEpisodes$lambda$0(List $episodes, EpisodeRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            String string2;
            $this$transaction = object.next();
            Episode episode = (Episode)$this$transaction;
            EpisodeQueries episodeQueries = this$0.getEpisodeQueries();
            int n = episode.getId();
            int n2 = episode.getNumber();
            int n3 = episode.getAnimeId();
            String string3 = episode.getCreatedAt();
            string2 = ((Episode)((Object)string2)).getUpdatedAt();
            episodeQueries.upsert(n2, n3, string3, string2, n);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ EpisodeQueries access$getEpisodeQueries(EpisodeRepositoryImpl $this) {
        return $this.getEpisodeQueries();
    }

    public static final /* synthetic */ PointUnlockedEpisodeQueries access$getPointUnlockedEpisodeQueries(EpisodeRepositoryImpl $this) {
        EpisodeRepositoryImpl episodeRepositoryImpl = $this;
        return episodeRepositoryImpl.database.getPointUnlockedEpisodeQueries();
    }
}

