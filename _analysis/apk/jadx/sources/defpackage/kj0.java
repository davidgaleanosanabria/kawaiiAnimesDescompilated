package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kj0 extends hj0 {
    public Object[] D;
    public int E;

    @Override // defpackage.hj0
    public final int e() {
        return this.E;
    }

    @Override // defpackage.hj0
    public final void f(int i, la0 la0Var) {
        Object[] objArrCopyOf = this.D;
        if (objArrCopyOf.length <= i) {
            int length = objArrCopyOf.length;
            do {
                length <<= 1;
            } while (length <= i);
            objArrCopyOf = Arrays.copyOf(this.D, length);
            this.D = objArrCopyOf;
        }
        if (objArrCopyOf[i] == null) {
            this.E++;
        }
        objArrCopyOf[i] = la0Var;
    }

    @Override // defpackage.hj0
    public final Object get(int i) {
        return oj0.n0(i, this.D);
    }

    @Override // defpackage.hj0, java.lang.Iterable
    public final Iterator iterator() {
        return new jj0(this);
    }
}
