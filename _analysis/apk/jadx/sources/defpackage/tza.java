package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tza implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ sd4 G;
    public final /* synthetic */ zw6 H;
    public final /* synthetic */ int I;
    public final /* synthetic */ int J;

    public /* synthetic */ tza(String str, boolean z, sd4 sd4Var, zw6 zw6Var, int i, int i2, byte b) {
        this.D = b;
        this.E = str;
        this.F = z;
        this.G = sd4Var;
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
                yza.k(this.E, this.F, this.G, this.H, (ae2) obj, this.I, this.J);
                break;
            default:
                ((Integer) obj2).getClass();
                o0b.f(this.E, this.F, this.G, this.H, (ae2) obj, this.I, this.J);
                break;
        }
        return oabVar;
    }
}
