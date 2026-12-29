package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class be8 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ he8 E;

    public /* synthetic */ be8(he8 he8Var, byte b) {
        this.D = b;
        this.E = he8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        he8 he8Var = this.E;
        switch (b) {
            case 0:
                he8Var.q0 = true;
                break;
            case 1:
                he8Var.C();
                break;
            default:
                if (!he8Var.w0) {
                    op6 op6Var = he8Var.V;
                    op6Var.getClass();
                    op6Var.n(he8Var);
                }
                break;
        }
    }
}
