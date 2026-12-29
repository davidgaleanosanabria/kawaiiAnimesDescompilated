package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sb8 implements ge4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ int G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;
    public final /* synthetic */ Object J;
    public final /* synthetic */ Object K;

    public /* synthetic */ sb8(sd4 sd4Var, sd4 sd4Var2, sd4 sd4Var3, boolean z, int i, int i2, int i3) {
        this.E = sd4Var;
        this.J = sd4Var2;
        this.K = sd4Var3;
        this.F = z;
        this.G = i;
        this.H = i2;
        this.I = i3;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        Object obj3 = this.K;
        Object obj4 = this.J;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                lc8.E((ueb) obj4, this.F, this.G, this.E, (zw6) obj3, (ae2) obj, this.H, this.I);
                break;
            default:
                ((Integer) obj2).getClass();
                lc8.Q(this.E, (sd4) obj4, (sd4) obj3, this.F, this.G, (ae2) obj, this.H, this.I);
                break;
        }
        return oabVar;
    }

    public /* synthetic */ sb8(ueb uebVar, boolean z, int i, sd4 sd4Var, zw6 zw6Var, int i2, int i3) {
        this.J = uebVar;
        this.F = z;
        this.G = i;
        this.E = sd4Var;
        this.K = zw6Var;
        this.H = i2;
        this.I = i3;
    }
}
