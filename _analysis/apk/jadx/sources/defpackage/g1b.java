package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1b implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ Object G;

    public /* synthetic */ g1b(Object obj, sd4 sd4Var, int i, byte b) {
        this.D = b;
        this.G = obj;
        this.E = sd4Var;
        this.F = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.F;
        sd4 sd4Var = this.E;
        Object obj3 = this.G;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k1b.d((kh4) obj3, sd4Var, (ae2) obj, i);
                break;
            default:
                ((Integer) obj2).getClass();
                a5b.j((i14) obj3, sd4Var, (ae2) obj, i);
                break;
        }
        return oabVar;
    }
}
