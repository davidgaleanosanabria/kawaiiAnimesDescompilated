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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ServerQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0091\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2y\u0010\f\u001au\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\n0\rJ\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00160\tJ\u0099\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2y\u0010\f\u001au\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\n0\rJ\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\u0006\u0010\u0011\u001a\u00020\u000eJ?\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;)V", "selectAll", "Lapp/cash/sqldelight/Query;", "T", "", "mapper", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", "name", "id", "", "position", "embed", "status", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "selectById", "upsert", "Lapp/cash/sqldelight/db/QueryResult;", "", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lapp/cash/sqldelight/db/QueryResult;", "SelectByIdQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nServerQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerQueries.kt\ncom/darkdeveloper/kawaiianimes/db/ServerQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class ServerQueries extends TransacterImpl {
    private final ServerEntity.Adapter ServerEntityAdapter;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerQueries(SqlDriver driver, ServerEntity.Adapter ServerEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(ServerEntityAdapter, "ServerEntityAdapter");
        this.ServerEntityAdapter = ServerEntityAdapter;
    }

    private <T> Query<T> selectAll(Function5<? super Integer, ? super String, ? super Integer, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(1748170272, new String[]{"ServerEntity"}, getDriver(), "Server.sq", "selectAll", "SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity ORDER BY position ASC, name ASC", (v2) -> {
            return selectAll$lambda$0(r6, r7, v2);
        });
    }

    private static final Object selectAll$lambda$0(Function5 $mapper, ServerQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function5 function5 = $mapper;
        ColumnAdapter<Integer, Long> idAdapter = this$0.ServerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> positionAdapter = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = positionAdapter.decode(l2);
        String string2 = cursor.getString(3);
        Long l3 = cursor.getLong(4);
        if (l3 != null) {
            long it = l3.longValue();
            function5 = function5;
            objDecode = objDecode;
            string = string;
            objDecode2 = objDecode2;
            string2 = string2;
            numValueOf = Integer.valueOf(((Number) this$0.ServerEntityAdapter.getStatusAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function5.invoke(objDecode, string, objDecode2, string2, numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.ServerQueries$selectAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: ServerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerQueries$selectAll$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function5<Integer, String, Integer, String, Integer, ServerEntity> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(5, ServerEntity.class, "<init>", "<init>(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", 0);
        }

        private static ServerEntity invoke(int p0, String p1, int p2, String p3, Integer p4) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new ServerEntity(p0, p1, p2, p3, p4);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5) {
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new ServerEntity(((Number) p1).intValue(), str, ((Number) p3).intValue(), (String) p4, (Integer) p5);
        }
    }

    private <T> Query<T> selectById(int id, Function5<? super Integer, ? super String, ? super Integer, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectById$lambda$0(Function5 $mapper, ServerQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function5 function5 = $mapper;
        ColumnAdapter<Integer, Long> idAdapter = this$0.ServerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> positionAdapter = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = positionAdapter.decode(l2);
        String string2 = cursor.getString(3);
        Long l3 = cursor.getLong(4);
        if (l3 != null) {
            long it = l3.longValue();
            function5 = function5;
            objDecode = objDecode;
            string = string;
            objDecode2 = objDecode2;
            string2 = string2;
            numValueOf = Integer.valueOf(((Number) this$0.ServerEntityAdapter.getStatusAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function5.invoke(objDecode, string, objDecode2, string2, numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.ServerQueries$selectById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ServerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerQueries$selectById$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03402 extends FunctionReferenceImpl implements Function5<Integer, String, Integer, String, Integer, ServerEntity> {
        public static final C03402 INSTANCE = new C03402();

        C03402() {
            super(5, ServerEntity.class, "<init>", "<init>(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", 0);
        }

        private static ServerEntity invoke(int p0, String p1, int p2, String p3, Integer p4) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new ServerEntity(p0, p1, p2, p3, p4);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5) {
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new ServerEntity(((Number) p1).intValue(), str, ((Number) p3).intValue(), (String) p4, (Integer) p5);
        }
    }

    public final QueryResult<Long> upsert(Integer id, String name, int position, String embed, Integer status) {
        Intrinsics.checkNotNullParameter(name, "name");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1476375564, "INSERT OR REPLACE INTO ServerEntity(id, name, position, embed, status) VALUES (?, ?, ?, ?, ?)", 5, (v6) -> {
            return upsert$lambda$0(r4, r5, r6, r7, r8, r9, v6);
        });
        notifyQueries(-1476375564, ServerQueries::upsert$lambda$1);
        return queryResultExecute;
    }

    private static final Unit upsert$lambda$0(Integer $id, String $name, ServerQueries this$0, int $position, String $embed, Integer $status, SqlPreparedStatement $this$execute) {
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        SqlPreparedStatement sqlPreparedStatement = $this$execute;
        int i = 0;
        if ($id != null) {
            int it = $id.intValue();
            sqlPreparedStatement = sqlPreparedStatement;
            i = 0;
            lValueOf = Long.valueOf(((Number) this$0.ServerEntityAdapter.getIdAdapter().encode(Integer.valueOf(it))).longValue());
        } else {
            lValueOf = null;
        }
        sqlPreparedStatement.bindLong(i, lValueOf);
        $this$execute.bindString(1, $name);
        $this$execute.bindLong(2, (Long) this$0.ServerEntityAdapter.getPositionAdapter().encode(Integer.valueOf($position)));
        $this$execute.bindString(3, $embed);
        SqlPreparedStatement sqlPreparedStatement2 = $this$execute;
        int i2 = 4;
        if ($status != null) {
            int it2 = $status.intValue();
            sqlPreparedStatement2 = sqlPreparedStatement2;
            i2 = 4;
            lValueOf2 = Long.valueOf(((Number) this$0.ServerEntityAdapter.getStatusAdapter().encode(Integer.valueOf(it2))).longValue());
        } else {
            lValueOf2 = null;
        }
        sqlPreparedStatement2.bindLong(i2, lValueOf2);
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("ServerEntity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ServerQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerQueries$SelectByIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/ServerQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T> extends Query<T> {
        private final int id;
        private /* synthetic */ ServerQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByIdQuery(ServerQueries this$0, int id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.id = id;
        }

        private int getId() {
            return this.id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"ServerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"ServerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            ServerQueries serverQueries = this.this$0;
            return driver.executeQuery(-1641255117, "SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity WHERE id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(ServerQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.ServerEntityAdapter.getIdAdapter().encode(Integer.valueOf(this$1.id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Server.sq:selectById";
        }
    }

    public final Query<ServerEntity> selectAll() {
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return QueryKt.Query(1748170272, new String[]{"ServerEntity"}, getDriver(), "Server.sq", "selectAll", "SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity ORDER BY position ASC, name ASC", (v2) -> {
            return selectAll$lambda$0(r6, r7, v2);
        });
    }

    private Query<ServerEntity> selectById(int id) {
        C03402 c03402 = C03402.INSTANCE;
        Intrinsics.checkNotNullParameter(c03402, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }
}
