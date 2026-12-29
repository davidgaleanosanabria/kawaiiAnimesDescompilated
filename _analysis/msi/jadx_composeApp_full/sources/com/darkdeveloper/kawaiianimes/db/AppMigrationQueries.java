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

/* JADX INFO: compiled from: AppMigrationQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/AppMigrationQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\bÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/AppMigrationQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "getMigrationSource", "Lapp/cash/sqldelight/Query;", "", "setMigrationSource", "Lapp/cash/sqldelight/db/QueryResult;", "", "source", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class AppMigrationQueries extends TransacterImpl {

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMigrationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    public final Query<String> getMigrationSource() {
        return QueryKt.Query(-1481470078, new String[]{"AppMigrationState"}, getDriver(), "AppMigration.sq", "getMigrationSource", "SELECT source FROM AppMigrationState WHERE id = 1", AppMigrationQueries::getMigrationSource$lambda$0);
    }

    private static final String getMigrationSource$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final QueryResult<Long> setMigrationSource(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        QueryResult<Long> queryResultExecute = getDriver().execute(-561436426, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, (v1) -> {
            return setMigrationSource$lambda$0(r4, v1);
        });
        notifyQueries(-561436426, AppMigrationQueries::setMigrationSource$lambda$1);
        return queryResultExecute;
    }

    private static final Unit setMigrationSource$lambda$0(String $source, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $source);
        return Unit.INSTANCE;
    }

    private static final Unit setMigrationSource$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("AppMigrationState");
        return Unit.INSTANCE;
    }
}
