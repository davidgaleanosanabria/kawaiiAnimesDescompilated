package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class cd4 implements c9a {
    public final SQLiteProgram D;

    public cd4(SQLiteProgram sQLiteProgram) {
        this.D = sQLiteProgram;
    }

    @Override // defpackage.c9a
    public final void bindBlob(int i, byte[] bArr) {
        bArr.getClass();
        this.D.bindBlob(i, bArr);
    }

    @Override // defpackage.c9a
    public final void bindDouble(int i, double d) {
        this.D.bindDouble(i, d);
    }

    @Override // defpackage.c9a
    public final void bindLong(int i, long j) {
        this.D.bindLong(i, j);
    }

    @Override // defpackage.c9a
    public final void bindNull(int i) {
        this.D.bindNull(i);
    }

    @Override // defpackage.c9a
    public final void bindString(int i, String str) {
        str.getClass();
        this.D.bindString(i, str);
    }

    @Override // defpackage.c9a
    public final void clearBindings() {
        this.D.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.D.close();
    }
}
