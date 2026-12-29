package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cc1 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ jc1 E;

    public /* synthetic */ cc1(jc1 jc1Var, byte b) {
        this.D = b;
        this.E = jc1Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        jc1 jc1Var = this.E;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    jc1Var.a(th);
                }
                return oab.a;
            case 1:
                ((uy4) obj).getClass();
                return jc1Var;
            default:
                return jc1Var;
        }
    }
}
