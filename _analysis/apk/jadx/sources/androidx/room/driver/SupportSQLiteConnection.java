package androidx.room.driver;

import defpackage.e29;
import defpackage.gd7;
import defpackage.w8a;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/room/driver/SupportSQLiteConnection;", "Le29;", "Lw8a;", "db", "<init>", "(Lw8a;)V", "", "sql", "Landroidx/room/driver/SupportSQLiteStatement;", "prepare", "(Ljava/lang/String;)Landroidx/room/driver/SupportSQLiteStatement;", "Loab;", "close", "()V", "Lw8a;", "getDb", "()Lw8a;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SupportSQLiteConnection implements e29 {
    private final w8a db;

    public SupportSQLiteConnection(w8a w8aVar) {
        w8aVar.getClass();
        this.db = w8aVar;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.db.close();
    }

    public final w8a getDb() {
        return this.db;
    }

    public boolean inTransaction() {
        throw new gd7(this + " does not implement inTransaction().");
    }

    @Override // defpackage.e29
    public SupportSQLiteStatement prepare(String sql) {
        sql.getClass();
        return SupportSQLiteStatement.INSTANCE.create(this.db, sql);
    }
}
