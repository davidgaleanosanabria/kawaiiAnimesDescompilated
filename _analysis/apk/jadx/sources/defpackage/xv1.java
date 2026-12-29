package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xv1 {
    public final dc4 a;
    public final dc4 b;
    public final boolean c;

    public xv1(dc4 dc4Var, dc4 dc4Var2, boolean z) {
        dc4Var.getClass();
        dc4Var2.getClass();
        this.a = dc4Var;
        this.b = dc4Var2;
        this.c = z;
        dc4Var2.a.c();
    }

    public static final String c(dc4 dc4Var) {
        String str = dc4Var.a.a;
        return r5a.H0(str, '/') ? ll7.o("`", str, '`') : str;
    }

    public final dc4 a() {
        dc4 dc4Var = this.a;
        boolean zC = dc4Var.a.c();
        dc4 dc4Var2 = this.b;
        if (zC) {
            return dc4Var2;
        }
        return new dc4(dc4Var.a.a + '.' + dc4Var2.a.a);
    }

    public final String b() {
        dc4 dc4Var = this.a;
        boolean zC = dc4Var.a.c();
        dc4 dc4Var2 = this.b;
        if (zC) {
            return c(dc4Var2);
        }
        return y5a.z0(dc4Var.a.a, '.', '/') + "/" + c(dc4Var2);
    }

    public final xv1 d(p47 p47Var) {
        p47Var.getClass();
        return new xv1(this.a, this.b.a(p47Var), this.c);
    }

    public final xv1 e() {
        dc4 dc4VarB = this.b.b();
        if (dc4VarB.a.c()) {
            return null;
        }
        return new xv1(this.a, dc4VarB, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv1)) {
            return false;
        }
        xv1 xv1Var = (xv1) obj;
        return vc5.c(this.a, xv1Var.a) && vc5.c(this.b, xv1Var.b) && this.c == xv1Var.c;
    }

    public final p47 f() {
        return this.b.a.g();
    }

    public final boolean g() {
        return !this.b.b().a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean zC = this.a.a.c();
        String strB = b();
        return zC ? "/".concat(strB) : strB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xv1(dc4 dc4Var, p47 p47Var) {
        this(dc4Var, t6b.O(p47Var), false);
        dc4Var.getClass();
        p47Var.getClass();
        dc4 dc4Var2 = dc4.c;
    }
}
