package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class du3 extends zt3 {
    public du3(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.D.mark(Integer.MAX_VALUE);
        } else {
            fi3.j("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void d(long j) throws IOException {
        int i = this.E;
        if (i > j) {
            this.E = 0;
            this.D.reset();
        } else {
            j -= (long) i;
        }
        b((int) j);
    }

    public du3(byte[] bArr) {
        super(bArr);
        this.D.mark(Integer.MAX_VALUE);
    }
}
