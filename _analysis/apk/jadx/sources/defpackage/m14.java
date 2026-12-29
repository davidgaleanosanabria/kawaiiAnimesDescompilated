package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class m14 implements Iterator, mm5 {
    public final Iterator D;
    public int E = -1;
    public Object F;
    public final /* synthetic */ n14 G;

    public m14(n14 n14Var) {
        this.G = n14Var;
        this.D = n14Var.a.iterator();
    }

    public final void a() {
        Object next;
        n14 n14Var;
        do {
            Iterator it = this.D;
            if (!it.hasNext()) {
                this.E = 0;
                return;
            } else {
                next = it.next();
                n14Var = this.G;
            }
        } while (((Boolean) n14Var.c.invoke(next)).booleanValue() != n14Var.b);
        this.F = next;
        this.E = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.E == -1) {
            a();
        }
        return this.E == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.E == -1) {
            a();
        }
        if (this.E == 0) {
            l24.f();
            return null;
        }
        Object obj = this.F;
        this.F = null;
        this.E = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
