package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y1b implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ q94 F;

    public /* synthetic */ y1b(sd4 sd4Var, q94 q94Var, byte b) {
        this.D = b;
        this.E = sd4Var;
        this.F = q94Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        q94 q94Var = this.F;
        sd4 sd4Var = this.E;
        switch (b) {
            case 0:
                g94 g94Var = (g94) obj;
                g94Var.getClass();
                if (sd4Var != null) {
                    g94Var.i(q94Var);
                }
                break;
            default:
                ((vq5) obj).getClass();
                sd4Var.invoke();
                try {
                    q94.a(q94Var);
                } catch (Throwable unused) {
                }
                break;
        }
        return oabVar;
    }
}
