package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nx implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ sd4 G;
    public final /* synthetic */ zw6 H;
    public final /* synthetic */ int I;
    public final /* synthetic */ int J;

    public /* synthetic */ nx(boolean z, sd4 sd4Var, sd4 sd4Var2, zw6 zw6Var, int i, int i2, byte b) {
        this.D = b;
        this.E = z;
        this.F = sd4Var;
        this.G = sd4Var2;
        this.H = zw6Var;
        this.I = i;
        this.J = i2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ay.C(this.E, this.F, this.G, this.H, (ae2) obj, this.I, this.J);
                break;
            default:
                ((Integer) obj2).getClass();
                j52.y(this.E, this.F, this.G, this.H, (ae2) obj, this.I, this.J);
                break;
        }
        return oabVar;
    }
}
