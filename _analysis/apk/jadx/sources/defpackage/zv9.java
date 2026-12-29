package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zv9 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ h37 E;

    public /* synthetic */ zv9(h37 h37Var, byte b) {
        this.D = b;
        this.E = h37Var;
    }

    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.E;
        switch (b) {
            case 0:
                h37Var.setValue(obj);
                break;
            default:
                h37Var.setValue(obj);
                break;
        }
        return oabVar;
    }
}
