package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jg4 implements ku6, Cloneable {
    public final ug4 D;
    public ug4 E;

    public jg4(ug4 ug4Var) {
        this.D = ug4Var;
        if (ug4Var.o()) {
            fi3.j("Default instance must be immutable.");
            throw null;
        }
        this.E = ug4Var.r();
    }

    public static void f(Object obj, Object obj2) {
        sh8 sh8Var = sh8.c;
        sh8Var.getClass();
        sh8Var.a(obj.getClass()).a(obj, obj2);
    }

    public final ug4 a() {
        ug4 ug4VarC = c();
        ug4VarC.getClass();
        if (ug4.n(ug4VarC, true)) {
            return ug4VarC;
        }
        throw new iab();
    }

    public final ug4 c() {
        boolean zO = this.E.o();
        ug4 ug4Var = this.E;
        if (!zO) {
            return ug4Var;
        }
        ug4Var.getClass();
        sh8 sh8Var = sh8.c;
        sh8Var.getClass();
        sh8Var.a(ug4Var.getClass()).b(ug4Var);
        ug4Var.p();
        return this.E;
    }

    public final jg4 d() {
        jg4 jg4VarQ = this.D.d();
        jg4VarQ.E = c();
        return jg4VarQ;
    }

    public final void e() {
        if (this.E.o()) {
            return;
        }
        ug4 ug4VarR = this.D.r();
        f(ug4VarR, this.E);
        this.E = ug4VarR;
    }
}
