package com.darkdeveloper.kawaiianimes.db.composeapp;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.AfterVersion;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlSchema;
import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import com.darkdeveloper.kawaiianimes.db.AnimeQueries;
import com.darkdeveloper.kawaiianimes.db.AppMigrationQueries;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.NotificationQueries;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerQueries;
import com.darkdeveloper.kawaiianimes.db.PointUnlockedEpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.SearchedAnimeEntity;
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
import com.darkdeveloper.kawaiianimes.db.ServerQueries;
import com.darkdeveloper.kawaiianimes.db.UserDataQueries;
import com.darkdeveloper.kawaiianimes.db.UserFavorite;
import com.darkdeveloper.kawaiianimes.db.UserView;
import com.darkdeveloper.kawaiianimes.db.UserWatchLater;
import com.darkdeveloper.kawaiianimes.db.UserWatching;
import com.darkdeveloper.kawaiianimes.db.ViewedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: KawaiiDatabaseImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001CBo\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u000200X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u000204X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u000208X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020<X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020@X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl;", "Lapp/cash/sqldelight/TransacterImpl;", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "AnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity$Adapter;", "DownloadedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "SearchedAnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "UserFavoriteAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;", "UserViewAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;", "UserWatchLaterAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "UserWatchingAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;", "ViewedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "WatchProgressEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;)V", "animeQueries", "Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "getAnimeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AnimeQueries;", "appMigrationQueries", "Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "getAppMigrationQueries", "()Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "downloadedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "getDownloadedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "episodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "getEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "notificationQueries", "Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "getNotificationQueries", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "playerQueries", "Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "getPlayerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PlayerQueries;", "pointUnlockedEpisodeQueries", "Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "getPointUnlockedEpisodeQueries", "()Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "serverQueries", "Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "getServerQueries", "()Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "userDataQueries", "Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "getUserDataQueries", "()Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "Schema", "KawaiiAnimesKMP:composeApp"})
public final class KawaiiDatabaseImpl extends TransacterImpl implements KawaiiDatabase {
    private final AnimeQueries animeQueries;
    private final AppMigrationQueries appMigrationQueries;
    private final DownloadedEpisodeQueries downloadedEpisodeQueries;
    private final EpisodeQueries episodeQueries;
    private final NotificationQueries notificationQueries;
    private final PlayerQueries playerQueries;
    private final PointUnlockedEpisodeQueries pointUnlockedEpisodeQueries;
    private final ServerQueries serverQueries;
    private final UserDataQueries userDataQueries;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KawaiiDatabaseImpl(SqlDriver driver, AnimeEntity.Adapter AnimeEntityAdapter, DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, PlayerEntity.Adapter PlayerEntityAdapter, SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter, ServerEntity.Adapter ServerEntityAdapter, UserFavorite.Adapter UserFavoriteAdapter, UserView.Adapter UserViewAdapter, UserWatchLater.Adapter UserWatchLaterAdapter, UserWatching.Adapter UserWatchingAdapter, ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter, WatchProgressEntity.Adapter WatchProgressEntityAdapter) {
        super(driver);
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
        this.animeQueries = new AnimeQueries(driver, AnimeEntityAdapter, EpisodeEntityAdapter);
        this.appMigrationQueries = new AppMigrationQueries(driver);
        this.downloadedEpisodeQueries = new DownloadedEpisodeQueries(driver, DownloadedEpisodeEntityAdapter);
        this.episodeQueries = new EpisodeQueries(driver, EpisodeEntityAdapter, PlayerEntityAdapter);
        this.notificationQueries = new NotificationQueries(driver);
        this.playerQueries = new PlayerQueries(driver, PlayerEntityAdapter, EpisodeEntityAdapter, ServerEntityAdapter);
        this.pointUnlockedEpisodeQueries = new PointUnlockedEpisodeQueries(driver);
        this.serverQueries = new ServerQueries(driver, ServerEntityAdapter);
        this.userDataQueries = new UserDataQueries(driver, UserFavoriteAdapter, UserWatchingAdapter, UserViewAdapter, UserWatchLaterAdapter, WatchProgressEntityAdapter, EpisodeEntityAdapter, ViewedEpisodeEntityAdapter, SearchedAnimeEntityAdapter);
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final AnimeQueries getAnimeQueries() {
        return this.animeQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final AppMigrationQueries getAppMigrationQueries() {
        return this.appMigrationQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final DownloadedEpisodeQueries getDownloadedEpisodeQueries() {
        return this.downloadedEpisodeQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final EpisodeQueries getEpisodeQueries() {
        return this.episodeQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final NotificationQueries getNotificationQueries() {
        return this.notificationQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final PlayerQueries getPlayerQueries() {
        return this.playerQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final PointUnlockedEpisodeQueries getPointUnlockedEpisodeQueries() {
        return this.pointUnlockedEpisodeQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final ServerQueries getServerQueries() {
        return this.serverQueries;
    }

    @Override // com.darkdeveloper.kawaiianimes.db.KawaiiDatabase
    public final UserDataQueries getUserDataQueries() {
        return this.userDataQueries;
    }

    /* JADX INFO: compiled from: KawaiiDatabaseImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002JA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "<init>", "()V", "version", "", "getVersion", "()J", "create", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "create-0iQ1-z0", "(Lapp/cash/sqldelight/db/SqlDriver;)Ljava/lang/Object;", "migrateInternal", "oldVersion", "newVersion", "migrate", "callbacks", "", "Lapp/cash/sqldelight/db/AfterVersion;", "migrate-zeHU3Mk", "(Lapp/cash/sqldelight/db/SqlDriver;JJ[Lapp/cash/sqldelight/db/AfterVersion;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @SourceDebugExtension({"SMAP\nKawaiiDatabaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiDatabaseImpl.kt\ncom/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,358:1\n3938#2:359\n4474#2,2:360\n1227#3:362\n2199#3,2:363\n*S KotlinDebug\n*F\n+ 1 KawaiiDatabaseImpl.kt\ncom/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema\n*L\n343#1:359\n343#1:360,2\n344#1:362\n345#1:363,2\n*E\n"})
    public static final class Schema implements SqlSchema<QueryResult.Value<Unit>> {
        public static final Schema INSTANCE = new Schema();

        @JvmField
        private static int $stable;

        private Schema() {
        }

        public final long getVersion() {
            return 5L;
        }

        /* JADX INFO: renamed from: create-0iQ1-z0, reason: not valid java name */
        private static Object m519create0iQ1z0(SqlDriver driver) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE AnimeEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    name TEXT NOT NULL,\n    name_alternative TEXT,\n    poster TEXT,\n    banner TEXT,\n    overview TEXT,\n    aired TEXT,\n    type TEXT NOT NULL,\n    status INTEGER NOT NULL DEFAULT 0,\n    genres TEXT,\n    rating TEXT,\n    vote_average REAL NOT NULL DEFAULT 0.0,\n    season TEXT,\n    broadcast INTEGER NOT NULL DEFAULT 0,\n    prequel INTEGER,\n    sequel INTEGER,\n    related TEXT,\n    views INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE AppMigrationState (\n    id INTEGER PRIMARY KEY NOT NULL,\n    source TEXT NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE DownloadedEpisodeEntity (\n    id TEXT PRIMARY KEY NOT NULL,              -- ID único: dl_{animeId}_{ep}_{lang}_{uuid}\n    anime_id INTEGER NOT NULL,\n    anime_name TEXT NOT NULL,\n    anime_poster TEXT,\n    episode_number INTEGER NOT NULL,\n    episode_id INTEGER NOT NULL,\n    language INTEGER NOT NULL DEFAULT 0, -- 0=Sub, 1=Lat, 2=Cas\n    server_name TEXT NOT NULL,\n    player_id INTEGER NOT NULL,\n    download_status INTEGER NOT NULL DEFAULT 0, -- 0=PENDING, 1=DOWNLOADING, 2=PAUSED, 3=COMPLETED, 4=FAILED, 5=QUEUED\n    download_progress REAL NOT NULL DEFAULT 0.0,       -- 0.0–1.0\n    total_bytes INTEGER NOT NULL DEFAULT 0,\n    downloaded_bytes INTEGER NOT NULL DEFAULT 0,\n    local_path TEXT,\n    stream_url TEXT,                           -- URL del stream (expira cada ~4h)\n    created_at TEXT NOT NULL DEFAULT '',\n    completed_at TEXT,\n    last_error TEXT,\n    owner_user_id INTEGER NOT NULL DEFAULT 0 -- Cuenta que creó la descarga; 0=legacy sin reclamar\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE EpisodeEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    number INTEGER NOT NULL,\n    anime_id INTEGER NOT NULL,\n    created_at TEXT NOT NULL DEFAULT '',\n    ad_rewarded INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE NotificationEntry (\n    id TEXT NOT NULL PRIMARY KEY,\n    owner_id INTEGER NOT NULL,\n    title TEXT NOT NULL,\n    body TEXT NOT NULL,\n    sent_at INTEGER NOT NULL,\n    received_at INTEGER NOT NULL,\n    is_read INTEGER NOT NULL DEFAULT 0\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE PlayerEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    link TEXT NOT NULL,\n    language TEXT NOT NULL,\n    server_id INTEGER NOT NULL,\n    episode_id INTEGER NOT NULL,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE PointUnlockedEpisodeEntity (\n    episode_id INTEGER PRIMARY KEY NOT NULL,\n    unlocked_at INTEGER NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE ServerEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    name TEXT NOT NULL,\n    position INTEGER NOT NULL DEFAULT 0,\n    embed TEXT,\n    status INTEGER\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserFavorite (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserWatching (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserView (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserWatchLater (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE WatchProgressEntity (\n    episode_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    anime_id INTEGER NOT NULL,\n    episode_number INTEGER NOT NULL,\n    position_ms INTEGER NOT NULL DEFAULT 0,\n    duration_ms INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    completed INTEGER NOT NULL DEFAULT 0,\n    PRIMARY KEY (episode_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE SearchedAnimeEntity (\n    anime_id INTEGER PRIMARY KEY NOT NULL,\n    visited_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE ViewedEpisodeEntity (\n    episode_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    anime_id INTEGER NOT NULL,\n    viewed_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (episode_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_name ON AnimeEntity(name)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_status ON AnimeEntity(status)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_type ON AnimeEntity(type)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_updated_at ON AnimeEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_broadcast ON AnimeEntity(broadcast)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_views ON AnimeEntity(views)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_anime_id ON DownloadedEpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_status ON DownloadedEpisodeEntity(download_status)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_owner ON DownloadedEpisodeEntity(owner_user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_anime_id ON EpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_created_at ON EpisodeEntity(created_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_anime_number ON EpisodeEntity(anime_id, number)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_updated_id ON EpisodeEntity(updated_at, id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX notification_owner_date ON NotificationEntry(owner_id, received_at DESC)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_episode_id ON PlayerEntity(episode_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_episode_language ON PlayerEntity(episode_id, language)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_updated_at ON PlayerEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_anime ON WatchProgressEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_updated ON WatchProgressEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_user ON WatchProgressEntity(user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_user_anime ON WatchProgressEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_anime ON ViewedEpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_user ON ViewedEpisodeEntity(user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_user_anime ON ViewedEpisodeEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
            return QueryResult.Companion.getUnit-mlR-ZEE();
        }

        private static void migrateInternal(SqlDriver driver, long oldVersion, long newVersion) {
            if (oldVersion <= 1 && newVersion > 1) {
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE AppMigrationState (\n    id INTEGER PRIMARY KEY NOT NULL,\n    source TEXT NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "INSERT INTO AppMigrationState(id, source) VALUES (1, 'KMP_SCHEMA_UPGRADE')", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE PointUnlockedEpisodeEntity (\n    episode_id INTEGER PRIMARY KEY NOT NULL,\n    unlocked_at INTEGER NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
            }
            if (oldVersion <= 2 && newVersion > 2) {
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "ALTER TABLE DownloadedEpisodeEntity ADD COLUMN last_error TEXT", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "ALTER TABLE DownloadedEpisodeEntity ADD COLUMN owner_user_id INTEGER NOT NULL DEFAULT 0", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_owner ON DownloadedEpisodeEntity(owner_user_id)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "ALTER TABLE WatchProgressEntity ADD COLUMN completed INTEGER NOT NULL DEFAULT 0", 0, (Function1) null, 8, (Object) null);
            }
            if (oldVersion <= 3 && newVersion > 3) {
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX IF NOT EXISTS idx_progress_user_anime ON WatchProgressEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX IF NOT EXISTS idx_viewed_user_anime ON ViewedEpisodeEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "ALTER TABLE EpisodeEntity ADD COLUMN updated_at TEXT NOT NULL DEFAULT ''", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_updated_id ON EpisodeEntity(updated_at, id)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "UPDATE AppMigrationState SET source = 'KMP_SCHEMA_UPGRADE' WHERE id = 1", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE NotificationEntry (\n    id TEXT NOT NULL PRIMARY KEY,\n    owner_id INTEGER NOT NULL,\n    title TEXT NOT NULL,\n    body TEXT NOT NULL,\n    sent_at INTEGER NOT NULL,\n    received_at INTEGER NOT NULL,\n    is_read INTEGER NOT NULL DEFAULT 0\n)", 0, (Function1) null, 8, (Object) null);
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX notification_owner_date ON NotificationEntry(owner_id, received_at DESC)", 0, (Function1) null, 8, (Object) null);
            }
            if (oldVersion <= 4 && newVersion > 4) {
                SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "UPDATE AppMigrationState SET source = 'KMP_SCHEMA_UPGRADE' WHERE id = 1", 0, (Function1) null, 8, (Object) null);
            }
        }

        /* JADX INFO: renamed from: migrate-zeHU3Mk, reason: not valid java name */
        private Object m520migratezeHU3Mk(SqlDriver driver, long oldVersion, long newVersion, AfterVersion... callbacks) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            long lastVersion = oldVersion;
            Collection destination$iv$iv = new ArrayList();
            for (AfterVersion afterVersion : callbacks) {
                long afterVersion2 = afterVersion.getAfterVersion();
                boolean z = oldVersion <= afterVersion2 && afterVersion2 < newVersion;
                if (z) {
                    destination$iv$iv.add(afterVersion);
                }
            }
            for (AfterVersion callback : CollectionsKt.sortedWith((List) destination$iv$iv, new KawaiiDatabaseImpl$Schema$migratezeHU3Mk$$inlined$sortedBy$1())) {
                migrateInternal(driver, lastVersion, callback.getAfterVersion() + 1);
                callback.getBlock().invoke(driver);
                lastVersion = callback.getAfterVersion() + 1;
            }
            if (lastVersion < newVersion) {
                migrateInternal(driver, lastVersion, newVersion);
            }
            return QueryResult.Companion.getUnit-mlR-ZEE();
        }

        public final /* bridge */ /* synthetic */ QueryResult create(SqlDriver driver) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE AnimeEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    name TEXT NOT NULL,\n    name_alternative TEXT,\n    poster TEXT,\n    banner TEXT,\n    overview TEXT,\n    aired TEXT,\n    type TEXT NOT NULL,\n    status INTEGER NOT NULL DEFAULT 0,\n    genres TEXT,\n    rating TEXT,\n    vote_average REAL NOT NULL DEFAULT 0.0,\n    season TEXT,\n    broadcast INTEGER NOT NULL DEFAULT 0,\n    prequel INTEGER,\n    sequel INTEGER,\n    related TEXT,\n    views INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE AppMigrationState (\n    id INTEGER PRIMARY KEY NOT NULL,\n    source TEXT NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE DownloadedEpisodeEntity (\n    id TEXT PRIMARY KEY NOT NULL,              -- ID único: dl_{animeId}_{ep}_{lang}_{uuid}\n    anime_id INTEGER NOT NULL,\n    anime_name TEXT NOT NULL,\n    anime_poster TEXT,\n    episode_number INTEGER NOT NULL,\n    episode_id INTEGER NOT NULL,\n    language INTEGER NOT NULL DEFAULT 0, -- 0=Sub, 1=Lat, 2=Cas\n    server_name TEXT NOT NULL,\n    player_id INTEGER NOT NULL,\n    download_status INTEGER NOT NULL DEFAULT 0, -- 0=PENDING, 1=DOWNLOADING, 2=PAUSED, 3=COMPLETED, 4=FAILED, 5=QUEUED\n    download_progress REAL NOT NULL DEFAULT 0.0,       -- 0.0–1.0\n    total_bytes INTEGER NOT NULL DEFAULT 0,\n    downloaded_bytes INTEGER NOT NULL DEFAULT 0,\n    local_path TEXT,\n    stream_url TEXT,                           -- URL del stream (expira cada ~4h)\n    created_at TEXT NOT NULL DEFAULT '',\n    completed_at TEXT,\n    last_error TEXT,\n    owner_user_id INTEGER NOT NULL DEFAULT 0 -- Cuenta que creó la descarga; 0=legacy sin reclamar\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE EpisodeEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    number INTEGER NOT NULL,\n    anime_id INTEGER NOT NULL,\n    created_at TEXT NOT NULL DEFAULT '',\n    ad_rewarded INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE NotificationEntry (\n    id TEXT NOT NULL PRIMARY KEY,\n    owner_id INTEGER NOT NULL,\n    title TEXT NOT NULL,\n    body TEXT NOT NULL,\n    sent_at INTEGER NOT NULL,\n    received_at INTEGER NOT NULL,\n    is_read INTEGER NOT NULL DEFAULT 0\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE PlayerEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    link TEXT NOT NULL,\n    language TEXT NOT NULL,\n    server_id INTEGER NOT NULL,\n    episode_id INTEGER NOT NULL,\n    updated_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE PointUnlockedEpisodeEntity (\n    episode_id INTEGER PRIMARY KEY NOT NULL,\n    unlocked_at INTEGER NOT NULL\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE ServerEntity (\n    id INTEGER PRIMARY KEY NOT NULL,\n    name TEXT NOT NULL,\n    position INTEGER NOT NULL DEFAULT 0,\n    embed TEXT,\n    status INTEGER\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserFavorite (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserWatching (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserView (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE UserWatchLater (\n    anime_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (anime_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE WatchProgressEntity (\n    episode_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    anime_id INTEGER NOT NULL,\n    episode_number INTEGER NOT NULL,\n    position_ms INTEGER NOT NULL DEFAULT 0,\n    duration_ms INTEGER NOT NULL DEFAULT 0,\n    updated_at TEXT NOT NULL DEFAULT '',\n    completed INTEGER NOT NULL DEFAULT 0,\n    PRIMARY KEY (episode_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE SearchedAnimeEntity (\n    anime_id INTEGER PRIMARY KEY NOT NULL,\n    visited_at TEXT NOT NULL DEFAULT ''\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE TABLE ViewedEpisodeEntity (\n    episode_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL DEFAULT 0,\n    anime_id INTEGER NOT NULL,\n    viewed_at TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (episode_id, user_id)\n)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_name ON AnimeEntity(name)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_status ON AnimeEntity(status)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_type ON AnimeEntity(type)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_updated_at ON AnimeEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_broadcast ON AnimeEntity(broadcast)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_anime_views ON AnimeEntity(views)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_anime_id ON DownloadedEpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_status ON DownloadedEpisodeEntity(download_status)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_download_owner ON DownloadedEpisodeEntity(owner_user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_anime_id ON EpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_created_at ON EpisodeEntity(created_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_anime_number ON EpisodeEntity(anime_id, number)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_episode_updated_id ON EpisodeEntity(updated_at, id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX notification_owner_date ON NotificationEntry(owner_id, received_at DESC)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_episode_id ON PlayerEntity(episode_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_episode_language ON PlayerEntity(episode_id, language)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_player_updated_at ON PlayerEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_anime ON WatchProgressEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_updated ON WatchProgressEntity(updated_at)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_user ON WatchProgressEntity(user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_progress_user_anime ON WatchProgressEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_anime ON ViewedEpisodeEntity(anime_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_user ON ViewedEpisodeEntity(user_id)", 0, (Function1) null, 8, (Object) null);
            SqlDriver.DefaultImpls.execute$default(driver, (Integer) null, "CREATE INDEX idx_viewed_user_anime ON ViewedEpisodeEntity(user_id, anime_id)", 0, (Function1) null, 8, (Object) null);
            return QueryResult.Value.box-impl(QueryResult.Companion.getUnit-mlR-ZEE());
        }

        public final /* bridge */ /* synthetic */ QueryResult migrate(SqlDriver driver, long oldVersion, long newVersion, AfterVersion[] callbacks) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            long afterVersion = oldVersion;
            ArrayList arrayList = new ArrayList();
            for (AfterVersion afterVersion2 : callbacks) {
                long afterVersion3 = afterVersion2.getAfterVersion();
                boolean z = oldVersion <= afterVersion3 && afterVersion3 < newVersion;
                if (z) {
                    arrayList.add(afterVersion2);
                }
            }
            for (AfterVersion afterVersion4 : CollectionsKt.sortedWith(arrayList, new KawaiiDatabaseImpl$Schema$migratezeHU3Mk$$inlined$sortedBy$1())) {
                migrateInternal(driver, afterVersion, afterVersion4.getAfterVersion() + 1);
                afterVersion4.getBlock().invoke(driver);
                afterVersion = afterVersion4.getAfterVersion() + 1;
            }
            if (afterVersion < newVersion) {
                migrateInternal(driver, afterVersion, newVersion);
            }
            return QueryResult.Value.box-impl(QueryResult.Companion.getUnit-mlR-ZEE());
        }
    }
}
