/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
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
 *  kotlin.jvm.functions.Function5
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
import com.darkdeveloper.kawaiianimes.db.ServerQueries;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0091\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2y\u0010\f\u001au\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0012\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\n0\rJ\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00160\tJ\u0099\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2y\u0010\f\u001au\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0012\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\n0\rJ\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\u0006\u0010\u0011\u001a\u00020\u000eJ?\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "ServerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;)V", "selectAll", "Lapp/cash/sqldelight/Query;", "T", "", "mapper", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", "name", "id", "", "position", "embed", "status", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "selectById", "upsert", "Lapp/cash/sqldelight/db/QueryResult;", "", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lapp/cash/sqldelight/db/QueryResult;", "SelectByIdQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nServerQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerQueries.kt\ncom/darkdeveloper/kawaiianimes/db/ServerQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class ServerQueries
extends TransacterImpl {
    private final ServerEntity.Adapter ServerEntityAdapter;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ServerQueries(SqlDriver driver, ServerEntity.Adapter ServerEntityAdapter) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)ServerEntityAdapter, (String)"ServerEntityAdapter");
        super((SqlDriver)var1_1);
        this.ServerEntityAdapter = var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectAll(Function5<? super Integer, ? super String, ? super Integer, ? super String, ? super Integer, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "ServerEntity";
        return QueryKt.Query((int)1748170272, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"Server.sq", (String)"selectAll", (String)"SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity ORDER BY position ASC, name ASC", arg_0 -> ServerQueries.selectAll$lambda$0((Function5)var1_1, this, arg_0));
    }

    public final Query<ServerEntity> selectAll() {
        Function5 function5 = selectAll.2.INSTANCE;
        ServerQueries serverQueries = this;
        Intrinsics.checkNotNullParameter((Object)function5, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "ServerEntity";
        return QueryKt.Query((int)1748170272, (String[])stringArray2, (SqlDriver)serverQueries.getDriver(), (String)"Server.sq", (String)"selectAll", (String)"SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity ORDER BY position ASC, name ASC", arg_0 -> ServerQueries.selectAll$lambda$0(function5, serverQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectById(int id, Function5<? super Integer, ? super String, ? super Integer, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByIdQuery(this, (int)var1_1, arg_0 -> ServerQueries.selectById$lambda$0((Function5)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<ServerEntity> selectById(int id) {
        void var1_1;
        Function5 function5 = selectById.2.INSTANCE;
        void var2_4 = var1_1;
        ServerQueries serverQueries = this;
        Intrinsics.checkNotNullParameter((Object)function5, (String)"mapper");
        return new SelectByIdQuery(serverQueries, (int)var2_4, arg_0 -> ServerQueries.selectById$lambda$0(function5, serverQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> upsert(Integer id, String name, int position, String embed, Integer status) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1476375564), "INSERT OR REPLACE INTO ServerEntity(id, name, position, embed, status) VALUES (?, ?, ?, ?, ?)", 5, arg_0 -> ServerQueries.upsert$lambda$0(id, (String)var2_2, this, (int)var3_3, embed, status, arg_0));
        this.notifyQueries(-1476375564, ServerQueries::upsert$lambda$1);
        return var1_1;
    }

    private static final Object selectAll$lambda$0(Function5 $mapper, ServerQueries this$0, SqlCursor cursor) {
        Integer n;
        Object object;
        Function5 function5;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function5 function52 = function5;
        ColumnAdapter<Integer, Long> columnAdapter = this$0.ServerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object2 = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        String string3 = string2;
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l2);
        Object object3 = columnAdapter2.decode((Object)l2);
        String string4 = cursor.getString(3);
        Long l3 = object.getLong(4);
        if (l3 != null) {
            Integer n2;
            long l4 = ((Number)l3).longValue();
            String string5 = string4;
            Object object4 = object3;
            String string6 = string3;
            object = object2;
            function5 = function52;
            n2 = ((Number)((ServerQueries)((Object)n2)).ServerEntityAdapter.getStatusAdapter().decode((Object)l4)).intValue();
            function52 = function5;
            object2 = object;
            string3 = string6;
            object3 = object4;
            string4 = string5;
            n = n2;
        } else {
            n = null;
        }
        return function52.invoke(object2, (Object)string3, object3, (Object)string4, n);
    }

    private static final Object selectById$lambda$0(Function5 $mapper, ServerQueries this$0, SqlCursor cursor) {
        Integer n;
        Object object;
        Function5 function5;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function5 function52 = function5;
        ColumnAdapter<Integer, Long> columnAdapter = this$0.ServerEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object2 = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        String string3 = string2;
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.ServerEntityAdapter.getPositionAdapter();
        Long l2 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l2);
        Object object3 = columnAdapter2.decode((Object)l2);
        String string4 = cursor.getString(3);
        Long l3 = object.getLong(4);
        if (l3 != null) {
            Integer n2;
            long l4 = ((Number)l3).longValue();
            String string5 = string4;
            Object object4 = object3;
            String string6 = string3;
            object = object2;
            function5 = function52;
            n2 = ((Number)((ServerQueries)((Object)n2)).ServerEntityAdapter.getStatusAdapter().decode((Object)l4)).intValue();
            function52 = function5;
            object2 = object;
            string3 = string6;
            object3 = object4;
            string4 = string5;
            n = n2;
        } else {
            n = null;
        }
        return function52.invoke(object2, (Object)string3, object3, (Object)string4, n);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsert$lambda$0(Integer $id2, String $name, ServerQueries this$0, int $position, String $embed, Integer $status, SqlPreparedStatement $this$execute) {
        Long l;
        void var3_6;
        void var1_4;
        Number number;
        SqlPreparedStatement sqlPreparedStatement;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        SqlPreparedStatement sqlPreparedStatement2 = $this$execute;
        int n = 0;
        Integer n2 = $id2;
        if (n2 != null) {
            void it22;
            int $id2 = ((Number)n2).intValue();
            sqlPreparedStatement = sqlPreparedStatement2;
            Number it22 = ((Number)this$0.ServerEntityAdapter.getIdAdapter().encode((Object)((int)it22))).longValue();
            sqlPreparedStatement2 = sqlPreparedStatement;
            n = 0;
            number = it22;
        } else {
            number = null;
        }
        sqlPreparedStatement2.bindLong(n, number);
        $this$execute.bindString(1, (String)var1_4);
        $this$execute.bindLong(2, (Long)this$0.ServerEntityAdapter.getPositionAdapter().encode((Object)((int)var3_6)));
        $this$execute.bindString(3, $embed);
        SqlPreparedStatement sqlPreparedStatement3 = $this$execute;
        int n3 = 4;
        Integer n4 = $status;
        if (n4 != null) {
            void var0_2;
            void var2_5;
            int it22 = ((Number)n4).intValue();
            sqlPreparedStatement = sqlPreparedStatement3;
            Long l2 = ((Number)var2_5.ServerEntityAdapter.getStatusAdapter().encode((Object)((int)var0_2))).longValue();
            sqlPreparedStatement3 = sqlPreparedStatement;
            n3 = 4;
            l = l2;
        } else {
            l = null;
        }
        sqlPreparedStatement3.bindLong(n3, l);
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"ServerEntity");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ServerQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/ServerQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T>
    extends Query<T> {
        private final int id;
        private /* synthetic */ ServerQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByIdQuery(ServerQueries this$0, int id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.id = var2_2;
        }

        private int getId() {
            return this.id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "ServerEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "ServerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1641255117), "SELECT ServerEntity.id, ServerEntity.name, ServerEntity.position, ServerEntity.embed, ServerEntity.status FROM ServerEntity WHERE id = ?", (Function1)var1_1, 1, arg_0 -> SelectByIdQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Server.sq:selectById";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(ServerQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            ServerQueries serverQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)serverQueries.ServerEntityAdapter.getIdAdapter().encode((Object)var1_1.id));
            return Unit.INSTANCE;
        }
    }
}

