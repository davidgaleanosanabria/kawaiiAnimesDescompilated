package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s29 extends v29 implements Iterator {
    public t29 D;
    public t29 E;

    @Override // defpackage.v29
    public final void a(t29 t29Var) {
        t29 t29Var2 = this.D;
        t29 t29Var3 = null;
        if (t29Var2 == t29Var && t29Var == this.E) {
            this.E = null;
            this.D = null;
            t29Var2 = null;
        }
        t29 t29Var4 = t29Var2;
        if (t29Var2 == t29Var) {
            t29Var4 = t29Var2.G;
            this.D = t29Var4;
        }
        t29 t29Var5 = this.E;
        if (t29Var5 == t29Var) {
            if (t29Var5 != t29Var4 && t29Var4 != null) {
                t29Var3 = t29Var5.F;
            }
            this.E = t29Var3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.E != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        t29 t29Var = this.E;
        t29 t29Var2 = this.D;
        this.E = (t29Var == t29Var2 || t29Var2 == null) ? null : t29Var.F;
        return t29Var;
    }
}
