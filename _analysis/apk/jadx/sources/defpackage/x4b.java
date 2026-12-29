package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x4b implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ q94 E;

    public /* synthetic */ x4b(q94 q94Var, byte b) {
        this.D = b;
        this.E = q94Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        q94 q94Var = this.E;
        switch (b) {
            case 0:
                g94 g94Var = (g94) obj;
                g94Var.getClass();
                g94Var.i(q94Var);
                break;
            default:
                g94 g94Var2 = (g94) obj;
                g94Var2.getClass();
                g94Var2.g(q94Var);
                g94Var2.h(q94Var);
                break;
        }
        return oabVar;
    }
}
