package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh6 implements Iterator, mm5 {
    public final long D;
    public final long E;
    public boolean F;
    public long G;

    public zh6(long j, long j2, long j3) {
        this.D = j3;
        this.E = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.F = z;
        this.G = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.F;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.G;
        if (j != this.E) {
            this.G = this.D + j;
        } else {
            if (!this.F) {
                l24.f();
                return null;
            }
            this.F = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
