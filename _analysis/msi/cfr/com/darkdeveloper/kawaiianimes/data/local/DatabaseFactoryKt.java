/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  app.cash.sqldelight.ColumnAdapter
 *  app.cash.sqldelight.db.SqlDriver
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.db.SqlDriver;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseFactoryKt;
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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0015\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u0007"}, d2={"intAdapter", "com/darkdeveloper/kawaiianimes/data/local/DatabaseFactoryKt$intAdapter$1", "Lcom/darkdeveloper/kawaiianimes/data/local/DatabaseFactoryKt$intAdapter$1;", "createKawaiiDatabase", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "KawaiiAnimesKMP:composeApp"})
public final class DatabaseFactoryKt {
    private static final intAdapter.1 intAdapter = new ColumnAdapter<Integer, Long>(){

        private static Integer decode(long databaseValue) {
            return (int)databaseValue;
        }

        private static Long encode(int value) {
            return value;
        }
    };

    public static final KawaiiDatabase createKawaiiDatabase(SqlDriver driver) {
        SqlDriver sqlDriver;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        AnimeEntity.Adapter adapter = new AnimeEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        EpisodeEntity.Adapter adapter2 = new EpisodeEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        PlayerEntity.Adapter adapter3 = new PlayerEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        ServerEntity.Adapter adapter4 = new ServerEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        UserFavorite.Adapter adapter5 = new UserFavorite.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        UserWatching.Adapter adapter6 = new UserWatching.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        UserView.Adapter adapter7 = new UserView.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        UserWatchLater.Adapter adapter8 = new UserWatchLater.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        WatchProgressEntity.Adapter adapter9 = new WatchProgressEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        SearchedAnimeEntity.Adapter adapter10 = new SearchedAnimeEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        ViewedEpisodeEntity.Adapter adapter11 = new ViewedEpisodeEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter), (ColumnAdapter<Integer, Long>)((ColumnAdapter)intAdapter));
        Object object = intAdapter;
        intAdapter.1 var13_13 = intAdapter;
        intAdapter.1 var14_14 = intAdapter;
        intAdapter.1 var15_15 = intAdapter;
        intAdapter.1 var16_16 = intAdapter;
        intAdapter.1 var17_17 = intAdapter;
        intAdapter.1 var18_18 = intAdapter;
        object = new DownloadedEpisodeEntity.Adapter((ColumnAdapter<Integer, Long>)((ColumnAdapter)var13_13), (ColumnAdapter<Integer, Long>)((ColumnAdapter)var14_14), (ColumnAdapter<Integer, Long>)((ColumnAdapter)var15_15), (ColumnAdapter<Integer, Long>)((ColumnAdapter)var16_16), (ColumnAdapter<Integer, Long>)((ColumnAdapter)var17_17), (ColumnAdapter<Integer, Long>)((ColumnAdapter)var18_18), (ColumnAdapter<Integer, Long>)((ColumnAdapter)object));
        return KawaiiDatabase.Companion.invoke(sqlDriver, adapter, (DownloadedEpisodeEntity.Adapter)object, adapter2, adapter3, adapter10, adapter4, adapter5, adapter7, adapter8, adapter6, adapter11, adapter9);
    }
}

