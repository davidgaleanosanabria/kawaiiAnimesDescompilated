package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class et9 implements sg3 {
    public final int a;
    public final yy1 b;
    public final op7 c;
    public final boolean d = true;
    public final float[] e;
    public final pp7 f;
    public final pp7 g;
    public sl7 h;
    public boolean i;
    public boolean j;
    public final sp7 k;
    public final pp7 l;
    public final pp7 m;
    public final sp7 n;
    public final op7 o;
    public final op7 p;
    public final nu2 q;
    public final v37 r;

    public et9(float f, int i, yy1 yy1Var) {
        float[] fArr;
        this.a = i;
        this.b = yy1Var;
        this.c = new op7(f);
        mlb mlbVar = bt9.a;
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.e = fArr;
        this.f = new pp7(0);
        this.g = new pp7(0);
        this.h = sl7.E;
        Boolean bool = Boolean.FALSE;
        this.k = bw9.a(bool);
        this.l = new pp7(0);
        this.m = new pp7(0);
        this.n = bw9.a(bool);
        xy1 xy1Var = (xy1) yy1Var;
        this.o = new op7(d3b.K(0.0f, 0.0f, bt9.y(xy1Var.a, xy1Var.b, f)));
        this.p = new op7(0.0f);
        this.q = new nu2(this, (byte) 1);
        this.r = new v37();
    }

    @Override // defpackage.sg3
    public final Object a(g7 g7Var, aj ajVar) {
        Object objL = t6b.l(new rk9(this, g7Var, null, (byte) 5), ajVar);
        return objL == il2.D ? objL : oab.a;
    }

    public final float b(float f) {
        yy1 yy1Var = this.b;
        return bt9.z(uc5.j(f, Float.valueOf(((xy1) yy1Var).a).floatValue(), Float.valueOf(((xy1) yy1Var).b).floatValue()), this.e, Float.valueOf(((xy1) yy1Var).a).floatValue(), Float.valueOf(((xy1) yy1Var).b).floatValue());
    }

    public final void c(float f, vd4 vd4Var) {
        float fMax;
        float fMin;
        if (this.h == sl7.D) {
            float fG = this.g.g();
            pp7 pp7Var = this.m;
            fMax = Math.max(fG - (pp7Var.g() / 2.0f), 0.0f);
            fMin = Math.min(pp7Var.g() / 2.0f, fMax);
        } else {
            float fG2 = this.f.g();
            pp7 pp7Var2 = this.l;
            fMax = Math.max(fG2 - (pp7Var2.g() / 2.0f), 0.0f);
            fMin = Math.min(pp7Var2.g() / 2.0f, fMax);
        }
        op7 op7Var = this.o;
        float fG3 = op7Var.g() + f;
        op7 op7Var2 = this.p;
        op7Var.i(op7Var2.g() + fG3);
        op7Var2.i(0.0f);
        float fJ = uc5.j(op7Var.g(), fMin, fMax);
        xy1 xy1Var = (xy1) this.b;
        float fB = b(d3b.K(xy1Var.a, xy1Var.b, bt9.y(fMin, fMax, fJ)));
        if (fB == this.c.g()) {
            return;
        }
        if (vd4Var != null) {
            vd4Var.invoke(Float.valueOf(fB));
        } else {
            f(fB);
        }
    }

    public final float d() {
        xy1 xy1Var = (xy1) this.b;
        return bt9.y(xy1Var.a, xy1Var.b, uc5.j(this.c.g(), xy1Var.a, xy1Var.b));
    }

    public final void e(boolean z) {
        this.n.setValue(Boolean.valueOf(z));
    }

    public final void f(float f) {
        if (this.d) {
            f = b(f);
        }
        this.c.i(f);
    }
}
