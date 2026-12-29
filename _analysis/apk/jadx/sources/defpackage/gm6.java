package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gm6 {
    public final long a;
    public final tk2 b;

    public gm6(long j, tk2 tk2Var) {
        this.a = j;
        this.b = tk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gm6) {
            gm6 gm6Var = (gm6) obj;
            return zg7.b(this.a, gm6Var.a) && this.b == gm6Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PointNRound(o=" + zg7.h(this.a) + ", r=" + this.b + ")";
    }
}
