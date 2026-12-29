package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.db.player.GetMaxIdAtUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.player.GetMaxUpdatedAt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlayerQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\t=>?@ABCDEB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ¬\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u0010\u001a\u00020\u0011J¬\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00112\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u0016\u001a\u00020\u0011J´\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0017J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010\u0010\u001a\u00020\u0011JÁ\u0001\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112 \u0001\u0010\u0012\u001a\u009b\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#\u0012\u0004\u0012\u0002H\u000e0\"J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020$0\r2\u0006\u0010\u0010\u001a\u00020\u0011J;\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\u000e0&J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020(0\rJC\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00172#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\u000e0&J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\r2\u0006\u0010\u001b\u001a\u00020\u0017Jè\u0001\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172·\u0001\u0010\u0012\u001a²\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(0\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002H\u000e0.J$\u0010+\u001a\b\u0012\u0004\u0012\u0002040\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0017JV\u00105\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010,\u001a\u00020\u001126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u0002H\u000e06J\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002070\r2\u0006\u0010,\u001a\u00020\u0011J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011JC\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0002\u0010<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bG\u0012\b\bH\u0012\u0004\b\u0003\u0010\u0000¨\u0006F"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;)V", "selectByEpisodeId", "Lapp/cash/sqldelight/Query;", "T", "", "episode_id", "", "mapper", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "id", "", "link", "language", "server_id", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity;", "selectById", "selectByEpisodeAndLanguage", "episodeId", "selectAvailableLanguages", "selectWithServer", "Lkotlin/Function7;", "server_name", "Lcom/darkdeveloper/kawaiianimes/db/SelectWithServer;", "getMaxUpdatedAt", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/player/GetMaxUpdatedAt;", "getMaxIdAtUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/player/GetMaxIdAtUpdatedAt;", "selectServersForPlayer", "animeId", "number", "Lkotlin/Function8;", "player_id", "server_position", "server_embed", "anime_id", "episode_number", "Lcom/darkdeveloper/kawaiianimes/db/SelectServersForPlayer;", "selectEpisodeLanguagesByAnime", "Lkotlin/Function2;", "Lcom/darkdeveloper/kawaiianimes/db/SelectEpisodeLanguagesByAnime;", "selectAvailableLanguagesByAnimeNumber", "upsert", "Lapp/cash/sqldelight/db/QueryResult;", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lapp/cash/sqldelight/db/QueryResult;", "SelectByEpisodeIdQuery", "SelectByIdQuery", "SelectByEpisodeAndLanguageQuery", "SelectAvailableLanguagesQuery", "SelectWithServerQuery", "GetMaxIdAtUpdatedAtQuery", "SelectServersForPlayerQuery", "SelectEpisodeLanguagesByAnimeQuery", "SelectAvailableLanguagesByAnimeNumberQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPlayerQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQueries.kt\ncom/darkdeveloper/kawaiianimes/db/PlayerQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
public final class PlayerQueries extends TransacterImpl {
    private final PlayerEntity.Adapter PlayerEntityAdapter;
    private final EpisodeEntity.Adapter EpisodeEntityAdapter;
    private final ServerEntity.Adapter ServerEntityAdapter;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerQueries(SqlDriver driver, PlayerEntity.Adapter PlayerEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, ServerEntity.Adapter ServerEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(PlayerEntityAdapter, "PlayerEntityAdapter");
        Intrinsics.checkNotNullParameter(EpisodeEntityAdapter, "EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter(ServerEntityAdapter, "ServerEntityAdapter");
        this.PlayerEntityAdapter = PlayerEntityAdapter;
        this.EpisodeEntityAdapter = EpisodeEntityAdapter;
        this.ServerEntityAdapter = ServerEntityAdapter;
    }

    private <T> Query<T> selectByEpisodeId(int episode_id, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByEpisodeIdQuery(this, episode_id, (v2) -> {
            return selectByEpisodeId$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectByEpisodeId$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        ColumnAdapter<Integer, Long> server_idAdapter = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = server_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull(string3);
        return $mapper.invoke(objDecode, string, string2, objDecode2, objDecode3, string3);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectByEpisodeId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectByEpisodeId$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03352 extends FunctionReferenceImpl implements Function6<Integer, String, String, Integer, Integer, String, PlayerEntity> {
        public static final C03352 INSTANCE = new C03352();

        C03352() {
            super(6, PlayerEntity.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", 0);
        }

        private static PlayerEntity invoke(int p0, String p1, String p2, int p3, int p4, String p5) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new PlayerEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            String str2 = (String) p3;
            int iIntValue2 = ((Number) p4).intValue();
            int iIntValue3 = ((Number) p5).intValue();
            String str3 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new PlayerEntity(iIntValue, str, str2, iIntValue2, iIntValue3, str3);
        }
    }

    private <T> Query<T> selectById(int id, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectById$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        ColumnAdapter<Integer, Long> server_idAdapter = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = server_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull(string3);
        return $mapper.invoke(objDecode, string, string2, objDecode2, objDecode3, string3);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectById$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03362 extends FunctionReferenceImpl implements Function6<Integer, String, String, Integer, Integer, String, PlayerEntity> {
        public static final C03362 INSTANCE = new C03362();

        C03362() {
            super(6, PlayerEntity.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", 0);
        }

        private static PlayerEntity invoke(int p0, String p1, String p2, int p3, int p4, String p5) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new PlayerEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            String str2 = (String) p3;
            int iIntValue2 = ((Number) p4).intValue();
            int iIntValue3 = ((Number) p5).intValue();
            String str3 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new PlayerEntity(iIntValue, str, str2, iIntValue2, iIntValue3, str3);
        }
    }

    private <T> Query<T> selectByEpisodeAndLanguage(int episodeId, String language, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByEpisodeAndLanguageQuery(this, episodeId, language, (v2) -> {
            return selectByEpisodeAndLanguage$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectByEpisodeAndLanguage$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        ColumnAdapter<Integer, Long> server_idAdapter = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = server_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull(string3);
        return $mapper.invoke(objDecode, string, string2, objDecode2, objDecode3, string3);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectByEpisodeAndLanguage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectByEpisodeAndLanguage$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03342 extends FunctionReferenceImpl implements Function6<Integer, String, String, Integer, Integer, String, PlayerEntity> {
        public static final C03342 INSTANCE = new C03342();

        C03342() {
            super(6, PlayerEntity.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", 0);
        }

        private static PlayerEntity invoke(int p0, String p1, String p2, int p3, int p4, String p5) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new PlayerEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            String str2 = (String) p3;
            int iIntValue2 = ((Number) p4).intValue();
            int iIntValue3 = ((Number) p5).intValue();
            String str3 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new PlayerEntity(iIntValue, str, str2, iIntValue2, iIntValue3, str3);
        }
    }

    public final Query<String> selectAvailableLanguages(int episode_id) {
        return new SelectAvailableLanguagesQuery(this, episode_id, PlayerQueries::selectAvailableLanguages$lambda$0);
    }

    private static final String selectAvailableLanguages$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    private <T> Query<T> selectWithServer(int episode_id, Function7<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectWithServerQuery(this, episode_id, (v2) -> {
            return selectWithServer$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectWithServer$lambda$0(Function7 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        ColumnAdapter<Integer, Long> server_idAdapter = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = server_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull(string3);
        String string4 = cursor.getString(6);
        Intrinsics.checkNotNull(string4);
        return $mapper.invoke(objDecode, string, string2, objDecode2, objDecode3, string3, string4);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectWithServer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectWithServer$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03392 extends FunctionReferenceImpl implements Function7<Integer, String, String, Integer, Integer, String, String, SelectWithServer> {
        public static final C03392 INSTANCE = new C03392();

        C03392() {
            super(7, SelectWithServer.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", 0);
        }

        private static SelectWithServer invoke(int p0, String p1, String p2, int p3, int p4, String p5, String p6) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p5, "p5");
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new SelectWithServer(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            String str2 = (String) p3;
            int iIntValue2 = ((Number) p4).intValue();
            int iIntValue3 = ((Number) p5).intValue();
            String str3 = (String) p6;
            String str4 = (String) p7;
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p5");
            Intrinsics.checkNotNullParameter(str4, "p6");
            return new SelectWithServer(iIntValue, str, str2, iIntValue2, iIntValue3, str3, str4);
        }
    }

    private <T> Query<T> getMaxUpdatedAt(Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(946971197, new String[]{"PlayerEntity"}, getDriver(), "Player.sq", "getMaxUpdatedAt", "SELECT MAX(updated_at) FROM PlayerEntity", (v1) -> {
            return getMaxUpdatedAt$lambda$0(r6, v1);
        });
    }

    private static final Object getMaxUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$getMaxUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$getMaxUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03332 extends FunctionReferenceImpl implements Function1<String, GetMaxUpdatedAt> {
        public static final C03332 INSTANCE = new C03332();

        C03332() {
            super(1, GetMaxUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static GetMaxUpdatedAt invoke(String p0) {
            return new GetMaxUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new GetMaxUpdatedAt((String) p1);
        }
    }

    private <T> Query<T> getMaxIdAtUpdatedAt(String updated_at, Function1<? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, updated_at, (v2) -> {
            return getMaxIdAtUpdatedAt$lambda$0(r4, r5, v2);
        });
    }

    private static final Object getMaxIdAtUpdatedAt$lambda$0(Function1 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function1 function1 = $mapper;
        Long l = cursor.getLong(0);
        if (l != null) {
            long it = l.longValue();
            function1 = function1;
            numValueOf = Integer.valueOf(((Number) this$0.PlayerEntityAdapter.getIdAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function1.invoke(numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$getMaxIdAtUpdatedAt$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$getMaxIdAtUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Integer, GetMaxIdAtUpdatedAt> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, GetMaxIdAtUpdatedAt.class, "<init>", "<init>(Ljava/lang/Integer;)V", 0);
        }

        private static GetMaxIdAtUpdatedAt invoke(Integer p0) {
            return new GetMaxIdAtUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new GetMaxIdAtUpdatedAt((Integer) p1);
        }
    }

    private <T> Query<T> selectServersForPlayer(int animeId, int number, String language, Function8<? super Integer, ? super String, ? super Integer, ? super String, ? super String, ? super String, ? super Integer, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectServersForPlayerQuery(this, animeId, number, language, (v2) -> {
            return selectServersForPlayer$lambda$0(r6, r7, v2);
        });
    }

    private static final Object selectServersForPlayer$lambda$0(Function8 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> positionAdapter = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = positionAdapter.decode(l2);
        String string2 = cursor.getString(3);
        String string3 = cursor.getString(4);
        Intrinsics.checkNotNull(string3);
        String string4 = cursor.getString(5);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(6);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l4 = cursor.getLong(7);
        Intrinsics.checkNotNull(l4);
        return $mapper.invoke(objDecode, string, objDecode2, string2, string3, string4, objDecode3, numberAdapter.decode(l4));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectServersForPlayer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectServersForPlayer$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03382 extends FunctionReferenceImpl implements Function8<Integer, String, Integer, String, String, String, Integer, Integer, SelectServersForPlayer> {
        public static final C03382 INSTANCE = new C03382();

        C03382() {
            super(8, SelectServersForPlayer.class, "<init>", "<init>(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", 0);
        }

        private static SelectServersForPlayer invoke(int p0, String p1, int p2, String p3, String p4, String p5, int p6, int p7) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p4, "p4");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new SelectServersForPlayer(p0, p1, p2, p3, p4, p5, p6, p7);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8) {
            String str = (String) p2;
            String str2 = (String) p5;
            String str3 = (String) p6;
            int iIntValue = ((Number) p7).intValue();
            int iIntValue2 = ((Number) p8).intValue();
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p4");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new SelectServersForPlayer(((Number) p1).intValue(), str, ((Number) p3).intValue(), (String) p4, str2, str3, iIntValue, iIntValue2);
        }
    }

    private <T> Query<T> selectEpisodeLanguagesByAnime(int animeId, Function2<? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectEpisodeLanguagesByAnimeQuery(this, animeId, (v2) -> {
            return selectEpisodeLanguagesByAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectEpisodeLanguagesByAnime$lambda$0(Function2 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = numberAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        return $mapper.invoke(objDecode, string);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.PlayerQueries$selectEpisodeLanguagesByAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$selectEpisodeLanguagesByAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03372 extends FunctionReferenceImpl implements Function2<Integer, String, SelectEpisodeLanguagesByAnime> {
        public static final C03372 INSTANCE = new C03372();

        C03372() {
            super(2, SelectEpisodeLanguagesByAnime.class, "<init>", "<init>(ILjava/lang/String;)V", 0);
        }

        private static SelectEpisodeLanguagesByAnime invoke(int p0, String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new SelectEpisodeLanguagesByAnime(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new SelectEpisodeLanguagesByAnime(iIntValue, str);
        }
    }

    public final Query<String> selectAvailableLanguagesByAnimeNumber(int animeId, int number) {
        return new SelectAvailableLanguagesByAnimeNumberQuery(this, animeId, number, PlayerQueries::selectAvailableLanguagesByAnimeNumber$lambda$0);
    }

    private static final String selectAvailableLanguagesByAnimeNumber$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final QueryResult<Long> upsert(Integer id, String link, String language, int server_id, int episode_id, String updated_at) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(1142508050, "INSERT OR REPLACE INTO PlayerEntity(id, link, language, server_id, episode_id, updated_at)\nVALUES (?, ?, ?, ?, ?, ?)", 6, (v7) -> {
            return upsert$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
        });
        notifyQueries(1142508050, PlayerQueries::upsert$lambda$1);
        return queryResultExecute;
    }

    private static final Unit upsert$lambda$0(Integer $id, String $link, String $language, PlayerQueries this$0, int $server_id, int $episode_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        SqlPreparedStatement sqlPreparedStatement = $this$execute;
        int i = 0;
        if ($id != null) {
            int it = $id.intValue();
            sqlPreparedStatement = sqlPreparedStatement;
            i = 0;
            lValueOf = Long.valueOf(((Number) this$0.PlayerEntityAdapter.getIdAdapter().encode(Integer.valueOf(it))).longValue());
        } else {
            lValueOf = null;
        }
        sqlPreparedStatement.bindLong(i, lValueOf);
        $this$execute.bindString(1, $link);
        $this$execute.bindString(2, $language);
        $this$execute.bindLong(3, (Long) this$0.PlayerEntityAdapter.getServer_idAdapter().encode(Integer.valueOf($server_id)));
        $this$execute.bindLong(4, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindString(5, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("PlayerEntity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByEpisodeIdQuery<T> extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByEpisodeIdQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(1155885696, "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE episode_id = ? ORDER BY language ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByEpisodeIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectByEpisodeId";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T> extends Query<T> {
        private final int id;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByIdQuery(PlayerQueries this$0, int id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.id = id;
        }

        private int getId() {
            return this.id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(1799171665, "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getIdAdapter().encode(Integer.valueOf(this$1.id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectById";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeAndLanguageQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeAndLanguageQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episodeId", "", "language", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getEpisodeId", "()I", "getLanguage", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByEpisodeAndLanguageQuery<T> extends Query<T> {
        private final int episodeId;
        private final String language;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByEpisodeAndLanguageQuery(PlayerQueries this$0, int episodeId, String language, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episodeId = episodeId;
            this.language = language;
        }

        private int getEpisodeId() {
            return this.episodeId;
        }

        private String getLanguage() {
            return this.language;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(1818988170, "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE episode_id = ? AND language = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByEpisodeAndLanguageQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episodeId)));
            $this$executeQuery.bindString(1, this$1.language);
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectByEpisodeAndLanguage";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAvailableLanguagesQuery<T> extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectAvailableLanguagesQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(654739345, "SELECT DISTINCT language FROM PlayerEntity WHERE episode_id = ? ORDER BY language ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectAvailableLanguagesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectAvailableLanguages";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectWithServerQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectWithServerQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWithServerQuery<T> extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWithServerQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity", "ServerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity", "ServerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(76371688, "SELECT p.id, p.link, p.language, p.server_id, p.episode_id, p.updated_at, s.name AS server_name\nFROM PlayerEntity p\nINNER JOIN ServerEntity s ON s.id = p.server_id\nWHERE p.episode_id = ?\nORDER BY p.language ASC, s.name ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectWithServerQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectWithServer";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$GetMaxIdAtUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$GetMaxIdAtUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "updated_at", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getUpdated_at", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class GetMaxIdAtUpdatedAtQuery<T> extends Query<T> {
        private final String updated_at;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetMaxIdAtUpdatedAtQuery(PlayerQueries this$0, String updated_at, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(updated_at, "updated_at");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.updated_at = updated_at;
        }

        private String getUpdated_at() {
            return this.updated_at;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(2064718767, "SELECT MAX(id) FROM PlayerEntity WHERE updated_at = ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(GetMaxIdAtUpdatedAtQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindString(0, this$0.updated_at);
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:getMaxIdAtUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectServersForPlayerQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\bH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectServersForPlayerQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "language", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;IILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "getLanguage", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectServersForPlayerQuery<T> extends Query<T> {
        private final int animeId;
        private final int number;
        private final String language;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectServersForPlayerQuery(PlayerQueries this$0, int animeId, int number, String language, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.number = number;
            this.language = language;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        private String getLanguage() {
            return this.language;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity", "ServerEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity", "ServerEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(672320857, "SELECT p.id AS player_id, s.name AS server_name, s.position AS server_position,\n       s.embed AS server_embed, p.link, p.language,\n       e.anime_id, e.number AS episode_number\nFROM ServerEntity s\nINNER JOIN PlayerEntity p ON s.id = p.server_id\nINNER JOIN EpisodeEntity e ON e.id = p.episode_id\nWHERE e.anime_id = ? AND e.number = ? AND p.language = ?\nORDER BY s.position ASC", mapper, 3, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectServersForPlayerQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.number)));
            $this$executeQuery.bindString(2, this$1.language);
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectServersForPlayer";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectEpisodeLanguagesByAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectEpisodeLanguagesByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectEpisodeLanguagesByAnimeQuery<T> extends Query<T> {
        private final int animeId;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectEpisodeLanguagesByAnimeQuery(PlayerQueries this$0, int animeId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity", "PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity", "PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(425201918, "SELECT DISTINCT e.number, p.language\nFROM EpisodeEntity e\nINNER JOIN PlayerEntity p ON p.episode_id = e.id\nWHERE e.anime_id = ?\nORDER BY e.number ASC, p.language ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectEpisodeLanguagesByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectEpisodeLanguagesByAnime";
        }
    }

    /* JADX INFO: compiled from: PlayerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesByAnimeNumberQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesByAnimeNumberQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAvailableLanguagesByAnimeNumberQuery<T> extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ PlayerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectAvailableLanguagesByAnimeNumberQuery(PlayerQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.number = number;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            PlayerQueries playerQueries = this.this$0;
            return driver.executeQuery(848276469, "SELECT DISTINCT p.language FROM PlayerEntity p\nINNER JOIN EpisodeEntity e ON e.id = p.episode_id\nWHERE e.anime_id = ? AND e.number = ?\nORDER BY p.language ASC", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectAvailableLanguagesByAnimeNumberQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.number)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Player.sq:selectAvailableLanguagesByAnimeNumber";
        }
    }

    public final Query<PlayerEntity> selectByEpisodeId(int episode_id) {
        C03352 c03352 = C03352.INSTANCE;
        Intrinsics.checkNotNullParameter(c03352, "mapper");
        return new SelectByEpisodeIdQuery(this, episode_id, (v2) -> {
            return selectByEpisodeId$lambda$0(r4, r5, v2);
        });
    }

    public final Query<PlayerEntity> selectById(int id) {
        C03362 c03362 = C03362.INSTANCE;
        Intrinsics.checkNotNullParameter(c03362, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }

    public final Query<PlayerEntity> selectByEpisodeAndLanguage(int episodeId, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        C03342 c03342 = C03342.INSTANCE;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(c03342, "mapper");
        return new SelectByEpisodeAndLanguageQuery(this, episodeId, language, (v2) -> {
            return selectByEpisodeAndLanguage$lambda$0(r5, r6, v2);
        });
    }

    private Query<SelectWithServer> selectWithServer(int episode_id) {
        C03392 c03392 = C03392.INSTANCE;
        Intrinsics.checkNotNullParameter(c03392, "mapper");
        return new SelectWithServerQuery(this, episode_id, (v2) -> {
            return selectWithServer$lambda$0(r4, r5, v2);
        });
    }

    public final Query<GetMaxUpdatedAt> getMaxUpdatedAt() {
        C03332 c03332 = C03332.INSTANCE;
        Intrinsics.checkNotNullParameter(c03332, "mapper");
        return QueryKt.Query(946971197, new String[]{"PlayerEntity"}, getDriver(), "Player.sq", "getMaxUpdatedAt", "SELECT MAX(updated_at) FROM PlayerEntity", (v1) -> {
            return getMaxUpdatedAt$lambda$0(r6, v1);
        });
    }

    public final Query<GetMaxIdAtUpdatedAt> getMaxIdAtUpdatedAt(String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, updated_at, (v2) -> {
            return getMaxIdAtUpdatedAt$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectServersForPlayer> selectServersForPlayer(int animeId, int number, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        C03382 c03382 = C03382.INSTANCE;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(c03382, "mapper");
        return new SelectServersForPlayerQuery(this, animeId, number, language, (v2) -> {
            return selectServersForPlayer$lambda$0(r6, r7, v2);
        });
    }

    public final Query<SelectEpisodeLanguagesByAnime> selectEpisodeLanguagesByAnime(int animeId) {
        C03372 c03372 = C03372.INSTANCE;
        Intrinsics.checkNotNullParameter(c03372, "mapper");
        return new SelectEpisodeLanguagesByAnimeQuery(this, animeId, (v2) -> {
            return selectEpisodeLanguagesByAnime$lambda$0(r4, r5, v2);
        });
    }
}
