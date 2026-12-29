package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.data.mappers.EntityMappersKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerQueries;
import com.darkdeveloper.kawaiianimes.db.SelectEpisodeLanguagesByAnime;
import com.darkdeveloper.kawaiianimes.db.ServerQueries;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PlayerRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u0013H\u0016J,\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00140\u00132\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001dH\u0002J(\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00140+2\u0006\u0010#\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001aJ$\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020 H\u0096@¢\u0006\u0002\u00101J\u001c\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u00105J\u001c\u00106\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u0014H\u0096@¢\u0006\u0002\u00105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0000¨\u00068"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "playerQueries", "Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "getPlayerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "serverQueries", "Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getServerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getPlayersForEpisode", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "episodeId", "", "getPlayerById", "playerId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayersForEpisodeAndLanguage", "language", "", "getAvailableLanguages", "getServers", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "getServersForPlayer", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "animeId", "number", "getPlaybackServersForPlayer", "queryServersForPlayer", "isServerAllowed", "", "serverName", "getEpisodeLanguagesForAnime", "", "getAvailableLanguagesByAnimeNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPlayerUrl", "player", "server", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Player;Lcom/darkdeveloper/kawaiianimes/domain/model/Server;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertPlayers", "", "players", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertServers", "servers", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPlayerRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n49#2:182\n51#2:186\n49#2:187\n51#2:191\n49#2:192\n51#2:196\n49#2:197\n51#2:201\n49#2:202\n51#2:206\n49#2:207\n51#2:211\n45#3:183\n49#3:185\n45#3:188\n49#3:190\n45#3:193\n49#3:195\n45#3:198\n49#3:200\n45#3:203\n49#3:205\n45#3:208\n49#3:210\n105#4:184\n105#4:189\n105#4:194\n105#4:199\n105#4:204\n105#4:209\n2199#5,2:212\n2199#5,2:214\n*S KotlinDebug\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n*L\n42#1:182\n42#1:186\n55#1:187\n55#1:191\n66#1:192\n66#1:196\n83#1:197\n83#1:201\n86#1:202\n86#1:206\n100#1:207\n100#1:211\n42#1:183\n42#1:185\n55#1:188\n55#1:190\n66#1:193\n66#1:195\n83#1:198\n83#1:200\n86#1:203\n86#1:205\n100#1:208\n100#1:210\n42#1:184\n55#1:189\n66#1:194\n83#1:199\n86#1:204\n100#1:209\n153#1:212,2\n169#1:214,2\n*E\n"})
public final class PlayerRepositoryImpl implements PlayerRepository {
    private final KawaiiDatabase database;
    private final SessionManager sessionManager;
    private final PremiumEntitlementAuthorizer premiumEntitlement;

    @JvmField
    private static int $stable;

    static {
        int i = SessionManager.$stable;
    }

    public PlayerRepositoryImpl(KawaiiDatabase database, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.database = database;
        this.sessionManager = sessionManager;
        this.premiumEntitlement = premiumEntitlement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlayerQueries getPlayerQueries() {
        return this.database.getPlayerQueries();
    }

    private final ServerQueries getServerQueries() {
        return this.database.getServerQueries();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Flow<List<Player>> getPlayersForEpisode(int episodeId) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getPlayerQueries().selectByEpisodeId(episodeId)), Dispatchers.getIO());
        return new PlayerRepositoryImpl$getPlayersForEpisode$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlayerById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getPlayerById$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlayerById$2", v = 2)
    static final class C02452 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Player>, Object> {
        private int label;
        private /* synthetic */ int $playerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02452(int $playerId, Continuation<? super C02452> continuation) {
            super(2, continuation);
            this.$playerId = $playerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerRepositoryImpl.this.new C02452(this.$playerId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Player> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            PlayerEntity playerEntity = (PlayerEntity) PlayerRepositoryImpl.this.getPlayerQueries().selectById(this.$playerId).executeAsOneOrNull();
            if (playerEntity != null) {
                return EntityMappersKt.toDomain(playerEntity);
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object getPlayerById(int playerId, Continuation<? super Player> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02452(playerId, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Flow<List<Player>> getPlayersForEpisodeAndLanguage(int episodeId, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getPlayerQueries().selectByEpisodeAndLanguage(episodeId, language)), Dispatchers.getIO());
        return new PlayerRepositoryImpl$getPlayersForEpisodeAndLanguage$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getAvailableLanguages$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getAvailableLanguages$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getAvailableLanguages$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int $episodeId, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerRepositoryImpl.this.new AnonymousClass2(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<String>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return PlayerRepositoryImpl.this.getPlayerQueries().selectAvailableLanguages(this.$episodeId).executeAsList();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object getAvailableLanguages(int episodeId, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(episodeId, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Flow<List<Server>> getServers() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getServerQueries().selectAll()), Dispatchers.getIO());
        return new PlayerRepositoryImpl$getServers$$inlined$map$1($this$unsafeTransform$iv$iv, this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Flow<List<ServerPlayer>> getServersForPlayer(int animeId, int number, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        return new PlayerRepositoryImpl$getServersForPlayer$$inlined$map$1(queryServersForPlayer(animeId, number, language), this);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Flow<List<ServerPlayer>> getPlaybackServersForPlayer(int animeId, int number, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        return new PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1(queryServersForPlayer(animeId, number, language), this);
    }

    private final Flow<List<ServerPlayer>> queryServersForPlayer(int animeId, int number, String language) {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(getPlayerQueries().selectServersForPlayer(animeId, number, language)), Dispatchers.getIO());
        return new PlayerRepositoryImpl$queryServersForPlayer$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    private final boolean isServerAllowed(String serverName) {
        return ServerAccessPolicy.INSTANCE.isServerAllowed(serverName, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getEpisodeLanguagesForAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getEpisodeLanguagesForAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getEpisodeLanguagesForAnime$2", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getEpisodeLanguagesForAnime$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,181:1\n1684#2:182\n1716#2,3:183\n1719#2,3:193\n460#3,7:186\n*S KotlinDebug\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getEpisodeLanguagesForAnime$2\n*L\n125#1:182\n125#1:183,3\n125#1:193,3\n125#1:186,7\n*E\n"})
    static final class C02442 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends List<? extends String>>>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02442(int $animeId, Continuation<? super C02442> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerRepositoryImpl.this.new C02442(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Map<Integer, ? extends List<String>>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Iterable $this$groupByTo$iv$iv = PlayerRepositoryImpl.this.getPlayerQueries().selectEpisodeLanguagesByAnime(this.$animeId).executeAsList();
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                Integer numBoxInt = Boxing.boxInt(((SelectEpisodeLanguagesByAnime) element$iv$iv).getNumber());
                Object obj = destination$iv$iv.get(numBoxInt);
                Object value$iv$iv$iv = obj;
                if (obj == null) {
                    value$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(numBoxInt, value$iv$iv$iv);
                }
                SelectEpisodeLanguagesByAnime it = (SelectEpisodeLanguagesByAnime) element$iv$iv;
                ((List) value$iv$iv$iv).add(it.getLanguage());
            }
            return destination$iv$iv;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object getEpisodeLanguagesForAnime(int animeId, Continuation<? super Map<Integer, ? extends List<String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02442(animeId, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getAvailableLanguagesByAnimeNumber$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getAvailableLanguagesByAnimeNumber$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getAvailableLanguagesByAnimeNumber$2", v = 2)
    static final class C02432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02432(int $animeId, int $number, Continuation<? super C02432> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$number = $number;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerRepositoryImpl.this.new C02432(this.$animeId, this.$number, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<String>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return PlayerRepositoryImpl.this.getPlayerQueries().selectAvailableLanguagesByAnimeNumber(this.$animeId, this.$number).executeAsList();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object getAvailableLanguagesByAnimeNumber(int animeId, int number, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C02432(animeId, number, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object buildPlayerUrl$2baa7a65(Player player, Server server) {
        String embed = server.getEmbed();
        if (embed == null) {
            embed = "";
        }
        String baseUrl = embed;
        return embed.length() > 0 ? baseUrl + player.getLink() : player.getLink();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object upsertPlayers$b54a7a$83f29b(List<Player> list) {
        Transacter.DefaultImpls.transaction$default(this.database, false, (v2) -> {
            return upsertPlayers$lambda$0(r2, r3, v2);
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit upsertPlayers$lambda$0(List $players, PlayerRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        Iterator it = $players.iterator();
        while (it.hasNext()) {
            Player player = (Player) it.next();
            this$0.getPlayerQueries().upsert(Integer.valueOf(player.getId()), player.getLink(), player.getLanguage(), player.getServerId(), player.getEpisodeId(), player.getUpdatedAt());
        }
        return Unit.INSTANCE;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository
    public final Object upsertServers$b54a7a$83f29b(List<Server> list) {
        Transacter.DefaultImpls.transaction$default(this.database, false, (v2) -> {
            return upsertServers$lambda$0(r2, r3, v2);
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit upsertServers$lambda$0(List $servers, PlayerRepositoryImpl this$0, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        Iterator it = $servers.iterator();
        while (it.hasNext()) {
            Server server = (Server) it.next();
            this$0.getServerQueries().upsert(Integer.valueOf(server.getId()), server.getName(), server.getPosition(), server.getEmbed(), server.getStatus());
        }
        return Unit.INSTANCE;
    }
}
