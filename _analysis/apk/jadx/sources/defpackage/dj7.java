package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dj7 extends hj0 {
    public final la0 D;
    public final int E;

    public dj7(int i, la0 la0Var) {
        this.D = la0Var;
        this.E = i;
    }

    @Override // defpackage.hj0
    public final int e() {
        return 1;
    }

    @Override // defpackage.hj0
    public final void f(int i, la0 la0Var) {
        throw new IllegalStateException();
    }

    @Override // defpackage.hj0
    public final Object get(int i) {
        if (i == this.E) {
            return this.D;
        }
        return null;
    }

    @Override // defpackage.hj0, java.lang.Iterable
    public final Iterator iterator() {
        return new ef9(this, (byte) 2);
    }
}
