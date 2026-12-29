package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zt9 implements Iterator {
    public static final zt9 E = new zt9(0);
    public final /* synthetic */ byte D;

    public /* synthetic */ zt9(byte b) {
        this.D = b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.D;
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.D) {
            case 0:
                throw new NoSuchElementException();
            case 1:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                throw new IllegalStateException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
