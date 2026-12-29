package com.darkdeveloper.kawaiianimes.db;

import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlSchema;
import com.darkdeveloper.kawaiianimes.db.composeapp.KawaiiDatabaseImpl;
import com.darkdeveloper.kawaiianimes.db.composeapp.KawaiiDatabaseImplKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: KawaiiDatabase.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/KawaiiDatabase.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 &2\u00020\u0001:\u0001&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "Lapp/cash/sqldelight/Transacter;", "animeQueries", "Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "getAnimeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "appMigrationQueries", "Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "getAppMigrationQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "downloadedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "getDownloadedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "episodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "getEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "notificationQueries", "Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "getNotificationQueries", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "playerQueries", "Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "getPlayerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "pointUnlockedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getPointUnlockedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "serverQueries", "Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getServerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "userDataQueries", "Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "getUserDataQueries", "()Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface KawaiiDatabase extends Transacter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    AnimeQueries getAnimeQueries();

    AppMigrationQueries getAppMigrationQueries();

    DownloadedEpisodeQueries getDownloadedEpisodeQueries();

    EpisodeQueries getEpisodeQueries();

    NotificationQueries getNotificationQueries();

    PlayerQueries getPlayerQueries();

    PointUnlockedEpisodeQueries getPointUnlockedEpisodeQueries();

    ServerQueries getServerQueries();

    UserDataQueries getUserDataQueries();

    /* JADX INFO: compiled from: KawaiiDatabase.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/KawaiiDatabase$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jq\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0086\u0002J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006)"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase$Companion;", "", "<init>", "()V", "Schema", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "getSchema", "()Lapp/cash/sqldelight/db/SqlSchema;", "invoke", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "AnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity$Adapter;", "DownloadedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "SearchedAnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "UserFavoriteAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;", "UserViewAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;", "UserWatchLaterAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "UserWatchingAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;", "ViewedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "WatchProgressEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "allTableNames", "", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static KawaiiDatabase invoke(SqlDriver driver, AnimeEntity.Adapter AnimeEntityAdapter, DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, PlayerEntity.Adapter PlayerEntityAdapter, SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter, ServerEntity.Adapter ServerEntityAdapter, UserFavorite.Adapter UserFavoriteAdapter, UserView.Adapter UserViewAdapter, UserWatchLater.Adapter UserWatchLaterAdapter, UserWatching.Adapter UserWatchingAdapter, ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter, WatchProgressEntity.Adapter WatchProgressEntityAdapter) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            Intrinsics.checkNotNullParameter(AnimeEntityAdapter, "AnimeEntityAdapter");
            Intrinsics.checkNotNullParameter(DownloadedEpisodeEntityAdapter, "DownloadedEpisodeEntityAdapter");
            Intrinsics.checkNotNullParameter(EpisodeEntityAdapter, "EpisodeEntityAdapter");
            Intrinsics.checkNotNullParameter(PlayerEntityAdapter, "PlayerEntityAdapter");
            Intrinsics.checkNotNullParameter(SearchedAnimeEntityAdapter, "SearchedAnimeEntityAdapter");
            Intrinsics.checkNotNullParameter(ServerEntityAdapter, "ServerEntityAdapter");
            Intrinsics.checkNotNullParameter(UserFavoriteAdapter, "UserFavoriteAdapter");
            Intrinsics.checkNotNullParameter(UserViewAdapter, "UserViewAdapter");
            Intrinsics.checkNotNullParameter(UserWatchLaterAdapter, "UserWatchLaterAdapter");
            Intrinsics.checkNotNullParameter(UserWatchingAdapter, "UserWatchingAdapter");
            Intrinsics.checkNotNullParameter(ViewedEpisodeEntityAdapter, "ViewedEpisodeEntityAdapter");
            Intrinsics.checkNotNullParameter(WatchProgressEntityAdapter, "WatchProgressEntityAdapter");
            return KawaiiDatabaseImplKt.newInstance(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), driver, AnimeEntityAdapter, DownloadedEpisodeEntityAdapter, EpisodeEntityAdapter, PlayerEntityAdapter, SearchedAnimeEntityAdapter, ServerEntityAdapter, UserFavoriteAdapter, UserViewAdapter, UserWatchLaterAdapter, UserWatchingAdapter, ViewedEpisodeEntityAdapter, WatchProgressEntityAdapter);
        }

        private static List<String> allTableNames() {
            return CollectionsKt.listOf(new String[]{"AnimeEntity", "AppMigrationState", "DownloadedEpisodeEntity", "EpisodeEntity", "NotificationEntry", "PlayerEntity", "PointUnlockedEpisodeEntity", "SearchedAnimeEntity", "ServerEntity", "UserFavorite", "UserView", "UserWatchLater", "UserWatching", "ViewedEpisodeEntity", "WatchProgressEntity"});
        }

        public static SqlSchema<QueryResult.Value<Unit>> getSchema() {
            Intrinsics.checkNotNullParameter(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), "<this>");
            return KawaiiDatabaseImpl.Schema.INSTANCE;
        }
    }
}
