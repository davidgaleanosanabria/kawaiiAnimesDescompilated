package com.darkdeveloper.kawaiianimes.data.local;

import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.db.SqlDriver;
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

/* JADX INFO: compiled from: DatabaseFactory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DatabaseFactoryKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0015\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"intAdapter", "com/darkdeveloper/kawaiianimes/data/local/DatabaseFactoryKt$intAdapter$1", "Lcom/darkdeveloper/kawaiianimes/data/local/DatabaseFactoryKt$intAdapter$1;", "createKawaiiDatabase", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "KawaiiAnimesKMP:composeApp"})
public final class DatabaseFactoryKt {
    private static final DatabaseFactoryKt$intAdapter$1 intAdapter = new ColumnAdapter<Integer, Long>() { // from class: com.darkdeveloper.kawaiianimes.data.local.DatabaseFactoryKt$intAdapter$1
        private static Integer decode(long databaseValue) {
            return Integer.valueOf((int) databaseValue);
        }

        private static Long encode(int value) {
            return Long.valueOf(value);
        }

        public final /* bridge */ /* synthetic */ Object decode(Object databaseValue) {
            return Integer.valueOf((int) ((Number) databaseValue).longValue());
        }

        public final /* bridge */ /* synthetic */ Object encode(Object value) {
            return Long.valueOf(((Number) value).intValue());
        }
    };

    public static final KawaiiDatabase createKawaiiDatabase(SqlDriver driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
        AnimeEntity.Adapter adapter = new AnimeEntity.Adapter(intAdapter, intAdapter, intAdapter, intAdapter, intAdapter);
        EpisodeEntity.Adapter adapter2 = new EpisodeEntity.Adapter(intAdapter, intAdapter, intAdapter);
        PlayerEntity.Adapter adapter3 = new PlayerEntity.Adapter(intAdapter, intAdapter, intAdapter);
        ServerEntity.Adapter adapter4 = new ServerEntity.Adapter(intAdapter, intAdapter, intAdapter);
        UserFavorite.Adapter adapter5 = new UserFavorite.Adapter(intAdapter, intAdapter);
        UserWatching.Adapter adapter6 = new UserWatching.Adapter(intAdapter, intAdapter);
        UserView.Adapter adapter7 = new UserView.Adapter(intAdapter, intAdapter);
        UserWatchLater.Adapter adapter8 = new UserWatchLater.Adapter(intAdapter, intAdapter);
        WatchProgressEntity.Adapter adapter9 = new WatchProgressEntity.Adapter(intAdapter, intAdapter, intAdapter, intAdapter);
        SearchedAnimeEntity.Adapter adapter10 = new SearchedAnimeEntity.Adapter(intAdapter);
        ViewedEpisodeEntity.Adapter adapter11 = new ViewedEpisodeEntity.Adapter(intAdapter, intAdapter, intAdapter);
        DatabaseFactoryKt$intAdapter$1 databaseFactoryKt$intAdapter$1 = intAdapter;
        return KawaiiDatabase.Companion.invoke(driver, adapter, new DownloadedEpisodeEntity.Adapter(intAdapter, intAdapter, intAdapter, intAdapter, intAdapter, intAdapter, databaseFactoryKt$intAdapter$1), adapter2, adapter3, adapter10, adapter4, adapter5, adapter7, adapter8, adapter6, adapter11, adapter9);
    }
}
