package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ac4 implements jx9 {
    public final jx9 D;

    public ac4(jx9 jx9Var) {
        jx9Var.getClass();
        this.D = jx9Var;
    }

    @Override // defpackage.jx9
    public long P(long j, o81 o81Var) {
        o81Var.getClass();
        return this.D.P(j, o81Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.D.close();
    }

    @Override // defpackage.jx9
    public final tna h() {
        return this.D.h();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.D + ')';
    }
}
