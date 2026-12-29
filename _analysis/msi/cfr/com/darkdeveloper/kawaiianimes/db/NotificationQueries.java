/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
 *  app.cash.sqldelight.TransacterImpl
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function7
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import com.darkdeveloper.kawaiianimes.db.NotificationQueries;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u00c1\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\b\b\u0000\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u00a0\u0001\u0010\f\u001a\u009b\u0001\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u0002H\b0\rJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\n\u001a\u00020\u000bJ<\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\n\u001a\u00020\u000b\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "selectVisible", "Lapp/cash/sqldelight/Query;", "T", "", "ownerId", "", "mapper", "Lkotlin/Function7;", "", "Lkotlin/ParameterName;", "name", "id", "owner_id", "title", "body", "sent_at", "received_at", "", "is_read", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "countUnread", "insertMessage", "Lapp/cash/sqldelight/db/QueryResult;", "markRead", "deleteMessage", "deleteVisible", "SelectVisibleQuery", "CountUnreadQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class NotificationQueries
extends TransacterImpl {
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public NotificationQueries(SqlDriver driver) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        super((SqlDriver)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectVisible(long ownerId, Function7<? super String, ? super Long, ? super String, ? super String, ? super Long, ? super Long, ? super Boolean, ? extends T> mapper) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectVisibleQuery(this, (long)var1_1, arg_0 -> NotificationQueries.selectVisible$lambda$0((Function7)var3_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<NotificationEntry> selectVisible(long ownerId) {
        void var1_1;
        Function7 function7 = selectVisible.2.INSTANCE;
        void var4_4 = var1_1;
        NotificationQueries notificationQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectVisibleQuery(notificationQueries, (long)var4_4, arg_0 -> NotificationQueries.selectVisible$lambda$0(function7, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> countUnread(long ownerId) {
        void var1_1;
        return new CountUnreadQuery(this, (long)var1_1, NotificationQueries::countUnread$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertMessage(String id, long owner_id, String title, String body, long sent_at, long received_at) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)body, (String)"body");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1702051071), "INSERT OR IGNORE INTO NotificationEntry(id, owner_id, title, body, sent_at, received_at)\nVALUES (?, ?, ?, ?, ?, ?)", 6, arg_0 -> NotificationQueries.insertMessage$lambda$0(id, (long)var2_2, title, body, sent_at, received_at, arg_0));
        this.notifyQueries(-1702051071, NotificationQueries::insertMessage$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markRead(String id, long ownerId) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1407223248), "UPDATE NotificationEntry SET is_read = 1\nWHERE id = ? AND owner_id IN (0, ?)", 2, arg_0 -> NotificationQueries.markRead$lambda$0(id, (long)var2_2, arg_0));
        this.notifyQueries(-1407223248, NotificationQueries::markRead$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteMessage(String id, long ownerId) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1395315761), "DELETE FROM NotificationEntry WHERE id = ? AND owner_id IN (0, ?)", 2, arg_0 -> NotificationQueries.deleteMessage$lambda$0(id, (long)var2_2, arg_0));
        this.notifyQueries(-1395315761, NotificationQueries::deleteMessage$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteVisible(long ownerId) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1883497414), "DELETE FROM NotificationEntry WHERE owner_id IN (0, ?)", 1, arg_0 -> NotificationQueries.deleteVisible$lambda$0(ownerId, arg_0));
        this.notifyQueries(-1883497414, NotificationQueries::deleteVisible$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectVisible$lambda$0(Function7 $mapper, SqlCursor cursor) {
        Function7 function7;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string4);
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Boolean bl = var1_1.getBoolean(6);
        Intrinsics.checkNotNull((Object)bl);
        return function7.invoke((Object)string2, (Object)l, (Object)string3, (Object)string4, (Object)l2, (Object)l3, (Object)bl);
    }

    private static final long countUnread$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertMessage$lambda$0(String $id, long $owner_id, String $title, String $body, long $sent_at, long $received_at, SqlPreparedStatement $this$execute) {
        void var3_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        $this$execute.bindLong(1, Long.valueOf((long)var1_1));
        $this$execute.bindString(2, (String)var3_2);
        $this$execute.bindString(3, $body);
        $this$execute.bindLong(4, Long.valueOf($sent_at));
        $this$execute.bindLong(5, Long.valueOf($received_at));
        return Unit.INSTANCE;
    }

    private static final Unit insertMessage$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"NotificationEntry");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markRead$lambda$0(String $id, long $ownerId, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var3_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var3_2.bindLong(1, Long.valueOf((long)var1_1));
        return Unit.INSTANCE;
    }

    private static final Unit markRead$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"NotificationEntry");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteMessage$lambda$0(String $id, long $ownerId, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var3_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var3_2.bindLong(1, Long.valueOf((long)var1_1));
        return Unit.INSTANCE;
    }

    private static final Unit deleteMessage$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"NotificationEntry");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteVisible$lambda$0(long $ownerId, SqlPreparedStatement $this$execute) {
        long l;
        void var2_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_1.bindLong(0, Long.valueOf(l));
        return Unit.INSTANCE;
    }

    private static final Unit deleteVisible$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"NotificationEntry");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries$CountUnreadQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;JLkotlin/jvm/functions/Function1;)V", "getOwnerId", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountUnreadQuery<T>
    extends Query<T> {
        private final long ownerId;
        private /* synthetic */ NotificationQueries this$0;

        /*
         * WARNING - void declaration
         */
        public CountUnreadQuery(NotificationQueries this$0, long ownerId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.ownerId = var2_2;
        }

        private long getOwnerId() {
            return this.ownerId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "NotificationEntry";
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
            stringArray[0] = "NotificationEntry";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1902671279), "SELECT count(*) FROM NotificationEntry\nWHERE owner_id IN (0, ?) AND is_read = 0", (Function1)var1_1, 1, arg_0 -> CountUnreadQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Notification.sq:countUnread";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(CountUnreadQuery this$0, SqlPreparedStatement $this$executeQuery) {
            CountUnreadQuery countUnreadQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(countUnreadQuery.ownerId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries$SelectVisibleQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;JLkotlin/jvm/functions/Function1;)V", "getOwnerId", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectVisibleQuery<T>
    extends Query<T> {
        private final long ownerId;
        private /* synthetic */ NotificationQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectVisibleQuery(NotificationQueries this$0, long ownerId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.ownerId = var2_2;
        }

        private long getOwnerId() {
            return this.ownerId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "NotificationEntry";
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
            stringArray[0] = "NotificationEntry";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-955269175), "SELECT NotificationEntry.id, NotificationEntry.owner_id, NotificationEntry.title, NotificationEntry.body, NotificationEntry.sent_at, NotificationEntry.received_at, NotificationEntry.is_read FROM NotificationEntry\nWHERE owner_id IN (0, ?)\nORDER BY received_at DESC, id DESC", (Function1)var1_1, 1, arg_0 -> SelectVisibleQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Notification.sq:selectVisible";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectVisibleQuery this$0, SqlPreparedStatement $this$executeQuery) {
            SelectVisibleQuery selectVisibleQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(selectVisibleQuery.ownerId));
            return Unit.INSTANCE;
        }
    }
}

