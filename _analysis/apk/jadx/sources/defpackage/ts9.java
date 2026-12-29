package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts9 implements vd4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ fu7 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ fu7 G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;
    public final /* synthetic */ Object J;

    public /* synthetic */ ts9(fu7 fu7Var, int i, int i2, fu7 fu7Var2, int i3, wo8 wo8Var) {
        this.E = fu7Var;
        this.F = i;
        this.H = i2;
        this.G = fu7Var2;
        this.I = i3;
        this.J = wo8Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.I;
        Object obj2 = this.J;
        int i2 = this.H;
        fu7 fu7Var = this.G;
        int i3 = this.F;
        fu7 fu7Var2 = this.E;
        switch (b) {
            case 0:
                eu7 eu7Var = (eu7) obj;
                eu7.l(eu7Var, fu7Var2, i3, i2);
                eu7.l(eu7Var, fu7Var, i, ((wo8) obj2).D);
                break;
            default:
                fu7 fu7Var3 = (fu7) obj2;
                eu7 eu7Var2 = (eu7) obj;
                eu7.l(eu7Var2, fu7Var2, 0, (i3 - fu7Var2.E) / 2);
                if (fu7Var != null) {
                    eu7.l(eu7Var2, fu7Var, i2, (i3 - fu7Var.E) / 2);
                }
                if (fu7Var3 != null) {
                    eu7.l(eu7Var2, fu7Var3, i, (i3 - fu7Var3.E) / 2);
                }
                break;
        }
        return oabVar;
    }

    public /* synthetic */ ts9(fu7 fu7Var, int i, fu7 fu7Var2, int i2, fu7 fu7Var3, int i3) {
        this.E = fu7Var;
        this.F = i;
        this.G = fu7Var2;
        this.H = i2;
        this.J = fu7Var3;
        this.I = i3;
    }
}
