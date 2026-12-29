package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z34 implements Iterator, mm5 {
    public final Iterator D;
    public Iterator E;
    public byte F;
    public final /* synthetic */ a44 G;

    public z34(a44 a44Var) {
        this.G = a44Var;
        this.D = a44Var.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.E;
        if (it2 != null && it2.hasNext()) {
            this.F = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.D;
            if (!it3.hasNext()) {
                this.F = (byte) 2;
                this.E = null;
                return false;
            }
            Object next = it3.next();
            a44 a44Var = this.G;
            it = (Iterator) a44Var.c.invoke(a44Var.b.invoke(next));
        } while (!it.hasNext());
        this.E = it;
        this.F = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.F;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.F;
        if (b == 2) {
            l24.f();
            return null;
        }
        if (b == 0 && !a()) {
            l24.f();
            return null;
        }
        this.F = (byte) 0;
        Iterator it = this.E;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
