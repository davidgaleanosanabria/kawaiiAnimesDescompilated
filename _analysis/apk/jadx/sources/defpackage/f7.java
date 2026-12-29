package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ k7 E;

    public /* synthetic */ f7(k7 k7Var, byte b) {
        this.D = b;
        this.E = k7Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        k7 k7Var = this.E;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th != null) {
                    k7Var.close();
                }
                break;
            default:
                k7Var.close();
                break;
        }
        return oabVar;
    }
}
