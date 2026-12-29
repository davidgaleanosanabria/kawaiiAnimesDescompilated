package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fcb implements ListIterator {
    public final /* synthetic */ byte D;
    public ListIterator E;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return (String) this.E.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return (String) this.E.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
