package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class i09 implements lh0 {
    public final w09 D;
    public final yz5 E;
    public final yz5 F;
    public final tf2 G;
    public final kh0 H;

    public i09(w09 w09Var) {
        this.D = w09Var;
        final byte b = 0;
        sd4 sd4Var = new sd4(this) { // from class: h09
            public final /* synthetic */ i09 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b2 = b;
                i09 i09Var = this.E;
                switch (b2) {
                    case 0:
                        w09 w09Var2 = i09Var.D;
                        return new x09(w09Var2.G, w09Var2.H, i09Var);
                    default:
                        return new h19(i09Var, i09Var.D.I);
                }
            }
        };
        e66 e66Var = e66.F;
        this.E = hib.D(e66Var, sd4Var);
        final byte b2 = 1;
        this.F = hib.D(e66Var, new sd4(this) { // from class: h09
            public final /* synthetic */ i09 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b3 = b2;
                i09 i09Var = this.E;
                switch (b3) {
                    case 0:
                        w09 w09Var2 = i09Var.D;
                        return new x09(w09Var2.G, w09Var2.H, i09Var);
                    default:
                        return new h19(i09Var, i09Var.D.I);
                }
            }
        });
        tt7 tt7Var = w09Var.D;
        this.G = tt7Var.getAttributes();
        this.H = tt7Var.t();
        w09Var.getParameters();
        tt7Var.getParameters();
    }

    @Override // defpackage.lh0
    public final ai0 b() {
        return (x09) this.E.getValue();
    }

    @Override // defpackage.lh0
    public final tf2 getAttributes() {
        return this.G;
    }

    @Override // defpackage.lh0
    public final Object i(Object obj, l6b l6bVar, oj2 oj2Var) {
        Object objI = this.D.i(obj, l6bVar, oj2Var);
        return objI == il2.D ? objI : oab.a;
    }

    @Override // defpackage.hl2
    public final xk2 k() {
        return this.D.F;
    }

    @Override // defpackage.lh0
    public final bi0 l() {
        return (h19) this.F.getValue();
    }

    @Override // defpackage.lh0
    public final kh0 t() {
        return this.H;
    }
}
