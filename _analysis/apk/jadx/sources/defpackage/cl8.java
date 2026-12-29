package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cl8 {
    public static final cl8 c;
    public final bl8 a;
    public final bl8 b;

    static {
        bl8 bl8Var = new bl8(-1, -1, -1);
        c = new cl8(bl8Var, bl8Var);
    }

    public cl8(bl8 bl8Var, bl8 bl8Var2) {
        this.a = bl8Var;
        this.b = bl8Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl8)) {
            return false;
        }
        cl8 cl8Var = (cl8) obj;
        return this.a.equals(cl8Var.a) && this.b.equals(cl8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a + "-" + this.b;
    }
}
