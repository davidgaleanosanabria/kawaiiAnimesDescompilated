package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j87 {
    public x77 a;
    public boolean b;

    public final void a() {
        x77 x77Var = this.a;
        if (x77Var == null) {
            fi3.n("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            x77Var.e(this, null);
        }
        x77Var.d();
        if (x77Var.c) {
            k87 k87Var = x77Var.d;
            mk4 mk4Var = x77Var.a;
            k87Var.getClass();
            if (equals(k87Var.h) && -1 == k87Var.g) {
                z77 z77VarC = k87Var.f;
                if (z77VarC == null) {
                    z77VarC = k87Var.c(-1);
                }
                k87Var.f = null;
                k87Var.g = 0;
                k87Var.h = null;
                m87 m87Var = m87.a;
                if (z77VarC != null) {
                    z77VarC.d = m87Var;
                    z77VarC.d();
                } else if (mk4Var != null) {
                    ((ki7) mk4Var.E).a.run();
                }
                k87Var.a.l(null, m87Var);
            }
        }
        this.b = false;
    }

    public void c() {
    }

    public void b(boolean z) {
    }
}
