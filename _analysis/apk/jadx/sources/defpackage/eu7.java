package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eu7 implements q03 {
    public boolean D;

    public static void k(eu7 eu7Var, fu7 fu7Var, long j) {
        eu7Var.f(fu7Var);
        fu7Var.m0(ea5.c(j, fu7Var.H), 0.0f, null);
    }

    public static void l(eu7 eu7Var, fu7 fu7Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (eu7Var.d() == ny5.D || eu7Var.e() == 0) {
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c(j, fu7Var.H), 0.0f, null);
        } else {
            int iE = (eu7Var.e() - fu7Var.D) - ((int) (j >> 32));
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), fu7Var.H), 0.0f, null);
        }
    }

    public static void n(eu7 eu7Var, fu7 fu7Var, int i, int i2, vd4 vd4Var, int i3) {
        if ((i3 & 8) != 0) {
            vd4Var = kg2.L;
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (eu7Var.d() == ny5.D || eu7Var.e() == 0) {
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c(j, fu7Var.H), 0.0f, vd4Var);
        } else {
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c((((long) ((eu7Var.e() - fu7Var.D) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), fu7Var.H), 0.0f, vd4Var);
        }
    }

    public static void p(eu7 eu7Var, fu7 fu7Var, long j) {
        tn7 tn7Var = kg2.L;
        if (eu7Var.d() == ny5.D || eu7Var.e() == 0) {
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c(j, fu7Var.H), 0.0f, tn7Var);
        } else {
            int iE = (eu7Var.e() - fu7Var.D) - ((int) (j >> 32));
            eu7Var.f(fu7Var);
            fu7Var.m0(ea5.c((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), fu7Var.H), 0.0f, tn7Var);
        }
    }

    public static void r(eu7 eu7Var, fu7 fu7Var, int i, int i2, vd4 vd4Var, int i3) {
        if ((i3 & 8) != 0) {
            vd4Var = kg2.L;
        }
        eu7Var.f(fu7Var);
        fu7Var.m0(ea5.c((((long) i) << 32) | (((long) i2) & 4294967295L), fu7Var.H), 0.0f, vd4Var);
    }

    public static void s(eu7 eu7Var, fu7 fu7Var, long j) {
        tn7 tn7Var = kg2.L;
        eu7Var.f(fu7Var);
        fu7Var.m0(ea5.c(j, fu7Var.H), 0.0f, tn7Var);
    }

    public my5 c() {
        return null;
    }

    public abstract ny5 d();

    public abstract int e();

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(fu7 fu7Var) {
        if (fu7Var instanceof my6) {
            ((my6) fu7Var).K(this.D);
        }
    }

    public final void h(fu7 fu7Var, int i, int i2, float f) {
        f(fu7Var);
        fu7Var.m0(ea5.c((((long) i) << 32) | (((long) i2) & 4294967295L), fu7Var.H), f, null);
    }

    public float a(ft4 ft4Var, float f) {
        return f;
    }
}
