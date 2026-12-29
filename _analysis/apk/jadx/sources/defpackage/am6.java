package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class am6 extends jxb {
    public final boolean l;
    public final pna m;
    public final ona n;
    public yl6 o;
    public xl6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public am6(l01 l01Var, boolean z) {
        super(l01Var);
        this.l = z && l01Var.h();
        this.m = new pna();
        this.n = new ona();
        qna qnaVarF = l01Var.f();
        if (qnaVarF == null) {
            this.o = new yl6(new zl6(l01Var.g()), pna.p, yl6.e);
        } else {
            this.o = new yl6(qnaVarF, null, null);
            this.s = true;
        }
    }

    @Override // defpackage.jxb
    public final void A() {
        if (this.l) {
            return;
        }
        this.q = true;
        z();
    }

    @Override // defpackage.l01
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final xl6 a(pr6 pr6Var, vf vfVar, long j) {
        xl6 xl6Var = new xl6(pr6Var, vfVar, j);
        i6c.z(xl6Var.G == null);
        xl6Var.G = this.k;
        if (!this.r) {
            this.p = xl6Var;
            if (!this.q) {
                this.q = true;
                z();
            }
            return xl6Var;
        }
        Object obj = pr6Var.a;
        if (this.o.d != null && obj.equals(yl6.e)) {
            obj = this.o.d;
        }
        xl6Var.a(pr6Var.a(obj));
        return xl6Var;
    }

    public final boolean C(long j) {
        xl6 xl6Var = this.p;
        int iB = this.o.b(xl6Var.D.a);
        if (iB == -1) {
            return false;
        }
        yl6 yl6Var = this.o;
        ona onaVar = this.n;
        yl6Var.f(iB, onaVar, false);
        long j2 = onaVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        xl6Var.J = j;
        return true;
    }

    @Override // defpackage.l01
    public final void m(pp6 pp6Var) {
        xl6 xl6Var = (xl6) pp6Var;
        if (xl6Var.H != null) {
            l01 l01Var = xl6Var.G;
            l01Var.getClass();
            l01Var.m(xl6Var.H);
        }
        if (pp6Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.ne2, defpackage.l01
    public final void o() {
        this.r = false;
        this.q = false;
        super.o();
    }

    @Override // defpackage.l01
    public final void r(ap6 ap6Var) {
        if (this.s) {
            yl6 yl6Var = this.o;
            qna qnaVar = yl6Var.b;
            this.o = new yl6(qnaVar instanceof rna ? new rna(((rna) qnaVar).b, ap6Var) : new rna(qnaVar, ap6Var), yl6Var.c, yl6Var.d);
        } else {
            this.o = new yl6(new zl6(ap6Var), pna.p, yl6.e);
        }
        this.k.r(ap6Var);
    }

    @Override // defpackage.jxb
    public final pr6 x(pr6 pr6Var) {
        Object obj = pr6Var.a;
        Object obj2 = this.o.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = yl6.e;
        }
        return pr6Var.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.jxb
    public final void y(qna qnaVar) {
        long j;
        yl6 yl6Var;
        pr6 pr6VarA;
        yl6 yl6Var2;
        if (this.r) {
            yl6 yl6Var3 = this.o;
            this.o = new yl6(qnaVar, yl6Var3.c, yl6Var3.d);
            xl6 xl6Var = this.p;
            if (xl6Var != null) {
                C(xl6Var.J);
            }
        } else {
            if (!qnaVar.p()) {
                pna pnaVar = this.m;
                qnaVar.n(0, pnaVar);
                long j2 = pnaVar.k;
                Object obj = pnaVar.a;
                xl6 xl6Var2 = this.p;
                ona onaVar = this.n;
                if (xl6Var2 != null) {
                    long j3 = xl6Var2.E;
                    this.o.g(xl6Var2.D.a, onaVar);
                    long j4 = onaVar.e + j3;
                    this.o.m(0, pnaVar, 0L);
                    if (j4 != pnaVar.k) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = qnaVar.i(pnaVar, onaVar, 0, j);
                Object obj2 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    yl6 yl6Var4 = this.o;
                    yl6Var = new yl6(qnaVar, yl6Var4.c, yl6Var4.d);
                } else {
                    yl6Var = new yl6(qnaVar, obj, obj2);
                }
                this.o = yl6Var;
                xl6 xl6Var3 = this.p;
                if (xl6Var3 != null && C(jLongValue)) {
                    pr6 pr6Var = xl6Var3.D;
                    Object obj3 = pr6Var.a;
                    if (this.o.d != null && obj3.equals(yl6.e)) {
                        obj3 = this.o.d;
                    }
                    pr6VarA = pr6Var.a(obj3);
                }
                this.s = true;
                this.r = true;
                l(this.o);
                if (pr6VarA != null) {
                    xl6 xl6Var4 = this.p;
                    xl6Var4.getClass();
                    xl6Var4.a(pr6VarA);
                }
            }
            if (this.s) {
                yl6 yl6Var5 = this.o;
                yl6Var2 = new yl6(qnaVar, yl6Var5.c, yl6Var5.d);
            } else {
                yl6Var2 = new yl6(qnaVar, pna.p, yl6.e);
            }
            this.o = yl6Var2;
        }
        pr6VarA = null;
        this.s = true;
        this.r = true;
        l(this.o);
        if (pr6VarA != null) {
            xl6 xl6Var5 = this.p;
            xl6Var5.getClass();
            xl6Var5.a(pr6VarA);
        }
    }
}
