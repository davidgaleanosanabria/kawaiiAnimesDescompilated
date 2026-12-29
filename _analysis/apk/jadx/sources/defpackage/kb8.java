package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kb8 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ kb8(int i, sd4 sd4Var, sd4 sd4Var2) {
        this.D = (byte) 1;
        this.E = i;
        this.F = sd4Var;
        this.G = sd4Var2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.E;
        sd4 sd4Var = this.G;
        sd4 sd4Var2 = this.F;
        ae2 ae2Var = (ae2) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                lc8.K(sd4Var2, sd4Var, ae2Var, i);
                return oabVar;
            case 1:
                return u0b.TvDeleteSelectionDialog$lambda$0(i, sd4Var2, sd4Var, ae2Var, num.intValue());
            default:
                num.getClass();
                b4b.l(sd4Var2, sd4Var, ae2Var, i);
                return oabVar;
        }
    }

    public /* synthetic */ kb8(sd4 sd4Var, sd4 sd4Var2, int i, byte b) {
        this.D = b;
        this.F = sd4Var;
        this.G = sd4Var2;
        this.E = i;
    }
}
