package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y67 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ fu7 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ fu7 H;
    public final /* synthetic */ int I;
    public final /* synthetic */ int J;
    public final /* synthetic */ fu7 K;
    public final /* synthetic */ int L;
    public final /* synthetic */ int M;

    public /* synthetic */ y67(fu7 fu7Var, int i, int i2, fu7 fu7Var2, int i3, int i4, fu7 fu7Var3, int i5, int i6, byte b) {
        this.D = b;
        this.E = fu7Var;
        this.F = i;
        this.G = i2;
        this.H = fu7Var2;
        this.I = i3;
        this.J = i4;
        this.K = fu7Var3;
        this.L = i5;
        this.M = i6;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.M;
        int i2 = this.L;
        fu7 fu7Var = this.K;
        int i3 = this.J;
        int i4 = this.I;
        fu7 fu7Var2 = this.H;
        int i5 = this.G;
        int i6 = this.F;
        fu7 fu7Var3 = this.E;
        eu7 eu7Var = (eu7) obj;
        switch (b) {
            case 0:
                if (fu7Var3 != null) {
                    eu7.l(eu7Var, fu7Var3, (i2 - fu7Var3.D) / 2, (i - fu7Var3.E) / 2);
                }
                eu7.l(eu7Var, fu7Var2, i6, i5);
                eu7.l(eu7Var, fu7Var, i4, i3);
                break;
            case 1:
                eu7.l(eu7Var, fu7Var3, i6, i5);
                eu7.l(eu7Var, fu7Var2, i4, i3);
                eu7.l(eu7Var, fu7Var, i2, i);
                break;
            case 2:
                if (fu7Var3 != null) {
                    eu7.l(eu7Var, fu7Var3, (i2 - fu7Var3.D) / 2, (i - fu7Var3.E) / 2);
                }
                eu7.l(eu7Var, fu7Var2, i6, i5);
                eu7.l(eu7Var, fu7Var, i4, i3);
                break;
            default:
                eu7.l(eu7Var, fu7Var3, i6, i5);
                eu7.l(eu7Var, fu7Var2, i4, i3);
                eu7.l(eu7Var, fu7Var, i2, i);
                break;
        }
        return oabVar;
    }

    public /* synthetic */ y67(fu7 fu7Var, fu7 fu7Var2, int i, int i2, fu7 fu7Var3, int i3, int i4, int i5, int i6, byte b) {
        this.D = b;
        this.E = fu7Var;
        this.H = fu7Var2;
        this.F = i;
        this.G = i2;
        this.K = fu7Var3;
        this.I = i3;
        this.J = i4;
        this.L = i5;
        this.M = i6;
    }
}
