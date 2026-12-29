package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iz3 implements xr2 {
    public final RandomAccessFile D;
    public long E = 0;
    public long F = 0;

    public iz3(File file) {
        this.D = new RandomAccessFile(file, "r");
    }

    @Override // defpackage.xr2
    public final synchronized boolean L() {
        return this.F < this.D.length();
    }

    @Override // defpackage.xr2
    public final synchronized long U() {
        return this.F;
    }

    @Override // defpackage.xr2
    public final synchronized void V() {
    }

    public final synchronized long b() {
        return this.E;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.D.close();
    }

    public final synchronized void d() {
        this.E = this.F;
    }

    @Override // defpackage.xr2
    public final synchronized long getSize() {
        try {
        } catch (IOException unused) {
            return -1L;
        }
        return this.D.length();
    }

    @Override // defpackage.xr2
    public final synchronized int read(byte[] bArr, int i, int i2) {
        if (!(bArr.length - i >= i2)) {
            throw new IllegalArgumentException("Buffer length must be greater than desired number of bytes.");
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.F != this.D.getFilePointer()) {
            this.D.seek(this.F);
        }
        int i3 = this.D.read(bArr, i, i2);
        if (i3 == -1) {
            return 0;
        }
        this.F += (long) i3;
        return i3;
    }

    public final synchronized long skip(long j) {
        try {
            if (!(j >= 0)) {
                throw new IllegalArgumentException("Can't skip negative bytes.");
            }
            if (j == 0) {
                return j;
            }
            long jMin = Math.min(this.F + j, this.D.length());
            this.D.seek(jMin);
            long j2 = jMin - this.F;
            this.F = jMin;
            return j2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
