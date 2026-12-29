package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oz2 extends yw6 {
    public final int R = nc7.e(this);
    public yw6 S;

    @Override // defpackage.yw6
    public final void d1() {
        super.d1();
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.m1(this.K);
            if (!yw6Var.Q) {
                yw6Var.d1();
            }
        }
    }

    @Override // defpackage.yw6
    public final void e1() {
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.e1();
        }
        super.e1();
    }

    @Override // defpackage.yw6
    public final void i1() {
        super.i1();
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.i1();
        }
    }

    @Override // defpackage.yw6
    public final void j1() {
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.j1();
        }
        super.j1();
    }

    @Override // defpackage.yw6
    public final void k1() {
        super.k1();
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.k1();
        }
    }

    @Override // defpackage.yw6
    public final void l1(yw6 yw6Var) {
        this.D = yw6Var;
        for (yw6 yw6Var2 = this.S; yw6Var2 != null; yw6Var2 = yw6Var2.I) {
            yw6Var2.l1(yw6Var);
        }
    }

    @Override // defpackage.yw6
    public final void m1(hc7 hc7Var) {
        this.K = hc7Var;
        for (yw6 yw6Var = this.S; yw6Var != null; yw6Var = yw6Var.I) {
            yw6Var.m1(hc7Var);
        }
    }

    public final jz2 n1(jz2 jz2Var) {
        yw6 yw6Var = ((yw6) jz2Var).D;
        if (yw6Var != jz2Var) {
            yw6 yw6Var2 = jz2Var instanceof yw6 ? (yw6) jz2Var : null;
            yw6 yw6Var3 = yw6Var2 != null ? yw6Var2.H : null;
            if (yw6Var != this.D || !vc5.c(yw6Var3, this)) {
                fi3.n("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (yw6Var.Q) {
                m75.c("Cannot delegate to an already attached node");
            }
            yw6Var.l1(this.D);
            int i = this.F;
            int iF = nc7.f(yw6Var);
            yw6Var.F = iF;
            int i2 = this.F;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof xy5)) {
                m75.c("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + yw6Var);
            }
            yw6Var.I = this.S;
            this.S = yw6Var;
            yw6Var.H = this;
            p1(this.F | iF, false);
            if (this.Q) {
                if (i3 == 0 || (i & 2) != 0) {
                    m1(this.K);
                } else {
                    l83 l83Var = sm2.P(this).k0;
                    this.D.m1(null);
                    l83Var.k();
                }
                yw6Var.d1();
                yw6Var.j1();
                if (!yw6Var.Q) {
                    m75.c("autoInvalidateInsertedNode called on unattached node");
                }
                nc7.a(yw6Var, -1, 1);
            }
        }
        return jz2Var;
    }

    public final void o1(jz2 jz2Var) {
        yw6 yw6Var = null;
        for (yw6 yw6Var2 = this.S; yw6Var2 != null; yw6Var2 = yw6Var2.I) {
            if (yw6Var2 == jz2Var) {
                boolean z = yw6Var2.Q;
                if (z) {
                    k27 k27Var = nc7.a;
                    if (!z) {
                        m75.c("autoInvalidateRemovedNode called on unattached node");
                    }
                    nc7.a(yw6Var2, -1, 2);
                    yw6Var2.k1();
                    yw6Var2.e1();
                }
                yw6Var2.l1(yw6Var2);
                yw6Var2.G = 0;
                yw6 yw6Var3 = yw6Var2.I;
                if (yw6Var == null) {
                    this.S = yw6Var3;
                } else {
                    yw6Var.I = yw6Var3;
                }
                yw6Var2.I = null;
                yw6Var2.H = null;
                int i = this.F;
                int iF = nc7.f(this);
                p1(iF, true);
                if (this.Q && (i & 2) != 0 && (iF & 2) == 0) {
                    l83 l83Var = sm2.P(this).k0;
                    this.D.m1(null);
                    l83Var.k();
                    return;
                }
                return;
            }
            yw6Var = yw6Var2;
        }
        bv2.h(jz2Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [yw6] */
    /* JADX WARN: Type inference failed for: r2v2, types: [yw6] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void p1(int i, boolean z) {
        yw6 yw6Var;
        int i2 = this.F;
        this.F = i;
        if (i2 != i) {
            yw6 yw6Var2 = this.D;
            if (yw6Var2 == this) {
                this.G = i;
            }
            boolean z2 = this.Q;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.F;
                    r2.F = i;
                    if (r2 == yw6Var2) {
                        break;
                    } else {
                        r2 = r2.H;
                    }
                }
                if (z && r2 == yw6Var2) {
                    i = nc7.f(yw6Var2);
                    yw6Var2.F = i;
                }
                int i3 = i | ((r2 == 0 || (yw6Var = r2.I) == null) ? 0 : yw6Var.G);
                for (?? r3 = r2; r3 != 0; r3 = r3.H) {
                    i3 |= r3.F;
                    r3.G = i3;
                }
            }
        }
    }
}
