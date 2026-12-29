package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 extends InputStream {
    public final InputStream D;
    public int E = 1073741824;

    public fu3(InputStream inputStream) {
        this.D = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.E;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.D.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.D.read();
        if (i == -1) {
            this.E = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.D.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.D.read(bArr);
        if (i == -1) {
            this.E = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.D.read(bArr, i, i2);
        if (i3 == -1) {
            this.E = 0;
        }
        return i3;
    }
}
