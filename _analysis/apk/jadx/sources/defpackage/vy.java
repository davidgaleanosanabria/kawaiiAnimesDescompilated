package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vy implements g10 {
    public final e9a D;

    public vy(e9a e9aVar) {
        e9aVar.getClass();
        this.D = e9aVar;
    }

    @Override // defpackage.nz9
    public final void a(int i, Long l) {
        e9a e9aVar = this.D;
        int i2 = i + 1;
        if (l == null) {
            e9aVar.bindNull(i2);
        } else {
            e9aVar.bindLong(i2, l.longValue());
        }
    }

    @Override // defpackage.nz9
    public final void b(Boolean bool) {
        this.D.bindLong(7, bool.booleanValue() ? 1L : 0L);
    }

    @Override // defpackage.nz9
    public final void bindString(int i, String str) {
        e9a e9aVar = this.D;
        int i2 = i + 1;
        if (str == null) {
            e9aVar.bindNull(i2);
        } else {
            e9aVar.bindString(i2, str);
        }
    }

    @Override // defpackage.g10
    public final Object c(vd4 vd4Var) {
        vd4Var.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.g10
    public final void close() throws IOException {
        this.D.close();
    }

    @Override // defpackage.nz9
    public final void d(int i, Double d) {
        double dDoubleValue = d.doubleValue();
        this.D.bindDouble(i + 1, dDoubleValue);
    }

    @Override // defpackage.g10
    public final long execute() {
        return this.D.executeUpdateDelete();
    }
}
