package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vg2 {
    public final Object a;

    public vg2(Object obj) {
        this.a = obj;
    }

    public bw5 a(ix6 ix6Var) {
        ix6Var.getClass();
        return ((w90) this.a).getType();
    }

    public Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object objB = b();
        vg2 vg2Var = obj instanceof vg2 ? (vg2) obj : null;
        return vc5.c(objB, vg2Var != null ? vg2Var.b() : null);
    }

    public final int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
