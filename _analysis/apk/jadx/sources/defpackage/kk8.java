package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kk8 extends InputStream {
    public int D;
    public int E;
    public final /* synthetic */ mk8 F;

    public kk8(mk8 mk8Var, jk8 jk8Var) {
        this.F = mk8Var;
        this.D = mk8Var.t(jk8Var.b + 4);
        this.E = jk8Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            l24.r("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.E;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.D;
        mk8 mk8Var = this.F;
        mk8Var.n(i4, i, i2, bArr);
        this.D = mk8Var.t(this.D + i2);
        this.E -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        mk8 mk8Var = this.F;
        RandomAccessFile randomAccessFile = mk8Var.D;
        if (this.E == 0) {
            return -1;
        }
        randomAccessFile.seek(this.D);
        int i = randomAccessFile.read();
        this.D = mk8Var.t(this.D + 1);
        this.E--;
        return i;
    }
}
