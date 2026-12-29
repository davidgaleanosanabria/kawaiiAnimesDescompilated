package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/NotificationQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JÁ\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\b\b\u0000\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2 \u0001\u0010\f\u001a\u009b\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u0002H\b0\rJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\n\u001a\u00020\u000bJ<\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\n\u001a\u00020\u000bÊ\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0000¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "selectVisible", "Lapp/cash/sqldelight/Query;", "T", "", "ownerId", "", "mapper", "Lkotlin/Function7;", "", "Lkotlin/ParameterName;", "name", "id", "owner_id", "title", "body", "sent_at", "received_at", "", "is_read", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "countUnread", "insertMessage", "Lapp/cash/sqldelight/db/QueryResult;", "markRead", "deleteMessage", "deleteVisible", "SelectVisibleQuery", "CountUnreadQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class NotificationQueries extends TransacterImpl {

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    private <T> Query<T> selectVisible(long ownerId, Function7<? super String, ? super Long, ? super String, ? super String, ? super Long, ? super Long, ? super Boolean, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectVisibleQuery(this, ownerId, (v1) -> {
            return selectVisible$lambda$0(r4, v1);
        });
    }

    private static final Object selectVisible$lambda$0(Function7 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        Intrinsics.checkNotNull(string3);
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Boolean bool = cursor.getBoolean(6);
        Intrinsics.checkNotNull(bool);
        return $mapper.invoke(string, l, string2, string3, l2, l3, bool);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.NotificationQueries$selectVisible$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/NotificationQueries$selectVisible$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function7<String, Long, String, String, Long, Long, Boolean, NotificationEntry> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(7, NotificationEntry.class, "<init>", "<init>(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJZ)V", 0);
        }

        private static NotificationEntry invoke(String p0, long p1, String p2, String p3, long p4, long p5, boolean p6) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p3, "p3");
            return new NotificationEntry(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            String str = (String) p1;
            long jLongValue = ((Number) p2).longValue();
            String str2 = (String) p3;
            String str3 = (String) p4;
            long jLongValue2 = ((Number) p5).longValue();
            long jLongValue3 = ((Number) p6).longValue();
            boolean zBooleanValue = ((Boolean) p7).booleanValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p3");
            return new NotificationEntry(str, jLongValue, str2, str3, jLongValue2, jLongValue3, zBooleanValue);
        }
    }

    public final Query<Long> countUnread(long ownerId) {
        return new CountUnreadQuery(this, ownerId, NotificationQueries::countUnread$lambda$0);
    }

    private static final long countUnread$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final QueryResult<Long> insertMessage(String id, long owner_id, String title, String body, long sent_at, long received_at) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1702051071, "INSERT OR IGNORE INTO NotificationEntry(id, owner_id, title, body, sent_at, received_at)\nVALUES (?, ?, ?, ?, ?, ?)", 6, (v6) -> {
            return insertMessage$lambda$0(r4, r5, r6, r7, r8, r9, v6);
        });
        notifyQueries(-1702051071, NotificationQueries::insertMessage$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertMessage$lambda$0(String $id, long $owner_id, String $title, String $body, long $sent_at, long $received_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        $this$execute.bindLong(1, Long.valueOf($owner_id));
        $this$execute.bindString(2, $title);
        $this$execute.bindString(3, $body);
        $this$execute.bindLong(4, Long.valueOf($sent_at));
        $this$execute.bindLong(5, Long.valueOf($received_at));
        return Unit.INSTANCE;
    }

    private static final Unit insertMessage$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("NotificationEntry");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markRead(String id, long ownerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1407223248, "UPDATE NotificationEntry SET is_read = 1\nWHERE id = ? AND owner_id IN (0, ?)", 2, (v2) -> {
            return markRead$lambda$0(r4, r5, v2);
        });
        notifyQueries(-1407223248, NotificationQueries::markRead$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markRead$lambda$0(String $id, long $ownerId, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        $this$execute.bindLong(1, Long.valueOf($ownerId));
        return Unit.INSTANCE;
    }

    private static final Unit markRead$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("NotificationEntry");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteMessage(String id, long ownerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1395315761, "DELETE FROM NotificationEntry WHERE id = ? AND owner_id IN (0, ?)", 2, (v2) -> {
            return deleteMessage$lambda$0(r4, r5, v2);
        });
        notifyQueries(-1395315761, NotificationQueries::deleteMessage$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteMessage$lambda$0(String $id, long $ownerId, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        $this$execute.bindLong(1, Long.valueOf($ownerId));
        return Unit.INSTANCE;
    }

    private static final Unit deleteMessage$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("NotificationEntry");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteVisible(long ownerId) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-1883497414, "DELETE FROM NotificationEntry WHERE owner_id IN (0, ?)", 1, (v1) -> {
            return deleteVisible$lambda$0(r4, v1);
        });
        notifyQueries(-1883497414, NotificationQueries::deleteVisible$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteVisible$lambda$0(long $ownerId, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, Long.valueOf($ownerId));
        return Unit.INSTANCE;
    }

    private static final Unit deleteVisible$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("NotificationEntry");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: NotificationQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/NotificationQueries$SelectVisibleQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries$SelectVisibleQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;JLkotlin/jvm/functions/Function1;)V", "getOwnerId", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectVisibleQuery<T> extends Query<T> {
        private final long ownerId;
        private /* synthetic */ NotificationQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectVisibleQuery(NotificationQueries this$0, long ownerId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerId = ownerId;
        }

        private long getOwnerId() {
            return this.ownerId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"NotificationEntry"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"NotificationEntry"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(-955269175, "SELECT NotificationEntry.id, NotificationEntry.owner_id, NotificationEntry.title, NotificationEntry.body, NotificationEntry.sent_at, NotificationEntry.received_at, NotificationEntry.is_read FROM NotificationEntry\nWHERE owner_id IN (0, ?)\nORDER BY received_at DESC, id DESC", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(SelectVisibleQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, Long.valueOf(this$0.ownerId));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Notification.sq:selectVisible";
        }
    }

    /* JADX INFO: compiled from: NotificationQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/NotificationQueries$CountUnreadQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries$CountUnreadQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;JLkotlin/jvm/functions/Function1;)V", "getOwnerId", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountUnreadQuery<T> extends Query<T> {
        private final long ownerId;
        private /* synthetic */ NotificationQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountUnreadQuery(NotificationQueries this$0, long ownerId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerId = ownerId;
        }

        private long getOwnerId() {
            return this.ownerId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"NotificationEntry"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"NotificationEntry"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(-1902671279, "SELECT count(*) FROM NotificationEntry\nWHERE owner_id IN (0, ?) AND is_read = 0", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(CountUnreadQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, Long.valueOf(this$0.ownerId));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Notification.sq:countUnread";
        }
    }

    public final Query<NotificationEntry> selectVisible(long ownerId) {
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return new SelectVisibleQuery(this, ownerId, (v1) -> {
            return selectVisible$lambda$0(r4, v1);
        });
    }
}
