package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wk0 implements xk0 {
    public final jo7 a;
    public final n8a b;

    public wk0(jo7 jo7Var, n8a n8aVar) {
        this.a = jo7Var;
        this.b = n8aVar;
    }

    @Override // defpackage.xk0
    public final jo7 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) obj;
        return this.a.equals(wk0Var.a) && this.b.equals(wk0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.a + ", result=" + this.b + ")";
    }
}
