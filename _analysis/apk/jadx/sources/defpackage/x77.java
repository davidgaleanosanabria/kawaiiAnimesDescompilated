package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x77 {
    public final mk4 a;
    public boolean b;
    public boolean c = true;
    public final k87 d = new k87();
    public final p27 e = ql7.a();
    public final p27 f = ql7.a();
    public final p27 g = ql7.a();

    public x77(mk4 mk4Var) {
        this.a = mk4Var;
    }

    public static void a(x77 x77Var, z77 z77Var) {
        x77Var.getClass();
        z77Var.getClass();
        x77Var.d();
        if (x77Var.f.a(z77Var)) {
            k87 k87Var = x77Var.d;
            k87Var.getClass();
            if (z77Var.g != null) {
                nb9.j("Handler '", z77Var, "' is already registered with a dispatcher");
                return;
            }
            k87Var.e.addFirst(z77Var);
            z77Var.g = x77Var;
            k87Var.b();
        }
    }

    public final void b(j87 j87Var) {
        d();
        if (this.g.a(j87Var)) {
            this.d.a(this, j87Var, -1);
        }
    }

    public final void c(di7 di7Var, int i) {
        d();
        if (i != 1 && i != 0) {
            nb9.g(dl4.g(i, "Unsupported priority value: "));
        } else if (this.g.a(di7Var)) {
            this.d.a(this, di7Var, i);
        }
    }

    public final void d() {
        if (this.b) {
            fi3.n("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    public final void e(j87 j87Var, w77 w77Var) {
        d();
        if (this.c) {
            k87 k87Var = this.d;
            k87Var.getClass();
            if (k87Var.g == 0) {
                z77 z77VarC = k87Var.c(-1);
                k87Var.f = z77VarC;
                k87Var.g = -1;
                k87Var.h = j87Var;
                if (w77Var != null) {
                    if (z77VarC != null) {
                        z77VarC.d = new n87(w77Var, -1);
                        z77VarC.f(w77Var);
                    }
                    k87Var.a.l(null, new n87(w77Var, -1));
                }
            }
        }
    }
}
