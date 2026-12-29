package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y4c implements Closeable {
    public static final yc E = new yc(11);
    public int D;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.D;
        if (i <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.D = i - 1;
    }
}
