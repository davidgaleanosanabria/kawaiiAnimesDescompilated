/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  app.cash.sqldelight.db.QueryResult$Value
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlSchema
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.reflect.KClass
 */
package com.darkdeveloper.kawaiianimes.db.composeapp;

import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlSchema;
import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.SearchedAnimeEntity;
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
import com.darkdeveloper.kawaiianimes.db.UserFavorite;
import com.darkdeveloper.kawaiianimes.db.UserView;
import com.darkdeveloper.kawaiianimes.db.UserWatchLater;
import com.darkdeveloper.kawaiianimes.db.UserWatching;
import com.darkdeveloper.kawaiianimes.db.ViewedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import com.darkdeveloper.kawaiianimes.db.composeapp.KawaiiDatabaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001az\u0010\b\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0000\"*\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00050\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006#"}, d2={"schema", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "Lkotlin/reflect/KClass;", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "getSchema", "(Lkotlin/reflect/KClass;)Lapp/cash/sqldelight/db/SqlSchema;", "newInstance", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "AnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity$Adapter;", "DownloadedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "SearchedAnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "UserFavoriteAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;", "UserViewAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;", "UserWatchLaterAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "UserWatchingAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;", "ViewedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "WatchProgressEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "KawaiiAnimesKMP:composeApp"})
public final class KawaiiDatabaseImplKt {
    public static final SqlSchema<QueryResult.Value<Unit>> getSchema(KClass<KawaiiDatabase> $this$schema) {
        Intrinsics.checkNotNullParameter($this$schema, (String)"<this>");
        return KawaiiDatabaseImpl.Schema.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final KawaiiDatabase newInstance(KClass<KawaiiDatabase> $this$newInstance, SqlDriver driver, AnimeEntity.Adapter AnimeEntityAdapter, DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, PlayerEntity.Adapter PlayerEntityAdapter, SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter, ServerEntity.Adapter ServerEntityAdapter, UserFavorite.Adapter UserFavoriteAdapter, UserView.Adapter UserViewAdapter, UserWatchLater.Adapter UserWatchLaterAdapter, UserWatching.Adapter UserWatchingAdapter, ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter, WatchProgressEntity.Adapter WatchProgressEntityAdapter) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter($this$newInstance, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)AnimeEntityAdapter, (String)"AnimeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)DownloadedEpisodeEntityAdapter, (String)"DownloadedEpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)EpisodeEntityAdapter, (String)"EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)PlayerEntityAdapter, (String)"PlayerEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)SearchedAnimeEntityAdapter, (String)"SearchedAnimeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)ServerEntityAdapter, (String)"ServerEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)UserFavoriteAdapter, (String)"UserFavoriteAdapter");
        Intrinsics.checkNotNullParameter((Object)UserViewAdapter, (String)"UserViewAdapter");
        Intrinsics.checkNotNullParameter((Object)UserWatchLaterAdapter, (String)"UserWatchLaterAdapter");
        Intrinsics.checkNotNullParameter((Object)UserWatchingAdapter, (String)"UserWatchingAdapter");
        Intrinsics.checkNotNullParameter((Object)ViewedEpisodeEntityAdapter, (String)"ViewedEpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)WatchProgressEntityAdapter, (String)"WatchProgressEntityAdapter");
        return new KawaiiDatabaseImpl((SqlDriver)var1_1, (AnimeEntity.Adapter)var2_2, (DownloadedEpisodeEntity.Adapter)var3_3, EpisodeEntityAdapter, PlayerEntityAdapter, SearchedAnimeEntityAdapter, ServerEntityAdapter, UserFavoriteAdapter, UserViewAdapter, UserWatchLaterAdapter, UserWatchingAdapter, ViewedEpisodeEntityAdapter, WatchProgressEntityAdapter);
    }
}

