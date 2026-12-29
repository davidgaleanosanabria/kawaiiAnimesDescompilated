package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class o03 implements ye9 {
    public final CharSequence a;
    public final int b;
    public final ge4 c;

    public o03(CharSequence charSequence, int i, ge4 ge4Var) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = ge4Var;
    }

    @Override // defpackage.ye9
    public final Iterator iterator() {
        return new n03(this);
    }
}
