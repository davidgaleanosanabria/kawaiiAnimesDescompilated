package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga5 implements Iterator, mm5 {
    public final int D;
    public final int E;
    public boolean F;
    public int G;

    public ga5(int i, int i2, int i3) {
        this.D = i3;
        this.E = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.F = z;
        this.G = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.F;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.G;
        if (i != this.E) {
            this.G = this.D + i;
            return i;
        }
        if (this.F) {
            this.F = false;
            return i;
        }
        l24.f();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
