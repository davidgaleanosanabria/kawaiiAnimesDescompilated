package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dcb implements Iterator, mm5 {
    public final /* synthetic */ byte D = 1;
    public final Iterator E;

    public dcb(ikb ikbVar) {
        this.E = ikbVar.M.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
        }
        return this.E.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.D) {
            case 0:
                return this.E.next();
            default:
                return (jkb) this.E.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public dcb(Iterator it) {
        it.getClass();
        this.E = it;
    }
}
