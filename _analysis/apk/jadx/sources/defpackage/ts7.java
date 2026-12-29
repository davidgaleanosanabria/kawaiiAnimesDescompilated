package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ts7 extends rs7 {
    public final ss7 G;
    public Object H;
    public boolean I;
    public int J;

    public ts7(ss7 ss7Var, fxa[] fxaVarArr) {
        super(ss7Var.F, fxaVarArr);
        this.G = ss7Var;
        this.J = ss7Var.H;
    }

    public final void c(int i, exa exaVar, Object obj, int i2) {
        int i3 = i2 * 5;
        fxa[] fxaVarArr = this.D;
        if (i3 <= 30) {
            int iC = 1 << z3c.C(i, i3);
            if (exaVar.h(iC)) {
                fxaVarArr[i2].a(exaVar.d, Integer.bitCount(exaVar.a) << 1, exaVar.f(iC));
                this.E = i2;
                return;
            } else {
                int iT = exaVar.t(iC);
                exa exaVarS = exaVar.s(iT);
                fxaVarArr[i2].a(exaVar.d, Integer.bitCount(exaVar.a) << 1, iT);
                c(i, exaVarS, obj, i2 + 1);
                return;
            }
        }
        fxa fxaVar = fxaVarArr[i2];
        Object[] objArr = exaVar.d;
        fxaVar.a(objArr, objArr.length, 0);
        while (true) {
            fxa fxaVar2 = fxaVarArr[i2];
            if (vc5.c(fxaVar2.D[fxaVar2.F], obj)) {
                this.E = i2;
                return;
            } else {
                fxaVarArr[i2].F += 2;
            }
        }
    }

    @Override // defpackage.rs7, java.util.Iterator
    public final Object next() {
        if (this.G.H != this.J) {
            fi3.e();
            return null;
        }
        if (!this.F) {
            l24.f();
            return null;
        }
        fxa fxaVar = this.D[this.E];
        this.H = fxaVar.D[fxaVar.F];
        this.I = true;
        return super.next();
    }

    @Override // defpackage.rs7, java.util.Iterator
    public final void remove() {
        if (!this.I) {
            nb9.p();
            return;
        }
        boolean z = this.F;
        ss7 ss7Var = this.G;
        if (!z) {
            t6b.e(ss7Var).remove(this.H);
        } else {
            if (!z) {
                l24.f();
                return;
            }
            fxa fxaVar = this.D[this.E];
            Object obj = fxaVar.D[fxaVar.F];
            t6b.e(ss7Var).remove(this.H);
            c(obj != null ? obj.hashCode() : 0, ss7Var.F, obj, 0);
        }
        this.H = null;
        this.I = false;
        this.J = ss7Var.H;
    }
}
