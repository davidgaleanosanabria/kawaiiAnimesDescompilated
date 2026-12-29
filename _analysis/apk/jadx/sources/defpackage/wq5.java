package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wq5 {
    public static final wq5 d = new wq5(null, null, null, 63);
    public final vd4 a;
    public final vd4 b;
    public final vd4 c;

    public wq5(vd4 vd4Var, vd4 vd4Var2, vd4 vd4Var3, int i) {
        vd4Var = (i & 1) != 0 ? null : vd4Var;
        vd4Var2 = (i & 4) != 0 ? null : vd4Var2;
        vd4Var3 = (i & 16) != 0 ? null : vd4Var3;
        this.a = vd4Var;
        this.b = vd4Var2;
        this.c = vd4Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq5)) {
            return false;
        }
        wq5 wq5Var = (wq5) obj;
        return this.a == wq5Var.a && this.b == wq5Var.b && this.c == wq5Var.c;
    }

    public final int hashCode() {
        vd4 vd4Var = this.a;
        int iHashCode = (vd4Var != null ? vd4Var.hashCode() : 0) * 961;
        vd4 vd4Var2 = this.b;
        int iHashCode2 = (iHashCode + (vd4Var2 != null ? vd4Var2.hashCode() : 0)) * 961;
        vd4 vd4Var3 = this.c;
        return (iHashCode2 + (vd4Var3 != null ? vd4Var3.hashCode() : 0)) * 31;
    }
}
