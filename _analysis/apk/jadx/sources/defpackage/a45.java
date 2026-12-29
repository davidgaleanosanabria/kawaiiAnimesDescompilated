package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a45 extends ecb implements ListIterator {
    public final int E;
    public int F;
    public final g45 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a45(g45 g45Var, int i) {
        super((byte) 0);
        int size = g45Var.size();
        i6c.w(i, size);
        this.E = size;
        this.F = i;
        this.G = g45Var;
    }

    public final Object a(int i) {
        return this.G.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.F < this.E;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.F > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            l24.f();
            return null;
        }
        int i = this.F;
        this.F = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.F;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            l24.f();
            return null;
        }
        int i = this.F - 1;
        this.F = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.F - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
