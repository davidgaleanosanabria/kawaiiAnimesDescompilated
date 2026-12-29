package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wh1 {
    public final dc4 a;
    public final p47 b;

    static {
        p47 p47Var = ly9.f;
        dc4 dc4Var = dc4.c;
        t6b.O(p47Var);
    }

    public wh1(dc4 dc4Var, p47 p47Var) {
        dc4Var.getClass();
        this.a = dc4Var;
        this.b = p47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh1)) {
            return false;
        }
        wh1 wh1Var = (wh1) obj;
        return this.a.equals(wh1Var.a) && this.b.equals(wh1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return y5a.z0(this.a.a.a, '.', '/') + "/" + this.b;
    }
}
