package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mg4 implements Cloneable {
    public final xg4 D;
    public xg4 E;

    public mg4(xg4 xg4Var) {
        this.D = xg4Var;
        if (xg4Var.f()) {
            fi3.j("Default instance must be immutable.");
            throw null;
        }
        this.E = xg4Var.h();
    }

    public static void d(yh8 yh8Var, int i) {
        String str = "Element at index " + (yh8Var.F - i) + " is null.";
        for (int i2 = yh8Var.F - 1; i2 >= i; i2--) {
            yh8Var.remove(i2);
        }
        throw new NullPointerException(str);
    }

    public final xg4 a() {
        xg4 xg4VarB = b();
        xg4VarB.getClass();
        if (xg4.e(xg4VarB, true)) {
            return xg4VarB;
        }
        throw new kab();
    }

    public final xg4 b() {
        boolean zF = this.E.f();
        xg4 xg4Var = this.E;
        if (!zF) {
            return xg4Var;
        }
        xg4Var.getClass();
        vh8 vh8Var = vh8.b;
        vh8Var.getClass();
        vh8Var.a(xg4Var.getClass()).b(xg4Var);
        xg4Var.g();
        return this.E;
    }

    public final void c() {
        if (this.E.f()) {
            return;
        }
        xg4 xg4VarH = this.D.h();
        xg4 xg4Var = this.E;
        vh8 vh8Var = vh8.b;
        vh8Var.getClass();
        vh8Var.a(xg4VarH.getClass()).a(xg4VarH, xg4Var);
        this.E = xg4VarH;
    }

    public final Object clone() {
        mg4 mg4Var = (mg4) this.D.b(5);
        mg4Var.E = b();
        return mg4Var;
    }
}
