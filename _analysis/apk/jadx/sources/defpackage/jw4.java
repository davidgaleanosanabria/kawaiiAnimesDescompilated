package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jw4 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ vd4 F;

    public /* synthetic */ jw4(vd4 vd4Var, vd4 vd4Var2, byte b) {
        this.D = b;
        this.E = vd4Var;
        this.F = vd4Var2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        vd4 vd4Var = this.F;
        vd4 vd4Var2 = this.E;
        switch (b) {
            case 0:
                obj.getClass();
                if (vd4Var2 != null) {
                    vd4Var2.invoke(obj);
                }
                vd4Var.invoke(obj);
                break;
            case 1:
                vd4Var2.invoke(obj);
                vd4Var.invoke(obj);
                break;
            default:
                vd4Var2.invoke(obj);
                vd4Var.invoke(obj);
                break;
        }
        return oabVar;
    }
}
