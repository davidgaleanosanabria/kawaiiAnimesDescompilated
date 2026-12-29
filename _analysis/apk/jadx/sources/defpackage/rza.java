package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rza implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ sd4 G;
    public final /* synthetic */ int H;

    public /* synthetic */ rza(String str, boolean z, sd4 sd4Var, int i, byte b) {
        this.D = b;
        this.E = str;
        this.F = z;
        this.G = sd4Var;
        this.H = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.H;
        sd4 sd4Var = this.G;
        boolean z = this.F;
        String str = this.E;
        ae2 ae2Var = (ae2) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yza.m(str, z, sd4Var, ae2Var, i);
                break;
            default:
                u0b.s(str, z, sd4Var, ae2Var, i);
                break;
        }
        return oabVar;
    }
}
