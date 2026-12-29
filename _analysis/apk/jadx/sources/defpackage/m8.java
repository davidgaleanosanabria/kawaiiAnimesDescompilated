package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m8 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;

    public /* synthetic */ m8(vd4 vd4Var, byte b) {
        this.D = b;
        this.E = vd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                vd4Var.invoke(f8.G);
                break;
            default:
                if (vd4Var != null) {
                    vd4Var.invoke(f8.D);
                }
                break;
        }
    }
}
