package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DatabaseMigrationManifest.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006J)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001cJQ\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002¢\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bÊ\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest;", "", "<init>", "()V", "platformSchemaTables", "", "", "tables", "", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "getTables", "()Ljava/util/List;", "copiedUserTables", "getCopiedUserTables", "validateCurrentSchema", "", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "applicationTables", "tableExists", "", "schema", "tableName", "tableColumns", "catalog", "name", "columns", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "user", "identityColumns", "copyPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "copyColumns", "(Ljava/lang/String;Ljava/util/List;[Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDatabaseMigrationManifest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1820#2,3:235\n2199#2:238\n832#2:239\n862#2,2:240\n2200#2:242\n777#2:244\n873#2,2:245\n1#3:243\n*S KotlinDebug\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest\n*L\n146#1:235,3\n160#1:238\n162#1:239\n162#1:240,2\n160#1:242\n136#1:244\n136#1:245,2\n*E\n"})
public final class DatabaseMigrationManifest {
    public static final DatabaseMigrationManifest INSTANCE = new DatabaseMigrationManifest();
    private static final Set<String> platformSchemaTables = SetsKt.setOf("android_metadata");
    private static final List<MigrationTableSpec> tables;
    private static final List<MigrationTableSpec> copiedUserTables;

    @JvmField
    private static int $stable;

    private DatabaseMigrationManifest() {
    }

    static {
        List<MigrationTableSpec> listListOf = CollectionsKt.listOf(new MigrationTableSpec[]{catalog("AnimeEntity", "id", "name", "name_alternative", "poster", "banner", "overview", "aired", "type", "status", "genres", "rating", "vote_average", "season", "broadcast", "prequel", "sequel", "related", "views", "updated_at"), catalog("EpisodeEntity", "id", "number", "anime_id", "created_at", "ad_rewarded", "updated_at"), catalog("PlayerEntity", "id", "link", "language", "server_id", "episode_id", "updated_at"), catalog("ServerEntity", "id", "name", "position", "embed", "status"), catalog("AppMigrationState", "id", "source"), user$default$fd652f0(INSTANCE, "WatchProgressEntity", CollectionsKt.listOf(new String[]{"episode_id", "user_id"}), new String[]{"episode_id", "user_id", "anime_id", "episode_number", "position_ms", "duration_ms", "completed", "updated_at"}, null, CollectionsKt.listOf(new String[]{"episode_id", "user_id", "anime_id", "episode_number", "position_ms", "duration_ms", "updated_at"}), 8), user$default$fd652f0(INSTANCE, "UserFavorite", CollectionsKt.listOf(new String[]{"anime_id", "user_id"}), new String[]{"anime_id", "user_id", "updated_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "UserView", CollectionsKt.listOf(new String[]{"anime_id", "user_id"}), new String[]{"anime_id", "user_id", "updated_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "UserWatching", CollectionsKt.listOf(new String[]{"anime_id", "user_id"}), new String[]{"anime_id", "user_id", "updated_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "UserWatchLater", CollectionsKt.listOf(new String[]{"anime_id", "user_id"}), new String[]{"anime_id", "user_id", "updated_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "ViewedEpisodeEntity", CollectionsKt.listOf(new String[]{"episode_id", "user_id"}), new String[]{"episode_id", "user_id", "anime_id", "viewed_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "SearchedAnimeEntity", CollectionsKt.listOf("anime_id"), new String[]{"anime_id", "visited_at"}, null, null, 24), user$default$fd652f0(INSTANCE, "DownloadedEpisodeEntity", CollectionsKt.listOf("id"), new String[]{"id", "owner_user_id", "anime_id", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "download_progress", "total_bytes", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at", "last_error"}, null, CollectionsKt.listOf(new String[]{"id", "anime_id", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "download_progress", "total_bytes", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at"}), 8), user$default$fd652f0(INSTANCE, "PointUnlockedEpisodeEntity", CollectionsKt.listOf("episode_id"), new String[]{"episode_id", "unlocked_at"}, MigrationCopyPolicy.IF_PRESENT, null, 16), user$default$fd652f0(INSTANCE, "NotificationEntry", CollectionsKt.listOf("id"), new String[]{"id", "owner_id", "title", "body", "sent_at", "received_at", "is_read"}, MigrationCopyPolicy.IF_PRESENT, null, 16)});
        tables = listListOf;
        List<MigrationTableSpec> $this$filterTo$iv$iv = listListOf;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((MigrationTableSpec) element$iv$iv).getCopyPolicy() != MigrationCopyPolicy.DO_NOT_COPY) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        copiedUserTables = (List) destination$iv$iv;
    }

    private static List<MigrationTableSpec> getTables() {
        return tables;
    }

    public static List<MigrationTableSpec> getCopiedUserTables() {
        return copiedUserTables;
    }

    public final void validateCurrentSchema(SqlDriver driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
        if (!(KawaiiDatabase.Companion.getSchema().getVersion() == 5)) {
            KawaiiDatabase.Companion companion2 = KawaiiDatabase.INSTANCE;
            throw new IllegalStateException(("La versión generada por SQLDelight (" + KawaiiDatabase.Companion.getSchema().getVersion() + ") no coincide con DB_VERSION (5)").toString());
        }
        Iterable $this$mapTo$iv = tables;
        Collection destination$iv = (Set) new LinkedHashSet();
        for (Object item$iv : $this$mapTo$iv) {
            MigrationTableSpec it = (MigrationTableSpec) item$iv;
            destination$iv.add(it.getName());
        }
        Set declaredTables = (Set) destination$iv;
        Set actualTables = (Set) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "SELECT name FROM sqlite_master WHERE type = 'table' AND name NOT LIKE 'sqlite_%'", DatabaseMigrationManifest::applicationTables$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
        Set missingTables = SetsKt.minus(declaredTables, actualTables);
        Set undeclaredTables = SetsKt.minus(actualTables, declaredTables);
        if (!missingTables.isEmpty()) {
            throw new IllegalStateException(("El esquema actual no contiene tablas declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted(missingTables)).toString());
        }
        if (!undeclaredTables.isEmpty()) {
            throw new IllegalStateException(("El esquema actual contiene tablas no declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted(undeclaredTables)).toString());
        }
        for (MigrationTableSpec spec : tables) {
            Set actualColumns = tableColumns$default$7a9199de(INSTANCE, driver, spec.getName(), null, 4);
            Iterable $this$filterNotTo$iv$iv = spec.getRequiredColumns();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                String p0 = (String) element$iv$iv;
                if (!actualColumns.contains(p0)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List missingColumns = (List) destination$iv$iv;
            Set undeclaredColumns = SetsKt.minus(actualColumns, CollectionsKt.toSet(spec.getRequiredColumns()));
            if (!missingColumns.isEmpty()) {
                throw new IllegalStateException((spec.getName() + " no contiene columnas obligatorias: " + missingColumns).toString());
            }
            if (!undeclaredColumns.isEmpty()) {
                throw new IllegalStateException((spec.getName() + " contiene columnas no declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted(undeclaredColumns)).toString());
            }
        }
    }

    private static Set<String> applicationTables(SqlDriver driver) {
        return (Set) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "SELECT name FROM sqlite_master WHERE type = 'table' AND name NOT LIKE 'sqlite_%'", DatabaseMigrationManifest::applicationTables$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
    }

    private static final QueryResult applicationTables$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Set names = new LinkedHashSet();
        while (((Boolean) cursor.next().getValue()).booleanValue()) {
            String it = cursor.getString(0);
            if (it != null) {
                String str = !platformSchemaTables.contains(it) ? it : null;
                String p0 = str;
                if (str != null) {
                    names.add(p0);
                }
            }
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(names));
    }

    public static boolean tableExists(SqlDriver driver, String schema, String tableName) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return ((Boolean) driver.executeQuery((Integer) null, "SELECT COUNT(*) FROM " + schema + ".sqlite_master WHERE type = 'table' AND name = ?", DatabaseMigrationManifest::tableExists$lambda$0, 1, (v1) -> {
            return tableExists$lambda$1(r5, v1);
        }).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    private static final QueryResult tableExists$lambda$0(SqlCursor cursor) {
        boolean z;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if ((l != null ? l.longValue() : 0L) > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Boolean.valueOf(z)));
    }

    private static final Unit tableExists$lambda$1(String $tableName, SqlPreparedStatement $this$executeQuery) {
        Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
        $this$executeQuery.bindString(0, $tableName);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Set tableColumns$default$7a9199de(DatabaseMigrationManifest databaseMigrationManifest, SqlDriver sqlDriver, String str, String str2, int i) {
        return tableColumns(sqlDriver, str, "main");
    }

    public static Set<String> tableColumns(SqlDriver driver, String tableName, String schema) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!(Intrinsics.areEqual(schema, "main") || Intrinsics.areEqual(schema, "bk"))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String escaped = StringsKt.replace$default(tableName, "'", "''", false, 4, (Object) null);
        return (Set) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "PRAGMA " + schema + ".table_info('" + escaped + "')", DatabaseMigrationManifest::tableColumns$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
    }

    private static final QueryResult tableColumns$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Set columns = new LinkedHashSet();
        while (((Boolean) cursor.next().getValue()).booleanValue()) {
            String p0 = cursor.getString(1);
            if (p0 != null) {
                columns.add(p0);
            }
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(columns));
    }

    private static MigrationTableSpec catalog(String name, String... columns) {
        return new MigrationTableSpec(name, ArraysKt.toList(columns), null, null, MigrationCopyPolicy.DO_NOT_COPY, null, 44);
    }

    private static MigrationTableSpec user(String name, List<String> identityColumns, String[] columns, MigrationCopyPolicy copyPolicy, List<String> copyColumns) {
        return new MigrationTableSpec(name, ArraysKt.toList(columns), copyColumns, identityColumns, copyPolicy, RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST);
    }

    private static /* synthetic */ MigrationTableSpec user$default$fd652f0(DatabaseMigrationManifest databaseMigrationManifest, String str, List list, String[] strArr, MigrationCopyPolicy migrationCopyPolicy, List list2, int i) {
        if ((i & 8) != 0) {
            migrationCopyPolicy = MigrationCopyPolicy.REQUIRED;
        }
        if ((i & 16) != 0) {
            list2 = ArraysKt.toList(strArr);
        }
        List list3 = list2;
        return new MigrationTableSpec(str, ArraysKt.toList(strArr), list3, list, migrationCopyPolicy, RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST);
    }
}
