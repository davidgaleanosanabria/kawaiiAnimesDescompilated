package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kcb implements ListIterator, mm5 {
    public final /* synthetic */ ListIterator D;

    public kcb(ListIterator listIterator) {
        listIterator.getClass();
        this.D = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.D.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.D.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.D.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.D.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.D.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.D.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
