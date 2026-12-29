package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 extends FilterInputStream {
    public final /* synthetic */ byte D;
    public int E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p2(InputStream inputStream, int i, byte b) {
        super(inputStream);
        this.D = b;
        this.E = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.D) {
            case 0:
                break;
        }
        return Math.min(super.available(), this.E);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.D) {
            case 0:
                int i3 = this.E;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.E -= i4;
                }
                return i4;
            default:
                int i5 = this.E;
                if (i5 <= 0) {
                    return -1;
                }
                int i6 = super.read(bArr, i, Math.min(i2, i5));
                if (i6 >= 0) {
                    this.E -= i6;
                }
                return i6;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        switch (this.D) {
            case 0:
                long jSkip = super.skip(Math.min(j, this.E));
                if (jSkip >= 0) {
                    this.E = (int) (((long) this.E) - jSkip);
                }
                return jSkip;
            default:
                int iSkip = (int) super.skip(Math.min(j, this.E));
                if (iSkip >= 0) {
                    this.E -= iSkip;
                }
                return iSkip;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.D) {
            case 0:
                if (this.E <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.E--;
                }
                return i;
            default:
                if (this.E <= 0) {
                    return -1;
                }
                int i2 = super.read();
                if (i2 >= 0) {
                    this.E--;
                }
                return i2;
        }
    }
}
