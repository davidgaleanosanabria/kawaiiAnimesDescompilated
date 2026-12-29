package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ir9 {
    public static final ir9 c;
    public final s63 a;
    public final s63 b;

    static {
        r63 r63Var = r63.a;
        c = new ir9(r63Var, r63Var);
    }

    public ir9(s63 s63Var, s63 s63Var2) {
        this.a = s63Var;
        this.b = s63Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir9)) {
            return false;
        }
        ir9 ir9Var = (ir9) obj;
        return this.a.equals(ir9Var.a) && this.b.equals(ir9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
