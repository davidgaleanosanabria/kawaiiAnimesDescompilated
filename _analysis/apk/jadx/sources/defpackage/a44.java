package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a44 implements ye9 {
    public final ye9 a;
    public final vd4 b;
    public final vd4 c;

    public a44(ye9 ye9Var, vd4 vd4Var, vd4 vd4Var2) {
        vd4Var.getClass();
        this.a = ye9Var;
        this.b = vd4Var;
        this.c = vd4Var2;
    }

    @Override // defpackage.ye9
    public final Iterator iterator() {
        return new z34(this);
    }
}
