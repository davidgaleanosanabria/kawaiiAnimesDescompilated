package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class j4a implements xr2 {
    public final byte[] D;
    public int E;

    public j4a(String str) {
        this.D = str.getBytes(StandardCharsets.UTF_8);
    }

    @Override // defpackage.xr2
    public final synchronized boolean L() {
        return this.E < this.D.length;
    }

    @Override // defpackage.xr2
    public final synchronized long U() {
        return this.E;
    }

    @Override // defpackage.xr2
    public final synchronized void V() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }

    @Override // defpackage.xr2
    public final synchronized long getSize() {
        return this.D.length;
    }

    @Override // defpackage.xr2
    public final synchronized int read(byte[] bArr, int i, int i2) {
        if (!(bArr.length - i >= i2)) {
            throw new IllegalArgumentException("Buffer length too small.");
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.E;
        byte[] bArr2 = this.D;
        if (i3 == bArr2.length) {
            return 0;
        }
        int iMin = Math.min(i2, bArr2.length - i3);
        for (int i4 = 0; i4 < iMin; i4++) {
            byte[] bArr3 = this.D;
            int i5 = this.E;
            bArr[i + i4] = bArr3[i5];
            this.E = i5 + 1;
        }
        return iMin;
    }
}
