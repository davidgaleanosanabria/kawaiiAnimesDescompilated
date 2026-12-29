package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n14 implements ye9 {
    public final ye9 a;
    public final boolean b;
    public final vd4 c;

    public n14(ye9 ye9Var, boolean z, vd4 vd4Var) {
        ye9Var.getClass();
        vd4Var.getClass();
        this.a = ye9Var;
        this.b = z;
        this.c = vd4Var;
    }

    @Override // defpackage.ye9
    public final Iterator iterator() {
        return new m14(this);
    }
}
