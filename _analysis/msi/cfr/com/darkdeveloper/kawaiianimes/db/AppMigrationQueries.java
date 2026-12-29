/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Query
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
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\b\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "getMigrationSource", "Lapp/cash/sqldelight/Query;", "", "setMigrationSource", "Lapp/cash/sqldelight/db/QueryResult;", "", "source", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AppMigrationQueries
extends TransacterImpl {
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AppMigrationQueries(SqlDriver driver) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        super((SqlDriver)var1_1);
    }

    public final Query<String> getMigrationSource() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "AppMigrationState";
        return QueryKt.Query((int)-1481470078, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"AppMigration.sq", (String)"getMigrationSource", (String)"SELECT source FROM AppMigrationState WHERE id = 1", AppMigrationQueries::getMigrationSource$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> setMigrationSource(String source) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-561436426), "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, arg_0 -> AppMigrationQueries.setMigrationSource$lambda$0(source, arg_0));
        this.notifyQueries(-561436426, AppMigrationQueries::setMigrationSource$lambda$1);
        return var1_1;
    }

    private static final String getMigrationSource$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = sqlCursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit setMigrationSource$lambda$0(String $source, SqlPreparedStatement $this$execute) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var1_1.bindString(0, string2);
        return Unit.INSTANCE;
    }

    private static final Unit setMigrationSource$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"AppMigrationState");
        return Unit.INSTANCE;
    }
}

