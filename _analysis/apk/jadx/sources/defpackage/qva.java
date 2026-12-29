package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qva implements ye9 {
    public final ye9 a;
    public final vd4 b;

    public qva(ye9 ye9Var, vd4 vd4Var) {
        vd4Var.getClass();
        this.a = ye9Var;
        this.b = vd4Var;
    }

    @Override // defpackage.ye9
    public final Iterator iterator() {
        return new tc7(this);
    }
}
