package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fja implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ xo8 E;
    public final /* synthetic */ xo8 F;
    public final /* synthetic */ uja G;

    public /* synthetic */ fja(xo8 xo8Var, xo8 xo8Var2, uja ujaVar, byte b) {
        this.D = b;
        this.E = xo8Var;
        this.F = xo8Var2;
        this.G = ujaVar;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        xo8 xo8Var = this.F;
        uja ujaVar = this.G;
        xo8 xo8Var2 = this.E;
        switch (b) {
            case 0:
                uja.j(xo8Var2, xo8Var, ujaVar);
                break;
            case 1:
                uja.g(xo8Var2, xo8Var, ujaVar);
                break;
            case 2:
                uja.g(xo8Var2, xo8Var, ujaVar);
                break;
            default:
                uja.j(xo8Var2, xo8Var, ujaVar);
                break;
        }
        return oabVar;
    }

    public /* synthetic */ fja(xo8 xo8Var, uja ujaVar, xo8 xo8Var2, byte b) {
        this.D = b;
        this.E = xo8Var;
        this.G = ujaVar;
        this.F = xo8Var2;
    }
}
