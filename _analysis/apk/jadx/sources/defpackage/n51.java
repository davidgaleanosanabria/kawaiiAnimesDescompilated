package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n51 {
    public final float a;
    public final ax9 b;

    public n51(float f, ax9 ax9Var) {
        this.a = f;
        this.b = ax9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n51)) {
            return false;
        }
        n51 n51Var = (n51) obj;
        return ke3.b(this.a, n51Var.a) && this.b.equals(n51Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b.a) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ke3.c(this.a) + ", brush=" + this.b + ")";
    }
}
