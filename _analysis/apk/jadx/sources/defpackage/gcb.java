package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gcb implements Iterator {
    public final /* synthetic */ byte D;
    public Iterator E;

    public gcb(qbc qbcVar) {
        this.D = (byte) 3;
        this.E = qbcVar.D.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.E.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return (String) this.E.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Remove not supported");
        }
    }
}
