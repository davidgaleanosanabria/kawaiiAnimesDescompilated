package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yn8 implements xn8 {
    public zn8 a;
    public int b;
    public sf4 c;
    public ge4 d;
    public int e;
    public k27 f;
    public z27 g;

    public yn8(zn8 zn8Var) {
        this.a = zn8Var;
    }

    public final boolean a() {
        if (this.a != null) {
            sf4 sf4Var = this.c;
            if (sf4Var != null ? sf4Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        zn8 zn8Var = this.a;
        if (zn8Var != null) {
            zn8Var.l(this, null);
        }
    }

    public final pd5 c(Object obj) {
        pd5 pd5VarL;
        zn8 zn8Var = this.a;
        return (zn8Var == null || (pd5VarL = zn8Var.l(this, obj)) == null) ? pd5.D : pd5VarL;
    }

    public final void d() {
        zn8 zn8Var = this.a;
        if (zn8Var != null) {
            zn8Var.b();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void e(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void f() {
        this.b |= 1;
    }

    public final void g(ge4 ge4Var) {
        this.d = ge4Var;
    }
}
