package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y54 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ aa8 E;

    public /* synthetic */ y54(aa8 aa8Var, byte b) {
        this.D = b;
        this.E = aa8Var;
    }

    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        byte b = this.D;
        oab oabVar = oab.a;
        aa8 aa8Var = this.E;
        switch (b) {
            case 0:
                aa8Var.setValue(obj);
                break;
            default:
                aa8Var.setValue(obj);
                break;
        }
        return oabVar;
    }
}
