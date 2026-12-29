package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jy4 implements px4 {
    public final k9b a = new k9b();
    public qx4 b = qx4.b;
    public final io4 c = new io4((byte) 8);
    public Object d = em3.a;
    public q8a e = s98.d();
    public final tf2 f = s98.a(true);

    @Override // defpackage.px4
    public final io4 a() {
        return this.c;
    }

    public final void b(l6b l6bVar) {
        tf2 tf2Var = this.f;
        if (l6bVar != null) {
            tf2Var.g(lu8.a, l6bVar);
            return;
        }
        wl0 wl0Var = lu8.a;
        wl0Var.getClass();
        tf2Var.e().remove(wl0Var);
    }

    public final void c(qx4 qx4Var) {
        qx4Var.getClass();
        this.b = qx4Var;
    }

    public final void d(jy4 jy4Var) {
        jy4Var.getClass();
        this.b = jy4Var.b;
        this.d = jy4Var.d;
        tf2 tf2Var = jy4Var.f;
        b((l6b) tf2Var.f(lu8.a));
        k9b k9bVar = jy4Var.a;
        k9b k9bVar2 = this.a;
        uc5.U(k9bVar2, k9bVar);
        k9bVar2.e(k9bVar2.h);
        s27.d(this.c, jy4Var.c);
        for (wl0 wl0Var : tf2Var.d()) {
            wl0Var.getClass();
            this.f.g(wl0Var, tf2Var.c(wl0Var));
        }
    }
}
