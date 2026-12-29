/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.QueryResult$Value
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlDriver$DefaultImpls
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.data.local.MigrationCopyPolicy;
import com.darkdeveloper.kawaiianimes.data.local.MigrationTableSpec;
import com.darkdeveloper.kawaiianimes.data.local.RestoredRowsPolicy;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006J)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u0006H\u0002\u00a2\u0006\u0002\u0010\u001cJQ\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002\u00a2\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00ca\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest;", "", "<init>", "()V", "platformSchemaTables", "", "", "tables", "", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "getTables", "()Ljava/util/List;", "copiedUserTables", "getCopiedUserTables", "validateCurrentSchema", "", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "applicationTables", "tableExists", "", "schema", "tableName", "tableColumns", "catalog", "name", "columns", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "user", "identityColumns", "copyPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "copyColumns", "(Ljava/lang/String;Ljava/util/List;[Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDatabaseMigrationManifest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1820#2,3:235\n2199#2:238\n832#2:239\n862#2,2:240\n2200#2:242\n777#2:244\n873#2,2:245\n1#3:243\n*S KotlinDebug\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/DatabaseMigrationManifest\n*L\n146#1:235,3\n160#1:238\n162#1:239\n162#1:240,2\n160#1:242\n136#1:244\n136#1:245,2\n*E\n"})
public final class DatabaseMigrationManifest {
    public static final DatabaseMigrationManifest INSTANCE = new DatabaseMigrationManifest();
    private static final Set<String> platformSchemaTables = SetsKt.setOf((Object)"android_metadata");
    private static final List<MigrationTableSpec> tables;
    private static final List<MigrationTableSpec> copiedUserTables;
    @JvmField
    private static int $stable;

    private DatabaseMigrationManifest() {
    }

    private static List<MigrationTableSpec> getTables() {
        return tables;
    }

    public static List<MigrationTableSpec> getCopiedUserTables() {
        return copiedUserTables;
    }

    /*
     * WARNING - void declaration
     */
    public final void validateCurrentSchema(SqlDriver driver) {
        SqlDriver it;
        Object object;
        void $this$mapTo$iv;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        if (!(KawaiiDatabase.Companion.getSchema().getVersion() == 5L)) {
            String string2 = "La versi\u00f3n generada por SQLDelight (" + KawaiiDatabase.Companion.getSchema().getVersion() + ") no coincide con DB_VERSION (5)";
            throw new IllegalStateException(string2.toString());
        }
        Iterator iterator = tables;
        Collection destination$iv = new LinkedHashSet();
        Iterator iterator2 = $this$mapTo$iv.iterator();
        while (iterator2.hasNext()) {
            Object item$iv = iterator2.next();
            item$iv = (MigrationTableSpec)item$iv;
            object = destination$iv;
            object.add(it.getName());
        }
        Set declaredTables = (Set)destination$iv;
        it = driver;
        Set actualTables = (Set)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)it, null, (String)"SELECT name FROM sqlite_master WHERE type = 'table' AND name NOT LIKE 'sqlite_%'", DatabaseMigrationManifest::applicationTables$lambda$0, (int)0, null, (int)16, null).getValue();
        Set missingTables = SetsKt.minus((Set)declaredTables, (Iterable)actualTables);
        Iterable<Object> undeclaredTables2 = SetsKt.minus((Set)((Object)iterator), (Iterable)declaredTables);
        if (!missingTables.isEmpty()) {
            iterator = "El esquema actual no contiene tablas declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted((Iterable)missingTables);
            throw new IllegalStateException(iterator.toString());
        }
        if (!undeclaredTables2.isEmpty()) {
            iterator = "El esquema actual contiene tablas no declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted((Iterable)undeclaredTables2);
            throw new IllegalStateException(iterator.toString());
        }
        undeclaredTables2 = tables;
        for (Iterable<Object> undeclaredTables2 : undeclaredTables2) {
            Iterator $this$filterNotTo$iv$iv;
            MigrationTableSpec spec = (MigrationTableSpec)((Object)undeclaredTables2);
            Set actualColumns = DatabaseMigrationManifest.tableColumns$default$7a9199de(INSTANCE, driver, spec.getName(), null, 4);
            object = spec.getRequiredColumns();
            Collection destination$iv$iv = new ArrayList();
            $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
            while ($this$filterNotTo$iv$iv.hasNext()) {
                Object element$iv$iv = $this$filterNotTo$iv$iv.next();
                String p0 = (String)element$iv$iv;
                if (actualColumns.contains(p0)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List missingColumns = (List)destination$iv$iv;
            Object undeclaredColumns = SetsKt.minus((Set)actualColumns, (Iterable)CollectionsKt.toSet((Iterable)spec.getRequiredColumns()));
            if (!missingColumns.isEmpty()) {
                undeclaredColumns = spec.getName() + " no contiene columnas obligatorias: " + missingColumns;
                throw new IllegalStateException(undeclaredColumns.toString());
            }
            if (undeclaredColumns.isEmpty()) continue;
            object = ((MigrationTableSpec)((Object)iterator2)).getName() + " contiene columnas no declaradas en DatabaseMigrationManifest: " + CollectionsKt.sorted((Iterable)((Iterable)undeclaredColumns));
            throw new IllegalStateException(object.toString());
        }
    }

    private static Set<String> applicationTables(SqlDriver driver) {
        return (Set)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)"SELECT name FROM sqlite_master WHERE type = 'table' AND name NOT LIKE 'sqlite_%'", DatabaseMigrationManifest::applicationTables$lambda$0, (int)0, null, (int)16, null).getValue();
    }

    /*
     * WARNING - void declaration
     */
    public static boolean tableExists(SqlDriver driver, String schema, String tableName) {
        void var2_2;
        void var1_1;
        SqlDriver sqlDriver;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        return (Boolean)sqlDriver.executeQuery(null, "SELECT COUNT(*) FROM " + (String)var1_1 + ".sqlite_master WHERE type = 'table' AND name = ?", DatabaseMigrationManifest::tableExists$lambda$0, 1, arg_0 -> DatabaseMigrationManifest.tableExists$lambda$1((String)var2_2, arg_0)).getValue();
    }

    /*
     * WARNING - void declaration
     */
    public static Set<String> tableColumns(SqlDriver driver, String tableName, String schema) {
        void var1_1;
        void var2_2;
        SqlDriver sqlDriver;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        if (!(Intrinsics.areEqual((Object)schema, (Object)"main") || Intrinsics.areEqual((Object)schema, (Object)"bk"))) {
            driver = "Failed requirement.";
            throw new IllegalArgumentException(driver.toString());
        }
        String escaped = StringsKt.replace$default((String)tableName, (String)"'", (String)"''", (boolean)false, (int)4, null);
        return (Set)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)sqlDriver, null, (String)("PRAGMA " + (String)var2_2 + ".table_info('" + (String)var1_1 + "')"), DatabaseMigrationManifest::tableColumns$lambda$0, (int)0, null, (int)16, null).getValue();
    }

    public static /* synthetic */ Set tableColumns$default$7a9199de(DatabaseMigrationManifest databaseMigrationManifest, SqlDriver sqlDriver, String string2, String string3, int n) {
        string3 = "main";
        return DatabaseMigrationManifest.tableColumns(sqlDriver, string2, string3);
    }

    /*
     * WARNING - void declaration
     */
    private static MigrationTableSpec catalog(String name, String ... columns) {
        void var1_1;
        String string2;
        return new MigrationTableSpec(string2, ArraysKt.toList((Object[])var1_1), null, null, MigrationCopyPolicy.DO_NOT_COPY, null, 44);
    }

    /*
     * WARNING - void declaration
     */
    private static MigrationTableSpec user(String name, List<String> identityColumns, String[] columns, MigrationCopyPolicy copyPolicy, List<String> copyColumns) {
        void var3_3;
        void var1_1;
        void var2_2;
        String string2;
        return new MigrationTableSpec(string2, ArraysKt.toList((Object[])var2_2), copyColumns, (List<String>)var1_1, (MigrationCopyPolicy)var3_3, RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST);
    }

    private static /* synthetic */ MigrationTableSpec user$default$fd652f0(DatabaseMigrationManifest objectArray, String objectArray2, List objectArray3, String[] object, MigrationCopyPolicy object2, List list, int n) {
        if ((n & 8) != 0) {
            object2 = MigrationCopyPolicy.REQUIRED;
        }
        if ((n & 0x10) != 0) {
            list = ArraysKt.toList((Object[])object);
        }
        Object[] objectArray4 = objectArray2;
        Object[] objectArray5 = objectArray3;
        Object[] objectArray6 = object;
        MigrationCopyPolicy migrationCopyPolicy = object2;
        object2 = list;
        object = migrationCopyPolicy;
        objectArray3 = objectArray6;
        objectArray2 = objectArray5;
        objectArray = objectArray4;
        return new MigrationTableSpec((String)objectArray, ArraysKt.toList((Object[])objectArray3), (List<String>)object2, (List<String>)objectArray2, (MigrationCopyPolicy)((Object)object), RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST);
    }

    /*
     * WARNING - void declaration
     */
    private static final QueryResult applicationTables$lambda$0(SqlCursor cursor) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Set names = new LinkedHashSet();
        while (((Boolean)cursor.next().getValue()).booleanValue()) {
            void var3_3;
            String it;
            String string2 = cursor.getString(0);
            if (string2 == null || (string2 = !platformSchemaTables.contains(it = string2) ? string2 : null) == null) continue;
            String p0 = string2;
            names.add(var3_3);
        }
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)var1_1));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult tableExists$lambda$0(SqlCursor cursor) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l = sqlCursor.getLong(0);
            if ((l != null ? l : 0L) > 0L) {
                bl = true;
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)bl));
            }
        }
        bl = false;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)bl));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit tableExists$lambda$1(String $tableName, SqlPreparedStatement $this$executeQuery) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
        var1_1.bindString(0, string2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final QueryResult tableColumns$lambda$0(SqlCursor cursor) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Set columns = new LinkedHashSet();
        while (((Boolean)cursor.next().getValue()).booleanValue()) {
            void var2_2;
            if (cursor.getString(1) == null) continue;
            columns.add(var2_2);
        }
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    static {
        Object[] objectArray = new MigrationTableSpec[15];
        Object object = objectArray;
        Object[] objectArray2 = new String[19];
        Object[] objectArray3 = objectArray2;
        objectArray2[0] = "id";
        objectArray3[1] = "name";
        objectArray3[2] = "name_alternative";
        objectArray3[3] = "poster";
        objectArray3[4] = "banner";
        objectArray3[5] = "overview";
        objectArray3[6] = "aired";
        objectArray3[7] = "type";
        objectArray3[8] = "status";
        objectArray3[9] = "genres";
        objectArray3[10] = "rating";
        objectArray3[11] = "vote_average";
        objectArray3[12] = "season";
        objectArray3[13] = "broadcast";
        objectArray3[14] = "prequel";
        objectArray3[15] = "sequel";
        objectArray3[16] = "related";
        objectArray3[17] = "views";
        objectArray3[18] = "updated_at";
        objectArray[0] = DatabaseMigrationManifest.catalog("AnimeEntity", (String[])objectArray3);
        String[] stringArray = new String[6];
        objectArray3 = stringArray;
        stringArray[0] = "id";
        objectArray3[1] = "number";
        objectArray3[2] = "anime_id";
        objectArray3[3] = "created_at";
        objectArray3[4] = "ad_rewarded";
        objectArray3[5] = "updated_at";
        object[1] = DatabaseMigrationManifest.catalog("EpisodeEntity", (String[])objectArray3);
        String[] stringArray2 = new String[6];
        objectArray3 = stringArray2;
        stringArray2[0] = "id";
        objectArray3[1] = "link";
        objectArray3[2] = "language";
        objectArray3[3] = "server_id";
        objectArray3[4] = "episode_id";
        objectArray3[5] = "updated_at";
        object[2] = DatabaseMigrationManifest.catalog("PlayerEntity", (String[])objectArray3);
        String[] stringArray3 = new String[5];
        objectArray3 = stringArray3;
        stringArray3[0] = "id";
        objectArray3[1] = "name";
        objectArray3[2] = "position";
        objectArray3[3] = "embed";
        objectArray3[4] = "status";
        object[3] = DatabaseMigrationManifest.catalog("ServerEntity", (String[])objectArray3);
        String[] stringArray4 = new String[2];
        objectArray3 = stringArray4;
        stringArray4[0] = "id";
        objectArray3[1] = "source";
        object[4] = DatabaseMigrationManifest.catalog("AppMigrationState", (String[])objectArray3);
        String[] stringArray5 = new String[2];
        objectArray3 = stringArray5;
        stringArray5[0] = "episode_id";
        objectArray3[1] = "user_id";
        List list = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray6 = new String[8];
        objectArray3 = stringArray6;
        stringArray6[0] = "episode_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "anime_id";
        objectArray3[3] = "episode_number";
        objectArray3[4] = "position_ms";
        objectArray3[5] = "duration_ms";
        objectArray3[6] = "completed";
        objectArray3[7] = "updated_at";
        Object[] objectArray4 = objectArray3;
        String[] stringArray7 = new String[7];
        objectArray3 = stringArray7;
        stringArray7[0] = "episode_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "anime_id";
        objectArray3[3] = "episode_number";
        objectArray3[4] = "position_ms";
        objectArray3[5] = "duration_ms";
        objectArray3[6] = "updated_at";
        object[5] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "WatchProgressEntity", list, (String[])objectArray4, null, CollectionsKt.listOf((Object[])objectArray3), 8);
        String[] stringArray8 = new String[2];
        objectArray3 = stringArray8;
        stringArray8[0] = "anime_id";
        objectArray3[1] = "user_id";
        List list2 = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray9 = new String[3];
        objectArray3 = stringArray9;
        stringArray9[0] = "anime_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "updated_at";
        object[6] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "UserFavorite", list2, (String[])objectArray3, null, null, 24);
        String[] stringArray10 = new String[2];
        objectArray3 = stringArray10;
        stringArray10[0] = "anime_id";
        objectArray3[1] = "user_id";
        List list3 = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray11 = new String[3];
        objectArray3 = stringArray11;
        stringArray11[0] = "anime_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "updated_at";
        object[7] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "UserView", list3, (String[])objectArray3, null, null, 24);
        String[] stringArray12 = new String[2];
        objectArray3 = stringArray12;
        stringArray12[0] = "anime_id";
        objectArray3[1] = "user_id";
        List list4 = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray13 = new String[3];
        objectArray3 = stringArray13;
        stringArray13[0] = "anime_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "updated_at";
        object[8] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "UserWatching", list4, (String[])objectArray3, null, null, 24);
        String[] stringArray14 = new String[2];
        objectArray3 = stringArray14;
        stringArray14[0] = "anime_id";
        objectArray3[1] = "user_id";
        List list5 = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray15 = new String[3];
        objectArray3 = stringArray15;
        stringArray15[0] = "anime_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "updated_at";
        object[9] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "UserWatchLater", list5, (String[])objectArray3, null, null, 24);
        String[] stringArray16 = new String[2];
        objectArray3 = stringArray16;
        stringArray16[0] = "episode_id";
        objectArray3[1] = "user_id";
        List list6 = CollectionsKt.listOf((Object[])objectArray3);
        String[] stringArray17 = new String[4];
        objectArray3 = stringArray17;
        stringArray17[0] = "episode_id";
        objectArray3[1] = "user_id";
        objectArray3[2] = "anime_id";
        objectArray3[3] = "viewed_at";
        object[10] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "ViewedEpisodeEntity", list6, (String[])objectArray3, null, null, 24);
        String[] stringArray18 = new String[2];
        objectArray3 = stringArray18;
        stringArray18[0] = "anime_id";
        objectArray3[1] = "visited_at";
        object[11] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "SearchedAnimeEntity", CollectionsKt.listOf((Object)"anime_id"), (String[])objectArray3, null, null, 24);
        String[] stringArray19 = new String[19];
        objectArray3 = stringArray19;
        stringArray19[0] = "id";
        objectArray3[1] = "owner_user_id";
        objectArray3[2] = "anime_id";
        objectArray3[3] = "anime_name";
        objectArray3[4] = "anime_poster";
        objectArray3[5] = "episode_number";
        objectArray3[6] = "episode_id";
        objectArray3[7] = "language";
        objectArray3[8] = "server_name";
        objectArray3[9] = "player_id";
        objectArray3[10] = "download_status";
        objectArray3[11] = "download_progress";
        objectArray3[12] = "total_bytes";
        objectArray3[13] = "downloaded_bytes";
        objectArray3[14] = "local_path";
        objectArray3[15] = "stream_url";
        objectArray3[16] = "created_at";
        objectArray3[17] = "completed_at";
        objectArray3[18] = "last_error";
        Object[] objectArray5 = objectArray3;
        String[] stringArray20 = new String[17];
        objectArray3 = stringArray20;
        stringArray20[0] = "id";
        objectArray3[1] = "anime_id";
        objectArray3[2] = "anime_name";
        objectArray3[3] = "anime_poster";
        objectArray3[4] = "episode_number";
        objectArray3[5] = "episode_id";
        objectArray3[6] = "language";
        objectArray3[7] = "server_name";
        objectArray3[8] = "player_id";
        objectArray3[9] = "download_status";
        objectArray3[10] = "download_progress";
        objectArray3[11] = "total_bytes";
        objectArray3[12] = "downloaded_bytes";
        objectArray3[13] = "local_path";
        objectArray3[14] = "stream_url";
        objectArray3[15] = "created_at";
        objectArray3[16] = "completed_at";
        object[12] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "DownloadedEpisodeEntity", CollectionsKt.listOf((Object)"id"), (String[])objectArray5, null, CollectionsKt.listOf((Object[])objectArray3), 8);
        String[] stringArray21 = new String[2];
        objectArray3 = stringArray21;
        stringArray21[0] = "episode_id";
        objectArray3[1] = "unlocked_at";
        object[13] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "PointUnlockedEpisodeEntity", CollectionsKt.listOf((Object)"episode_id"), (String[])objectArray3, MigrationCopyPolicy.IF_PRESENT, null, 16);
        String[] stringArray22 = new String[7];
        objectArray3 = stringArray22;
        stringArray22[0] = "id";
        objectArray3[1] = "owner_id";
        objectArray3[2] = "title";
        objectArray3[3] = "body";
        objectArray3[4] = "sent_at";
        objectArray3[5] = "received_at";
        objectArray3[6] = "is_read";
        object[14] = DatabaseMigrationManifest.user$default$fd652f0(INSTANCE, "NotificationEntry", CollectionsKt.listOf((Object)"id"), (String[])objectArray3, MigrationCopyPolicy.IF_PRESENT, null, 16);
        tables = CollectionsKt.listOf((Object[])object);
        object = tables;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            Object element$iv$iv = object.next();
            MigrationTableSpec migrationTableSpec = (MigrationTableSpec)element$iv$iv;
            if (!(migrationTableSpec.getCopyPolicy() != MigrationCopyPolicy.DO_NOT_COPY)) continue;
            destination$iv$iv.add(var2_2);
        }
        copiedUserTables = (List)objectArray3;
    }
}

