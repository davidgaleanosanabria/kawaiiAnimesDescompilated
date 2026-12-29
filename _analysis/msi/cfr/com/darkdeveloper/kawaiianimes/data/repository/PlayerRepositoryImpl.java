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
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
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
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlayersForEpisode$;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlayersForEpisodeAndLanguage$;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getServers$;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getServersForPlayer$;
import com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$queryServersForPlayer$;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerQueries;
import com.darkdeveloper.kawaiianimes.db.SelectEpisodeLanguagesByAnime;
import com.darkdeveloper.kawaiianimes.db.SelectServersForPlayer;
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
import com.darkdeveloper.kawaiianimes.db.ServerQueries;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u0013H\u0016J,\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001dH\u0002J(\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00140+2\u0006\u0010#\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u001aJ$\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u00101J\u001c\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u00105J\u001c\u00106\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u0014H\u0096@\u00a2\u0006\u0002\u00105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00068"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "playerQueries", "Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "getPlayerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "serverQueries", "Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getServerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getPlayersForEpisode", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "episodeId", "", "getPlayerById", "playerId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayersForEpisodeAndLanguage", "language", "", "getAvailableLanguages", "getServers", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "getServersForPlayer", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "animeId", "number", "getPlaybackServersForPlayer", "queryServersForPlayer", "isServerAllowed", "", "serverName", "getEpisodeLanguagesForAnime", "", "getAvailableLanguagesByAnimeNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPlayerUrl", "player", "server", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Player;Lcom/darkdeveloper/kawaiianimes/domain/model/Server;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertPlayers", "", "players", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertServers", "servers", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPlayerRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n49#2:182\n51#2:186\n49#2:187\n51#2:191\n49#2:192\n51#2:196\n49#2:197\n51#2:201\n49#2:202\n51#2:206\n49#2:207\n51#2:211\n45#3:183\n49#3:185\n45#3:188\n49#3:190\n45#3:193\n49#3:195\n45#3:198\n49#3:200\n45#3:203\n49#3:205\n45#3:208\n49#3:210\n105#4:184\n105#4:189\n105#4:194\n105#4:199\n105#4:204\n105#4:209\n2199#5,2:212\n2199#5,2:214\n*S KotlinDebug\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n*L\n42#1:182\n42#1:186\n55#1:187\n55#1:191\n66#1:192\n66#1:196\n83#1:197\n83#1:201\n86#1:202\n86#1:206\n100#1:207\n100#1:211\n42#1:183\n42#1:185\n55#1:188\n55#1:190\n66#1:193\n66#1:195\n83#1:198\n83#1:200\n86#1:203\n86#1:205\n100#1:208\n100#1:210\n42#1:184\n55#1:189\n66#1:194\n83#1:199\n86#1:204\n100#1:209\n153#1:212,2\n169#1:214,2\n*E\n"})
public final class PlayerRepositoryImpl
implements PlayerRepository {
    private final KawaiiDatabase database;
    private final SessionManager sessionManager;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PlayerRepositoryImpl(KawaiiDatabase database, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        this.database = var1_1;
        this.sessionManager = var2_2;
        this.premiumEntitlement = var3_3;
    }

    private final PlayerQueries getPlayerQueries() {
        return this.database.getPlayerQueries();
    }

    private final ServerQueries getServerQueries() {
        return this.database.getServerQueries();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<Player>> getPlayersForEpisode(int episodeId) {
        void var1_2;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getPlayerQueries().selectByEpisodeId(episodeId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Player>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getPlayersForEpisode$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getPlayersForEpisode$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getPlayersForEpisode$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getPlayersForEpisode$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (PlayerEntity)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(EntityMappersKt.toDomain((PlayerEntity)it));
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
    public final Object getPlayerById(int playerId, Continuation<? super Player> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Player>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ PlayerRepositoryImpl this$0;
            private /* synthetic */ int $playerId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$playerId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                PlayerEntity playerEntity = (PlayerEntity)PlayerRepositoryImpl.access$getPlayerQueries(this.this$0).selectById(this.$playerId).executeAsOneOrNull();
                if (playerEntity != null) {
                    return EntityMappersKt.toDomain(playerEntity);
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
            private Object invoke(CoroutineScope p1, Continuation<? super Player> p2) {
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
    public final Flow<List<Player>> getPlayersForEpisodeAndLanguage(int episodeId, String language) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getPlayerQueries().selectByEpisodeAndLanguage(episodeId, (String)var2_3)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Player>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getPlayersForEpisodeAndLanguage$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getPlayersForEpisodeAndLanguage$$inlined$map$1 this$0;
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
                                if (!($completion instanceof getPlayersForEpisodeAndLanguage$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getPlayersForEpisodeAndLanguage$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (PlayerEntity)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(EntityMappersKt.toDomain((PlayerEntity)it));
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
    public final Object getAvailableLanguages(int episodeId, Continuation<? super List<String>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ PlayerRepositoryImpl this$0;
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
                return PlayerRepositoryImpl.access$getPlayerQueries(this.this$0).selectAvailableLanguages(this.$episodeId).executeAsList();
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
    public final Flow<List<Server>> getServers() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getServerQueries().selectAll()), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends Server>>((Flow)var1_1, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ PlayerRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = playerRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getServers$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getServers$$inlined$map$1 this$0;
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
                            private /* synthetic */ PlayerRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = playerRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getServers$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getServers$$inlined$map$1$2 this$0;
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
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                        while ($this$mapTo$iv$iv.hasNext()) {
                                            item$iv$iv = $this$mapTo$iv$iv.next();
                                            var11_11 = (ServerEntity)item$iv$iv;
                                            item$iv$iv = destination$iv$iv;
                                            Intrinsics.checkNotNullParameter((Object)it, (String)"<this>");
                                            item$iv$iv.add((Server)new Server(it.getId(), it.getName(), it.getPosition(), it.getEmbed(), it.getStatus()));
                                        }
                                        destination$iv$iv = (List)destination$iv$iv;
                                        $this$mapTo$iv$iv = destination$iv$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        for (E element$iv$iv : $this$filterTo$iv$iv) {
                                            it = (Server)element$iv$iv;
                                            if (!PlayerRepositoryImpl.access$isServerAllowed(this.this$0, it.getName())) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl57
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl57:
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
    public final Flow<List<ServerPlayer>> getServersForPlayer(int animeId, int number, String language) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Flow<List<ServerPlayer>> $this$unsafeTransform$iv$iv = this.queryServersForPlayer(animeId, (int)var2_3, (String)var3_4);
        return (Flow)new Flow<List<? extends ServerPlayer>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ PlayerRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = playerRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getServersForPlayer$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getServersForPlayer$$inlined$map$1 this$0;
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
                            private /* synthetic */ PlayerRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = playerRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getServersForPlayer$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getServersForPlayer$$inlined$map$1$2 this$0;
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
                                        var8_8 = (Iterable)var8_8;
                                        destination$iv$iv = new ArrayList<E>();
                                        for (E element$iv$iv : $this$filterTo$iv$iv) {
                                            it = (ServerPlayer)element$iv$iv;
                                            if (!PlayerRepositoryImpl.access$isServerAllowed(this.this$0, it.getServerName())) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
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
        };
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<List<ServerPlayer>> getPlaybackServersForPlayer(int animeId, int number, String language) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Flow<List<ServerPlayer>> $this$unsafeTransform$iv$iv = this.queryServersForPlayer(animeId, (int)var2_3, (String)var3_4);
        return (Flow)new Flow<List<? extends ServerPlayer>>((Flow)var1_2, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ PlayerRepositoryImpl this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = playerRepositoryImpl;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof getPlaybackServersForPlayer$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ getPlaybackServersForPlayer$$inlined$map$1 this$0;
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
                            private /* synthetic */ PlayerRepositoryImpl this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = playerRepositoryImpl;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof getPlaybackServersForPlayer$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ getPlaybackServersForPlayer$$inlined$map$1$2 this$0;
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
                                        var8_8 = (Iterable)var8_8;
                                        destination$iv$iv = new ArrayList<E>();
                                        for (E element$iv$iv : $this$filterTo$iv$iv) {
                                            it = (ServerPlayer)element$iv$iv;
                                            if (!ServerAccessPolicy.INSTANCE.isPlaybackServerAllowed(it.getServerName(), PlayerRepositoryImpl.access$getSessionManager$p(this.this$0).isLoggedIn(), PlayerRepositoryImpl.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement())) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        var8_8 = (List)destination$iv$iv;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)CollectionsKt.sortedWith((Iterable)var8_8, (Comparator)new Comparator(){

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final int compare(T a, T b) {
                                                void var1_1;
                                                Comparable comparable;
                                                ServerPlayer it = (ServerPlayer)a;
                                                Comparable comparable2 = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it.getServerName()));
                                                it = (ServerPlayer)((Object)comparable);
                                                comparable = comparable2;
                                                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(var1_1.getServerName())));
                                            }
                                        }), (Continuation)$continuation) == var4_4) {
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
    private final Flow<List<ServerPlayer>> queryServersForPlayer(int animeId, int number, String language) {
        void var1_2;
        void var3_4;
        void var2_3;
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList((Flow)FlowQuery.toFlow(this.getPlayerQueries().selectServersForPlayer(animeId, (int)var2_3, (String)var3_4)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        return (Flow)new Flow<List<? extends ServerPlayer>>((Flow)var1_2){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof queryServersForPlayer$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ queryServersForPlayer$$inlined$map$1 this$0;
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
                                if (!($completion instanceof queryServersForPlayer$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ queryServersForPlayer$$inlined$map$1$2 this$0;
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
                                            item$iv$iv /* !! */  = (SelectServersForPlayer)item$iv$iv /* !! */ ;
                                            var11_11 = destination$iv$iv;
                                            var11_11.add(new ServerPlayer(row.getPlayer_id(), row.getServer_name(), row.getServer_position(), row.getServer_embed(), row.getLink(), row.getLanguage(), row.getAnime_id(), row.getEpisode_number()));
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
    private final boolean isServerAllowed(String serverName) {
        void var1_1;
        return ServerAccessPolicy.INSTANCE.isServerAllowed((String)var1_1, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object getEpisodeLanguagesForAnime(int animeId, Continuation<? super Map<Integer, ? extends List<String>>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends List<? extends String>>>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ PlayerRepositoryImpl this$0;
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
                void var2_2;
                Iterator<T> iterator;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                $result = PlayerRepositoryImpl.access$getPlayerQueries(this.this$0).selectEpisodeLanguagesByAnime(this.$animeId).executeAsList();
                Map destination$iv$iv = new LinkedHashMap<K, V>();
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    void var3_3;
                    List list;
                    void $this$getOrPut$iv$iv$iv;
                    Object element$iv$iv = iterator.next();
                    Object object = (SelectEpisodeLanguagesByAnime)element$iv$iv;
                    Integer key$iv$iv = Boxing.boxInt((int)((SelectEpisodeLanguagesByAnime)object).getNumber());
                    Map map2 = destination$iv$iv;
                    Integer key$iv$iv$iv = key$iv$iv;
                    V value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv$iv);
                    if (value$iv$iv$iv == null) {
                        List answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(key$iv$iv$iv, answer$iv$iv$iv);
                        list = answer$iv$iv$iv;
                    } else {
                        void var6_6;
                        list = var6_6;
                    }
                    object = list;
                    element$iv$iv = (SelectEpisodeLanguagesByAnime)element$iv$iv;
                    object.add(var3_3.getLanguage());
                }
                return var2_2;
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
    public final Object getAvailableLanguagesByAnimeNumber(int animeId, int number, Continuation<? super List<String>> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this, (int)var1_1, (int)var2_2, null){
            private int label;
            private /* synthetic */ PlayerRepositoryImpl this$0;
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
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return PlayerRepositoryImpl.access$getPlayerQueries(this.this$0).selectAvailableLanguagesByAnimeNumber(this.$animeId, this.$number).executeAsList();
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
        }), (Continuation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object buildPlayerUrl$2baa7a65(Player player, Server server) {
        void var1_1;
        String string2 = server.getEmbed();
        if (string2 == null) {
            String baseUrl;
            string2 = baseUrl = "";
        }
        if (((CharSequence)string2).length() > 0) {
            void var2_2;
            return (String)var2_2 + player.getLink();
        }
        return var1_1.getLink();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object upsertPlayers$b54a7a$83f29b(List<Player> players) {
        void var1_1;
        Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, arg_0 -> PlayerRepositoryImpl.upsertPlayers$lambda$0((List)var1_1, this, arg_0), (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object upsertServers$b54a7a$83f29b(List<Server> servers) {
        void var1_1;
        Transacter.DefaultImpls.transaction$default((Transacter)this.database, (boolean)false, arg_0 -> PlayerRepositoryImpl.upsertServers$lambda$0((List)var1_1, this, arg_0), (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsertPlayers$lambda$0(List $players, PlayerRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            $this$transaction = object.next();
            Player player = (Player)$this$transaction;
            this$0.getPlayerQueries().upsert(player.getId(), player.getLink(), player.getLanguage(), player.getServerId(), player.getEpisodeId(), var2_2.getUpdatedAt());
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsertServers$lambda$0(List $servers, PlayerRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            $this$transaction = object.next();
            Server server = (Server)$this$transaction;
            this$0.getServerQueries().upsert(server.getId(), server.getName(), server.getPosition(), server.getEmbed(), var2_2.getStatus());
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ PlayerQueries access$getPlayerQueries(PlayerRepositoryImpl $this) {
        return $this.getPlayerQueries();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isServerAllowed(PlayerRepositoryImpl $this, String serverName) {
        void var1_1;
        PlayerRepositoryImpl playerRepositoryImpl = $this;
        return ServerAccessPolicy.INSTANCE.isServerAllowed((String)var1_1, playerRepositoryImpl.sessionManager.isLoggedIn(), playerRepositoryImpl.premiumEntitlement.hasValidEntitlement());
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(PlayerRepositoryImpl $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ PremiumEntitlementAuthorizer access$getPremiumEntitlement$p(PlayerRepositoryImpl $this) {
        return $this.premiumEntitlement;
    }
}

