package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rq2 extends InputStream {
    public final pq2 D;
    public final tq2 E;
    public boolean G = false;
    public boolean H = false;
    public final byte[] F = new byte[1];

    public rq2(pq2 pq2Var, tq2 tq2Var) {
        this.D = pq2Var;
        this.E = tq2Var;
    }

    public final void b() {
        if (this.G) {
            return;
        }
        this.D.h(this.E);
        this.G = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.H) {
            return;
        }
        this.D.close();
        this.H = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        i6c.z(!this.H);
        b();
        int i3 = this.D.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.F;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
