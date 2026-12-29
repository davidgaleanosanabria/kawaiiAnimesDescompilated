package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef9 implements Iterator, mm5 {
    public final /* synthetic */ byte D;
    public final Object E;
    public boolean F = true;

    public /* synthetic */ ef9(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.F;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                if (this.F) {
                    this.F = false;
                    return obj;
                }
                l24.f();
                return null;
            case 1:
                if (this.F) {
                    this.F = false;
                    return obj;
                }
                l24.f();
                return null;
            default:
                if (this.F) {
                    this.F = false;
                    return ((dj7) obj).D;
                }
                l24.f();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
