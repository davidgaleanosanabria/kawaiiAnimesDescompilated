package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv8 {
    public final kx5 a;
    public final c79 b;
    public final br8 c;
    public final hma d;
    public final u03 e;

    public kv8(kx5 kx5Var, c79 c79Var, br8 br8Var, hma hmaVar, u03 u03Var) {
        this.a = kx5Var;
        this.b = c79Var;
        this.c = br8Var;
        this.d = hmaVar;
        this.e = u03Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kv8.class != obj.getClass()) {
            return false;
        }
        kv8 kv8Var = (kv8) obj;
        return this.a.equals(kv8Var.a) && this.b.equals(kv8Var.b) && this.c.equals(kv8Var.c) && this.d == kv8Var.d && this.e == kv8Var.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ll7.e(ll7.e(this.a.D.hashCode() * 31, 31, this.b.D), 31, this.c.D)) * 31);
    }
}
