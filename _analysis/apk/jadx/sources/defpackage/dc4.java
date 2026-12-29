package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dc4 {
    public static final dc4 c = new dc4("");
    public final ec4 a;
    public transient dc4 b;

    public dc4(String str) {
        str.getClass();
        this.a = new ec4(this, str);
    }

    public final dc4 a(p47 p47Var) {
        p47Var.getClass();
        return new dc4(this.a.a(p47Var), this);
    }

    public final dc4 b() {
        dc4 dc4Var = this.b;
        if (dc4Var != null) {
            return dc4Var;
        }
        ec4 ec4Var = this.a;
        if (ec4Var.c()) {
            fi3.n("root");
            return null;
        }
        dc4 dc4Var2 = new dc4(ec4Var.e());
        this.b = dc4Var2;
        return dc4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dc4) {
            return vc5.c(this.a, ((dc4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    public dc4(ec4 ec4Var) {
        this.a = ec4Var;
    }

    public dc4(ec4 ec4Var, dc4 dc4Var) {
        this.a = ec4Var;
        this.b = dc4Var;
    }
}
