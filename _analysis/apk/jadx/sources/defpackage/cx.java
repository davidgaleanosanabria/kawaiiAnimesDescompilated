package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ float F;
    public final /* synthetic */ Object G;

    public /* synthetic */ cx(byte b, float f, vd4 vd4Var, Object obj) {
        this.D = b;
        this.E = vd4Var;
        this.F = f;
        this.G = obj;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        Object obj = this.G;
        float f = this.F;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                vd4Var.invoke(Float.valueOf(f));
                ((h37) obj).setValue(Boolean.FALSE);
                break;
            default:
                vd4Var.invoke(Float.valueOf(f));
                ((vd4) obj).invoke(Boolean.FALSE);
                break;
        }
        return oabVar;
    }
}
