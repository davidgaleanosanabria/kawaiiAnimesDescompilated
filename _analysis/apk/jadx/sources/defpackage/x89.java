package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x89 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ i14 F;

    public /* synthetic */ x89(byte b, i14 i14Var, vd4 vd4Var) {
        this.D = b;
        this.E = vd4Var;
        this.F = i14Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                vd4Var.invoke(i14.a(this.F, null, null, null, null, null, null, 55));
                break;
            case 1:
                vd4Var.invoke(i14.a(this.F, null, null, null, null, null, null, 59));
                break;
            default:
                vd4Var.invoke(i14.a(this.F, null, null, null, null, null, null, 61));
                break;
        }
        return oabVar;
    }
}
