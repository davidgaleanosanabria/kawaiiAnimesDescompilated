package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u29 extends v29 implements Iterator {
    public t29 D;
    public boolean E = true;
    public final /* synthetic */ w29 F;

    public u29(w29 w29Var) {
        this.F = w29Var;
    }

    @Override // defpackage.v29
    public final void a(t29 t29Var) {
        t29 t29Var2 = this.D;
        if (t29Var == t29Var2) {
            t29 t29Var3 = t29Var2.G;
            this.D = t29Var3;
            this.E = t29Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.E) {
            return this.F.D != null;
        }
        t29 t29Var = this.D;
        return (t29Var == null || t29Var.F == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.E) {
            this.E = false;
            t29 t29Var = this.F.D;
            this.D = t29Var;
            return t29Var;
        }
        t29 t29Var2 = this.D;
        t29 t29Var3 = t29Var2 != null ? t29Var2.F : null;
        this.D = t29Var3;
        return t29Var3;
    }
}
