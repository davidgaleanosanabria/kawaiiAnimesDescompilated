/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
 *  app.cash.sqldelight.QueryKt
 *  app.cash.sqldelight.TransacterImpl
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.functions.Function7
 *  kotlin.jvm.functions.Function8
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerQueries;
import com.darkdeveloper.kawaiianimes.db.SelectEpisodeLanguagesByAnime;
import com.darkdeveloper.kawaiianimes.db.SelectServersForPlayer;
import com.darkdeveloper.kawaiianimes.db.SelectWithServer;
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\t=>?@ABCDEB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u00ac\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u00ac\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00112\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u0016\u001a\u00020\u0011J\u00b4\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u008b\u0001\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u000e0\u0013J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0017J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u00c1\u0001\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u00a0\u0001\u0010\u0012\u001a\u009b\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#\u0012\u0004\u0012\u0002H\u000e0\"J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020$0\r2\u0006\u0010\u0010\u001a\u00020\u0011J;\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\u000e0&J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020(0\rJC\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00172#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\u000e0&J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\r2\u0006\u0010\u001b\u001a\u00020\u0017J\u00e8\u0001\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u00b7\u0001\u0010\u0012\u001a\u00b2\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(0\u0012\u0015\u0012\u0013\u0018\u00010\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002H\u000e0.J$\u0010+\u001a\b\u0012\u0004\u0012\u0002040\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0017JV\u00105\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010,\u001a\u00020\u001126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u0002H\u000e06J\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002070\r2\u0006\u0010,\u001a\u00020\u0011J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011JC\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0017\u00a2\u0006\u0002\u0010<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bG\u0012\b\bH\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006F"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;)V", "selectByEpisodeId", "Lapp/cash/sqldelight/Query;", "T", "", "episode_id", "", "mapper", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "id", "", "link", "language", "server_id", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity;", "selectById", "selectByEpisodeAndLanguage", "episodeId", "selectAvailableLanguages", "selectWithServer", "Lkotlin/Function7;", "server_name", "Lcom/darkdeveloper/kawaiianimes/db/SelectWithServer;", "getMaxUpdatedAt", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/player/GetMaxUpdatedAt;", "getMaxIdAtUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/player/GetMaxIdAtUpdatedAt;", "selectServersForPlayer", "animeId", "number", "Lkotlin/Function8;", "player_id", "server_position", "server_embed", "anime_id", "episode_number", "Lcom/darkdeveloper/kawaiianimes/db/SelectServersForPlayer;", "selectEpisodeLanguagesByAnime", "Lkotlin/Function2;", "Lcom/darkdeveloper/kawaiianimes/db/SelectEpisodeLanguagesByAnime;", "selectAvailableLanguagesByAnimeNumber", "upsert", "Lapp/cash/sqldelight/db/QueryResult;", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lapp/cash/sqldelight/db/QueryResult;", "SelectByEpisodeIdQuery", "SelectByIdQuery", "SelectByEpisodeAndLanguageQuery", "SelectAvailableLanguagesQuery", "SelectWithServerQuery", "GetMaxIdAtUpdatedAtQuery", "SelectServersForPlayerQuery", "SelectEpisodeLanguagesByAnimeQuery", "SelectAvailableLanguagesByAnimeNumberQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPlayerQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQueries.kt\ncom/darkdeveloper/kawaiianimes/db/PlayerQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
public final class PlayerQueries
extends TransacterImpl {
    private final PlayerEntity.Adapter PlayerEntityAdapter;
    private final EpisodeEntity.Adapter EpisodeEntityAdapter;
    private final ServerEntity.Adapter ServerEntityAdapter;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PlayerQueries(SqlDriver driver, PlayerEntity.Adapter PlayerEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, ServerEntity.Adapter ServerEntityAdapter) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)PlayerEntityAdapter, (String)"PlayerEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)EpisodeEntityAdapter, (String)"EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)ServerEntityAdapter, (String)"ServerEntityAdapter");
        super((SqlDriver)var1_1);
        this.PlayerEntityAdapter = var2_2;
        this.EpisodeEntityAdapter = var3_3;
        this.ServerEntityAdapter = ServerEntityAdapter;
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByEpisodeId(int episode_id, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByEpisodeIdQuery(this, (int)var1_1, arg_0 -> PlayerQueries.selectByEpisodeId$lambda$0((Function6)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<PlayerEntity> selectByEpisodeId(int episode_id) {
        void var1_1;
        Function6 function6 = selectByEpisodeId.2.INSTANCE;
        void var2_4 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByEpisodeIdQuery(playerQueries, (int)var2_4, arg_0 -> PlayerQueries.selectByEpisodeId$lambda$0(function6, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectById(int id, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByIdQuery(this, (int)var1_1, arg_0 -> PlayerQueries.selectById$lambda$0((Function6)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<PlayerEntity> selectById(int id) {
        void var1_1;
        Function6 function6 = selectById.2.INSTANCE;
        void var2_4 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByIdQuery(playerQueries, (int)var2_4, arg_0 -> PlayerQueries.selectById$lambda$0(function6, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByEpisodeAndLanguage(int episodeId, String language, Function6<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByEpisodeAndLanguageQuery(this, (int)var1_1, (String)var2_2, arg_0 -> PlayerQueries.selectByEpisodeAndLanguage$lambda$0((Function6)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<PlayerEntity> selectByEpisodeAndLanguage(int episodeId, String language) {
        void var1_1;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Function6 function6 = selectByEpisodeAndLanguage.2.INSTANCE;
        void var3_6 = var2_3;
        void var2_4 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)var3_6, (String)"language");
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByEpisodeAndLanguageQuery(playerQueries, (int)var2_4, (String)var3_6, arg_0 -> PlayerQueries.selectByEpisodeAndLanguage$lambda$0(function6, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<String> selectAvailableLanguages(int episode_id) {
        void var1_1;
        return new SelectAvailableLanguagesQuery(this, (int)var1_1, PlayerQueries::selectAvailableLanguages$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectWithServer(int episode_id, Function7<? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super String, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectWithServerQuery(this, (int)var1_1, arg_0 -> PlayerQueries.selectWithServer$lambda$0((Function7)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<SelectWithServer> selectWithServer(int episode_id) {
        void var1_1;
        Function7 function7 = selectWithServer.2.INSTANCE;
        void var2_4 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectWithServerQuery(playerQueries, (int)var2_4, arg_0 -> PlayerQueries.selectWithServer$lambda$0(function7, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getMaxUpdatedAt(Function1<? super String, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "PlayerEntity";
        return QueryKt.Query((int)946971197, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"Player.sq", (String)"getMaxUpdatedAt", (String)"SELECT MAX(updated_at) FROM PlayerEntity", arg_0 -> PlayerQueries.getMaxUpdatedAt$lambda$0((Function1)var1_1, arg_0));
    }

    public final Query<GetMaxUpdatedAt> getMaxUpdatedAt() {
        Function1 function1 = getMaxUpdatedAt.2.INSTANCE;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "PlayerEntity";
        return QueryKt.Query((int)946971197, (String[])stringArray2, (SqlDriver)playerQueries.getDriver(), (String)"Player.sq", (String)"getMaxUpdatedAt", (String)"SELECT MAX(updated_at) FROM PlayerEntity", arg_0 -> PlayerQueries.getMaxUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getMaxIdAtUpdatedAt(String updated_at, Function1<? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, (String)var1_1, arg_0 -> PlayerQueries.getMaxIdAtUpdatedAt$lambda$0((Function1)var2_2, this, arg_0));
    }

    public final Query<GetMaxIdAtUpdatedAt> getMaxIdAtUpdatedAt(String updated_at) {
        PlayerQueries playerQueries;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Function1 function1 = getMaxIdAtUpdatedAt.2.INSTANCE;
        void var2_3 = playerQueries;
        playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)var2_3, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new GetMaxIdAtUpdatedAtQuery(playerQueries, (String)var2_3, arg_0 -> PlayerQueries.getMaxIdAtUpdatedAt$lambda$0(function1, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectServersForPlayer(int animeId, int number, String language, Function8<? super Integer, ? super String, ? super Integer, ? super String, ? super String, ? super String, ? super Integer, ? super Integer, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectServersForPlayerQuery(this, (int)var1_1, (int)var2_2, (String)var3_3, arg_0 -> PlayerQueries.selectServersForPlayer$lambda$0(mapper, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectServersForPlayer> selectServersForPlayer(int animeId, int number, String language) {
        void var1_1;
        void var2_3;
        void var3_4;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Function8 function8 = selectServersForPlayer.2.INSTANCE;
        void var4_7 = var3_4;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)var4_7, (String)"language");
        Intrinsics.checkNotNullParameter((Object)function8, (String)"mapper");
        return new SelectServersForPlayerQuery(playerQueries, (int)var2_3, (int)var3_5, (String)var4_7, arg_0 -> PlayerQueries.selectServersForPlayer$lambda$0(function8, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectEpisodeLanguagesByAnime(int animeId, Function2<? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectEpisodeLanguagesByAnimeQuery(this, (int)var1_1, arg_0 -> PlayerQueries.selectEpisodeLanguagesByAnime$lambda$0((Function2)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectEpisodeLanguagesByAnime> selectEpisodeLanguagesByAnime(int animeId) {
        void var1_1;
        Function2 function2 = selectEpisodeLanguagesByAnime.2.INSTANCE;
        void var2_4 = var1_1;
        PlayerQueries playerQueries = this;
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new SelectEpisodeLanguagesByAnimeQuery(playerQueries, (int)var2_4, arg_0 -> PlayerQueries.selectEpisodeLanguagesByAnime$lambda$0(function2, playerQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<String> selectAvailableLanguagesByAnimeNumber(int animeId, int number) {
        void var2_2;
        void var1_1;
        return new SelectAvailableLanguagesByAnimeNumberQuery(this, (int)var1_1, (int)var2_2, PlayerQueries::selectAvailableLanguagesByAnimeNumber$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> upsert(Integer id, String link, String language, int server_id, int episode_id, String updated_at) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1142508050), "INSERT OR REPLACE INTO PlayerEntity(id, link, language, server_id, episode_id, updated_at)\nVALUES (?, ?, ?, ?, ?, ?)", 6, arg_0 -> PlayerQueries.upsert$lambda$0(id, (String)var2_2, (String)var3_3, this, server_id, episode_id, updated_at, arg_0));
        this.notifyQueries(1142508050, PlayerQueries::upsert$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByEpisodeId$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string4 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string4);
        return function6.invoke(object, (Object)string2, (Object)string3, object2, object3, (Object)string4);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectById$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string4 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string4);
        return function6.invoke(object, (Object)string2, (Object)string3, object2, object3, (Object)string4);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByEpisodeAndLanguage$lambda$0(Function6 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string4 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string4);
        return function6.invoke(object, (Object)string2, (Object)string3, object2, object3, (Object)string4);
    }

    private static final String selectAvailableLanguages$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = sqlCursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectWithServer$lambda$0(Function7 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function7 function7;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.PlayerEntityAdapter.getServer_idAdapter();
        Long l2 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.PlayerEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string4 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string4);
        String string5 = var2_2.getString(6);
        Intrinsics.checkNotNull((Object)string5);
        return function7.invoke(object, (Object)string2, (Object)string3, object2, object3, (Object)string4, (Object)string5);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getMaxUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getMaxIdAtUpdatedAt$lambda$0(Function1 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Integer n;
        void var2_2;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function1 function12 = function1;
        Long l = var2_2.getLong(0);
        if (l != null) {
            void var3_3;
            void var1_1;
            long it = ((Number)l).longValue();
            function1 = function12;
            n = ((Number)var1_1.PlayerEntityAdapter.getIdAdapter().decode((Object)((long)var3_3))).intValue();
            function12 = function1;
        } else {
            n = null;
        }
        return function12.invoke(n);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectServersForPlayer$lambda$0(Function8 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function8 function8;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.PlayerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        String string3 = cursor.getString(3);
        String string4 = cursor.getString(4);
        Intrinsics.checkNotNull((Object)string4);
        String string5 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = var1_1.EpisodeEntityAdapter.getNumberAdapter();
        Long l4 = var2_2.getLong(7);
        Intrinsics.checkNotNull((Object)l4);
        return function8.invoke(object, (Object)string2, object2, (Object)string3, (Object)string4, (Object)string5, object3, columnAdapter4.decode((Object)l4));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectEpisodeLanguagesByAnime$lambda$0(Function2 $mapper, PlayerQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.EpisodeEntityAdapter.getNumberAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = var2_2.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        return function2.invoke(object, (Object)string2);
    }

    private static final String selectAvailableLanguagesByAnimeNumber$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = sqlCursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsert$lambda$0(Integer $id2, String $link, String $language, PlayerQueries this$0, int $server_id, int $episode_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_5;
        void var2_4;
        void var1_3;
        Long l;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        SqlPreparedStatement sqlPreparedStatement = $this$execute;
        int n = 0;
        Integer n2 = $id2;
        if (n2 != null) {
            void var0_1;
            int $id2 = ((Number)n2).intValue();
            SqlPreparedStatement sqlPreparedStatement2 = sqlPreparedStatement;
            Long l2 = ((Number)this$0.PlayerEntityAdapter.getIdAdapter().encode((Object)((int)var0_1))).longValue();
            sqlPreparedStatement = sqlPreparedStatement2;
            n = 0;
            l = l2;
        } else {
            l = null;
        }
        sqlPreparedStatement.bindLong(n, l);
        $this$execute.bindString(1, (String)var1_3);
        $this$execute.bindString(2, (String)var2_4);
        $this$execute.bindLong(3, (Long)this$0.PlayerEntityAdapter.getServer_idAdapter().encode((Object)$server_id));
        $this$execute.bindLong(4, (Long)var3_5.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)$episode_id));
        $this$execute.bindString(5, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"PlayerEntity");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$GetMaxIdAtUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "updated_at", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getUpdated_at", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class GetMaxIdAtUpdatedAtQuery<T>
    extends Query<T> {
        private final String updated_at;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public GetMaxIdAtUpdatedAtQuery(PlayerQueries this$0, String updated_at, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.updated_at = var2_2;
        }

        private String getUpdated_at() {
            return this.updated_at;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(2064718767), "SELECT MAX(id) FROM PlayerEntity WHERE updated_at = ?", (Function1)var1_1, 1, arg_0 -> GetMaxIdAtUpdatedAtQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Player.sq:getMaxIdAtUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(GetMaxIdAtUpdatedAtQuery this$0, SqlPreparedStatement $this$executeQuery) {
            GetMaxIdAtUpdatedAtQuery getMaxIdAtUpdatedAtQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindString(0, getMaxIdAtUpdatedAtQuery.updated_at);
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesByAnimeNumberQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAvailableLanguagesByAnimeNumberQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectAvailableLanguagesByAnimeNumberQuery(PlayerQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.number = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(848276469), "SELECT DISTINCT p.language FROM PlayerEntity p\nINNER JOIN EpisodeEntity e ON e.id = p.episode_id\nWHERE e.anime_id = ? AND e.number = ?\nORDER BY p.language ASC", (Function1)var1_1, 2, arg_0 -> SelectAvailableLanguagesByAnimeNumberQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectAvailableLanguagesByAnimeNumber";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectAvailableLanguagesByAnimeNumberQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)playerQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)var1_1.number));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectAvailableLanguagesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAvailableLanguagesQuery<T>
    extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectAvailableLanguagesQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.episode_id = var2_2;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(654739345), "SELECT DISTINCT language FROM PlayerEntity WHERE episode_id = ? ORDER BY language ASC", (Function1)var1_1, 1, arg_0 -> SelectAvailableLanguagesQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectAvailableLanguages";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectAvailableLanguagesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)playerQueries.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)var1_1.episode_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeAndLanguageQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episodeId", "", "language", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getEpisodeId", "()I", "getLanguage", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByEpisodeAndLanguageQuery<T>
    extends Query<T> {
        private final int episodeId;
        private final String language;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByEpisodeAndLanguageQuery(PlayerQueries this$0, int episodeId, String language, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)language, (String)"language");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.episodeId = var2_2;
            this.language = var3_3;
        }

        private int getEpisodeId() {
            return this.episodeId;
        }

        private String getLanguage() {
            return this.language;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1818988170), "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE episode_id = ? AND language = ?", (Function1)var1_1, 2, arg_0 -> SelectByEpisodeAndLanguageQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectByEpisodeAndLanguage";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByEpisodeAndLanguageQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            void var2_2;
            PlayerQueries playerQueries;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)playerQueries.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)this$1.episodeId));
            var2_2.bindString(1, var1_1.language);
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByEpisodeIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByEpisodeIdQuery<T>
    extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByEpisodeIdQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.episode_id = var2_2;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1155885696), "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE episode_id = ? ORDER BY language ASC", (Function1)var1_1, 1, arg_0 -> SelectByEpisodeIdQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectByEpisodeId";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByEpisodeIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)playerQueries.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)var1_1.episode_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T>
    extends Query<T> {
        private final int id;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByIdQuery(PlayerQueries this$0, int id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.id = var2_2;
        }

        private int getId() {
            return this.id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1799171665), "SELECT PlayerEntity.id, PlayerEntity.link, PlayerEntity.language, PlayerEntity.server_id, PlayerEntity.episode_id, PlayerEntity.updated_at FROM PlayerEntity WHERE id = ?", (Function1)var1_1, 1, arg_0 -> SelectByIdQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectById";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)playerQueries.PlayerEntityAdapter.getIdAdapter().encode((Object)var1_1.id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectEpisodeLanguagesByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectEpisodeLanguagesByAnimeQuery<T>
    extends Query<T> {
        private final int animeId;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectEpisodeLanguagesByAnimeQuery(PlayerQueries this$0, int animeId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.animeId = var2_2;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "PlayerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(425201918), "SELECT DISTINCT e.number, p.language\nFROM EpisodeEntity e\nINNER JOIN PlayerEntity p ON p.episode_id = e.id\nWHERE e.anime_id = ?\nORDER BY e.number ASC, p.language ASC", (Function1)var1_1, 1, arg_0 -> SelectEpisodeLanguagesByAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectEpisodeLanguagesByAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectEpisodeLanguagesByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)playerQueries.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)var1_1.animeId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\bH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectServersForPlayerQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "language", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;IILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "getLanguage", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectServersForPlayerQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int number;
        private final String language;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectServersForPlayerQuery(PlayerQueries this$0, int animeId, int number, String language, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)language, (String)"language");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.number = var3_3;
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

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "ServerEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "ServerEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(672320857), "SELECT p.id AS player_id, s.name AS server_name, s.position AS server_position,\n       s.embed AS server_embed, p.link, p.language,\n       e.anime_id, e.number AS episode_number\nFROM ServerEntity s\nINNER JOIN PlayerEntity p ON s.id = p.server_id\nINNER JOIN EpisodeEntity e ON e.id = p.episode_id\nWHERE e.anime_id = ? AND e.number = ? AND p.language = ?\nORDER BY s.position ASC", (Function1)var1_1, 3, arg_0 -> SelectServersForPlayerQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectServersForPlayer";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectServersForPlayerQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            void var2_2;
            PlayerQueries playerQueries;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            $this$executeQuery.bindLong(1, (Long)playerQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)this$1.number));
            var2_2.bindString(2, var1_1.language);
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries$SelectWithServerQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWithServerQuery<T>
    extends Query<T> {
        private final int episode_id;
        private /* synthetic */ PlayerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWithServerQuery(PlayerQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.episode_id = var2_2;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "ServerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PlayerEntity";
            stringArray2[1] = "ServerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(76371688), "SELECT p.id, p.link, p.language, p.server_id, p.episode_id, p.updated_at, s.name AS server_name\nFROM PlayerEntity p\nINNER JOIN ServerEntity s ON s.id = p.server_id\nWHERE p.episode_id = ?\nORDER BY p.language ASC, s.name ASC", (Function1)var1_1, 1, arg_0 -> SelectWithServerQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Player.sq:selectWithServer";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(PlayerQueries this$0, SelectWithServerQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            PlayerQueries playerQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)playerQueries.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)var1_1.episode_id));
            return Unit.INSTANCE;
        }
    }
}

