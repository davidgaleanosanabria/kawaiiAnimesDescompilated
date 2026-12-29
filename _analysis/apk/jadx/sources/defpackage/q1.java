package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q1 implements Iterator, mm5 {
    public byte D;
    public Object E;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.D;
        if (b == 0) {
            this.D = (byte) 3;
            a();
            return this.D == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        fi3.j("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.D;
        if (b == 1) {
            this.D = (byte) 0;
            return this.E;
        }
        if (b != 2) {
            this.D = (byte) 3;
            a();
            if (this.D == 1) {
                this.D = (byte) 0;
                return this.E;
            }
        }
        l24.f();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
