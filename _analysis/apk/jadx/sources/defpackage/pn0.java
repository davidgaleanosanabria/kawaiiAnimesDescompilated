package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pn0 {
    public static final pn0 d = new on0().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public pn0(on0 on0Var) {
        this.a = on0Var.a;
        this.b = on0Var.b;
        this.c = on0Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pn0.class != obj.getClass()) {
            return false;
        }
        pn0 pn0Var = (pn0) obj;
        return this.a == pn0Var.a && this.b == pn0Var.b && this.c == pn0Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
