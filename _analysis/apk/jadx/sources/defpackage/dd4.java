package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dd4 extends cd4 implements e9a {
    public final SQLiteStatement E;

    public dd4(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.E = sQLiteStatement;
    }

    @Override // defpackage.e9a
    public final void execute() {
        this.E.execute();
    }

    @Override // defpackage.e9a
    public final long executeInsert() {
        return this.E.executeInsert();
    }

    @Override // defpackage.e9a
    public final int executeUpdateDelete() {
        return this.E.executeUpdateDelete();
    }

    @Override // defpackage.e9a
    public final long simpleQueryForLong() {
        return this.E.simpleQueryForLong();
    }

    @Override // defpackage.e9a
    public final String simpleQueryForString() {
        return this.E.simpleQueryForString();
    }
}
