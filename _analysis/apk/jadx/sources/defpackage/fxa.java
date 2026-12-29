package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fxa implements Iterator, mm5 {
    public Object[] D = exa.e.d;
    public int E;
    public int F;

    public final void a(Object[] objArr, int i, int i2) {
        this.D = objArr;
        this.E = i;
        this.F = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.F < this.E;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
